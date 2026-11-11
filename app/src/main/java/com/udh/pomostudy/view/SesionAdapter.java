package com.udh.pomostudy.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.udh.pomostudy.R;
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
        public ViewHolder(View itemView) {
            super(itemView);
            tvSesTema = itemView.findViewById(R.id.tvSesTema);
            tvSesObjetivo = itemView.findViewById(R.id.tvSesObjetivo);
            tvSesDetalle = itemView.findViewById(R.id.tvSesDetalle);
            tvSesEstado = itemView.findViewById(R.id.tvSesEstado);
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

        } else {
            holder.tvSesEstado.setText(
                    R.string.estado_pendiente
            );
            holder.tvSesEstado.setTextColor(
                    contexto.getColor(R.color.primario)
            );
        }
        holder.itemView.setOnClickListener(
                v -> listener.onItemClick(s)
        );
    }
    @Override
    public int getItemCount() {
        return lista.size();
    }
}