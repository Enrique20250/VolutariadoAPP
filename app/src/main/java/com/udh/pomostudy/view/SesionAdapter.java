package com.udh.pomostudy.view;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.udh.pomostudy.R;
import com.udh.pomostudy.controller.PlanificarSesionActivity;
import com.udh.pomostudy.database.DatabaseHelper;
import com.udh.pomostudy.model.SesionPomodoro;
import java.util.List;

public class SesionAdapter
        extends RecyclerView.Adapter<SesionAdapter.ViewHolder> {
    public interface OnItemClickListener {
        void onItemClick(SesionPomodoro sesion);
    }
    private final List<SesionPomodoro> lista;
    private final OnItemClickListener listener;
    public SesionAdapter(
            List<SesionPomodoro> lista,
            OnItemClickListener listener) {
        this.lista = lista;
        this.listener = listener;
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvSesTema, tvSesObjetivo, tvSesDetalle, tvSesEstado;
        Button btnEditarSesion, btnEliminarSesion;
        public ViewHolder(View itemView) {
            super(itemView);
            tvSesTema = itemView.findViewById(R.id.tvSesTema);
            tvSesObjetivo = itemView.findViewById(R.id.tvSesObjetivo);
            tvSesDetalle = itemView.findViewById(R.id.tvSesDetalle);
            tvSesEstado = itemView.findViewById(R.id.tvSesEstado);
            btnEditarSesion = itemView.findViewById(R.id.btnEditarSesion);
            btnEliminarSesion = itemView.findViewById(R.id.btnEliminarSesion);
        }
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_sesion, parent, false);
        return new ViewHolder(v);
    }
    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {
        SesionPomodoro s = lista.get(position);
        Context contexto = holder.itemView.getContext();
        holder.tvSesTema.setText(s.getTema());
        holder.tvSesObjetivo.setText(
                s.getObjetivo().getEtiqueta()
        );
        holder.tvSesDetalle.setText(
                contexto.getString(
                        R.string.fmt_sesion_detalle,
                        s.getPomodoros(),
                        s.getTrabajoMin(),
                        s.getDescansoMin()
                )
        );
        if (s.isFinalizada()) {
            holder.tvSesEstado.setText(
                    contexto.getString(
                            R.string.fmt_estado_finalizada,
                            s.getMinutosReales()
                    )
            );
            holder.tvSesEstado.setTextColor(
                    contexto.getColor(R.color.verde_ok)
            );
            holder.btnEditarSesion.setEnabled(false);
            holder.btnEliminarSesion.setEnabled(false);
        } else {
            holder.tvSesEstado.setText(
                    R.string.estado_pendiente
            );
            holder.tvSesEstado.setTextColor(
                    contexto.getColor(R.color.primario)
            );
            holder.btnEditarSesion.setEnabled(true);
            holder.btnEliminarSesion.setEnabled(true);
        }
        holder.itemView.setOnClickListener(
                v -> listener.onItemClick(s)
        );
        holder.btnEditarSesion.setOnClickListener(v -> {
            if (s.isFinalizada()) {
                Toast.makeText(
                        contexto,
                        R.string.msg_sesion_ya_finalizada,
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }
            Intent intent = new Intent(
                    contexto,
                    PlanificarSesionActivity.class
            );
            intent.putExtra("idSesion", s.getId());
            contexto.startActivity(intent);
        });
        holder.btnEliminarSesion.setOnClickListener(v -> {

            if (s.isFinalizada()) {
                Toast.makeText(
                        contexto,
                        R.string.msg_sesion_ya_finalizada,
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }
            new AlertDialog.Builder(contexto)
                    .setTitle("Eliminar sesión")
                    .setMessage(
                            "¿Estás seguro de que deseas eliminar esta sesión?"
                    )
                    .setPositiveButton("Eliminar", (dialog, which) -> {
                        DatabaseHelper helper =
                                new DatabaseHelper(contexto);
                        SQLiteDatabase db =
                                helper.getWritableDatabase();
                        int filasEliminadas = db.delete(
                                "sesiones",
                                "id = ? AND finalizada = 0",
                                new String[]{
                                        String.valueOf(s.getId())
                                }
                        );
                        db.close();
                        helper.close();
                        if (filasEliminadas > 0) {
                            int posicion = holder.getAdapterPosition();
                            if (posicion != RecyclerView.NO_POSITION) {
                                lista.remove(posicion);
                                notifyItemRemoved(posicion);
                                notifyItemRangeChanged(
                                        posicion,
                                        lista.size()
                                );
                            }
                            Toast.makeText(
                                    contexto,
                                    "Sesión eliminada correctamente",
                                    Toast.LENGTH_SHORT
                            ).show();
                        } else {
                            Toast.makeText(
                                    contexto,
                                    "No se pudo eliminar la sesión",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    })
                    .setNegativeButton("Cancelar", null)
                    .show();
        });
    }
    @Override
    public int getItemCount() {
        return lista.size();
    }
}