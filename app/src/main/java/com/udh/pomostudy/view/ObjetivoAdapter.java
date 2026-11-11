package com.udh.pomostudy.view;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.udh.pomostudy.R;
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
        public ViewHolder(View itemView) {
            super(itemView);

            tvObjDescripcion = itemView.findViewById(R.id.tvObjDescripcion);
            tvObjAsignatura = itemView.findViewById(R.id.tvObjAsignatura);
            tvObjProgreso = itemView.findViewById(R.id.tvObjProgreso);
            pbObjetivo = itemView.findViewById(R.id.pbObjetivo);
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
    }
    @Override
    public int getItemCount() {
        return lista.size();
    }
}