package com.example.colabturismo.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.colabturismo.R;
import com.example.colabturismo.model.LugarTuristico;

import java.util.List;

public class LugarAdapter extends RecyclerView.Adapter<LugarAdapter.ViewHolder> {
    private final List<LugarTuristico> lista;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(LugarTuristico lugarTuristico);
    }
    public LugarAdapter(List<LugarTuristico> lista, OnItemClickListener listener) {
        this.lista = lista;
        this.listener = listener;
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvNombreLugar, tvCategoriaLugar;
        ImageView ivLugar;

        public ViewHolder(View itemView) {
            super(itemView);

            tvNombreLugar = itemView.findViewById(R.id.tvNombreLugar);
            tvCategoriaLugar = itemView.findViewById(R.id.tvCategoriaLugar);
            ivLugar = itemView.findViewById(R.id.ivLugar);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_lugar, parent, false);

        return new ViewHolder(v);
    }
    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder, int position) {

        LugarTuristico lugar = lista.get(position);

        holder.tvNombreLugar.setText(lugar.getNombre());
        holder.tvCategoriaLugar.setText(lugar.getCategoria());
        holder.ivLugar.setImageResource(lugar.getImagen());

        holder.itemView.setOnClickListener(v -> {
            listener.onItemClick(lugar);
        });

    }

    @Override
    public int getItemCount() {
        return lista.size();
    }
}
