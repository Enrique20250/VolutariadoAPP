package com.udh.pomostudy.view;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.udh.pomostudy.R;
import com.udh.pomostudy.model.Asignatura;

import java.util.List;
public class AsignaturaAdapter
        extends RecyclerView.Adapter<AsignaturaAdapter.ViewHolder> {
    public interface OnItemClickListener {
        void onItemClick(Asignatura asignatura);
    }
    private final List<Asignatura> lista;
    private final OnItemClickListener listener;
    public AsignaturaAdapter(List<Asignatura> lista, OnItemClickListener listener) {
        this.lista = lista;
        this.listener = listener;
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvItemNombre, tvItemTipo, tvItemMeta;

        public ViewHolder(View itemView) {
            super(itemView);
            tvItemNombre = itemView.findViewById(R.id.tvItemNombre);
            tvItemTipo = itemView.findViewById(R.id.tvItemTipo);
            tvItemMeta = itemView.findViewById(R.id.tvItemMeta);
        }
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_asignatura, parent, false);
        return new ViewHolder(v);
    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Asignatura a = lista.get(position);
        Context contexto = holder.itemView.getContext();
        holder.tvItemNombre.setText(a.getNombre());
        holder.tvItemTipo.setText(contexto.getString(
                R.string.fmt_tipo_prioridad, a.getTipo(), a.getPrioridad()));
        holder.tvItemMeta.setText(contexto.getString(
                R.string.fmt_meta_item, a.getMetaMinutos()));
        holder.itemView.setOnClickListener(v -> listener.onItemClick(a));
    }
    @Override
    public int getItemCount() {
        return lista.size();
    }
}
