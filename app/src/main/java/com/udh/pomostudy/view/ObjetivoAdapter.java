package com.udh.pomostudy.view;

import android.app.AlertDialog;
import android.content.Context;
import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.udh.pomostudy.R;
import com.udh.pomostudy.controller.ObjetivoActivity;
import com.udh.pomostudy.database.DatabaseHelper;
import com.udh.pomostudy.model.Objetivo;
import java.util.List;

public class ObjetivoAdapter
        extends RecyclerView.Adapter<ObjetivoAdapter.ViewHolder> {
    private final List<Objetivo> lista;
    public ObjetivoAdapter(List<Objetivo> lista) {
        this.lista = lista;
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvObjDescripcion, tvObjAsignatura, tvObjProgreso;
        ProgressBar pbObjetivo;
        Button btnEditarObjetivo, btnEliminarObjetivo;
        public ViewHolder(View itemView) {
            super(itemView);
            tvObjDescripcion = itemView.findViewById(R.id.tvObjDescripcion);
            tvObjAsignatura = itemView.findViewById(R.id.tvObjAsignatura);
            tvObjProgreso = itemView.findViewById(R.id.tvObjProgreso);
            pbObjetivo = itemView.findViewById(R.id.pbObjetivo);
            btnEditarObjetivo = itemView.findViewById(R.id.btnEditarObjetivo);
            btnEliminarObjetivo = itemView.findViewById(R.id.btnEliminarObjetivo);
        }
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_objetivo, parent, false);
        return new ViewHolder(v);
    }
    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder, int position) {
        Objetivo o = lista.get(position);
        Context contexto = holder.itemView.getContext();
        holder.tvObjDescripcion.setText(o.getDescripcion());
        holder.tvObjAsignatura.setText(
                contexto.getString(
                        R.string.fmt_objetivo_de,
                        o.getAsignatura().getNombre()
                )
        );
        holder.tvObjProgreso.setText(
                contexto.getString(
                        R.string.fmt_progreso_objetivo,
                        o.getMinutosDedicados(),
                        o.getMetaMinutos(),
                        o.getProgreso()
                )
        );
        holder.pbObjetivo.setProgress(o.getProgreso());
        holder.btnEditarObjetivo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(
                        contexto,
                        ObjetivoActivity.class
                );
                intent.putExtra("idObjetivo", o.getId());
                contexto.startActivity(intent);
            }
        });
        holder.btnEliminarObjetivo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                confirmarEliminacion(contexto, o);
            }
        });
    }
    private void confirmarEliminacion(Context contexto, Objetivo objetivo) {
        new AlertDialog.Builder(contexto)
                .setTitle("Eliminar objetivo")
                .setMessage("¿Estás seguro de que deseas eliminar este objetivo?")
                .setPositiveButton("Eliminar", (dialog, which) -> {
                    eliminarObjetivo(contexto, objetivo);
                })
                .setNegativeButton("Cancelar", (dialog, which) -> {
                    dialog.dismiss();
                })
                .show();
    }
    private void eliminarObjetivo(Context contexto, Objetivo objetivo) {
        DatabaseHelper helper = new DatabaseHelper(contexto);
        SQLiteDatabase db = helper.getWritableDatabase();
        boolean tieneSesiones = false;
        int resultado = 0;
        db.beginTransaction();
        try {
            Cursor cursor = db.rawQuery(
                    "SELECT COUNT(*) FROM sesiones WHERE id_objetivo = ?",
                    new String[]{String.valueOf(objetivo.getId())}
            );
            if (cursor.moveToFirst()) {
                tieneSesiones = cursor.getInt(0) > 0;
            }
            cursor.close();
            if (!tieneSesiones) {
                resultado = db.delete(
                        "objetivos",
                        "id = ?",
                        new String[]{String.valueOf(objetivo.getId())}
                );

                if (resultado > 0) {
                    db.setTransactionSuccessful();
                }
            }
        } finally {
            db.endTransaction();
            db.close();
        }
        if (tieneSesiones) {
            Toast.makeText(
                    contexto,
                    "No se puede eliminar: el objetivo tiene sesiones registradas",
                    Toast.LENGTH_LONG
            ).show();
            return;
        }
        if (resultado > 0) {
            int posicion = lista.indexOf(objetivo);

            if (posicion != -1) {
                lista.remove(posicion);
                notifyItemRemoved(posicion);
                notifyItemRangeChanged(posicion, lista.size());
            }
            Toast.makeText(
                    contexto,
                    "Objetivo eliminado correctamente",
                    Toast.LENGTH_SHORT
            ).show();
        } else {
            Toast.makeText(
                    contexto,
                    "No se pudo eliminar el objetivo",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
    @Override
    public int getItemCount() {
        return lista.size();
    }
}