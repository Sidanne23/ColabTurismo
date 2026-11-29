package com.example.colabturismo.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.colabturismo.R;
import com.example.colabturismo.model.LugarTuristico;
import com.example.colabturismo.model.Resena;

import java.util.ArrayList;
import java.util.List;

public class ResenaAdapter extends RecyclerView.Adapter<ResenaAdapter.ViewHolder> {
    private final List<Resena> resenas = new ArrayList<>();
    private List<LugarTuristico> lugares = new ArrayList<>();

    private OnResenaListener listener;

    public interface OnResenaListener {
        void onEditar(Resena resena);
        void onEliminar(Resena resena);
    }

    public void setOnResenaListener(OnResenaListener listener) {
        this.listener = listener;
    }

    public void setLugares(List<LugarTuristico> lista) {
        lugares = lista;
        notifyDataSetChanged();
    }

    public void setResenas(List<Resena> lista) {
        resenas.clear();
        resenas.addAll(lista);
        notifyDataSetChanged();
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_resena, parent, false);

        return new ViewHolder(vista);
    }
    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position
    ) {
        Resena resena = resenas.get(position);
        holder.tvNombreLugarResena.setText("");
        for (LugarTuristico lugar : lugares) {
            if (lugar.getId() == resena.getIdLugar()) {
                holder.tvNombreLugarResena.setText(
                        lugar.getNombre()
                );
                break;
            }
        }

        holder.tvComentario.setText(resena.getComentario());

        String recomendacion = resena.getRecomendacion();

        if (recomendacion == null
                || recomendacion.trim().isEmpty()) {

            holder.tvRecomendacion.setVisibility(View.GONE);

        } else {

            holder.tvRecomendacion.setVisibility(View.VISIBLE);

            holder.tvRecomendacion.setText(
                    "Recomendación: " + recomendacion
            );
        }

        holder.btnEditarResena.setOnClickListener(v -> {
            if (listener != null) {
                listener.onEditar(resena);
            }
        });

        holder.btnEliminarResena.setOnClickListener(v -> {
            if (listener != null) {
                listener.onEliminar(resena);
            }
        });
    }

    @Override
    public int getItemCount() {
        return resenas.size();
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvNombreLugarResena;
        TextView tvComentario;
        TextView tvRecomendacion;
        Button btnEditarResena, btnEliminarResena;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNombreLugarResena = itemView.findViewById(R.id.tvNombreLugarResena);
            tvComentario = itemView.findViewById(R.id.tvComentario);
            tvRecomendacion = itemView.findViewById(R.id.tvRecomendacion);
            btnEditarResena = itemView.findViewById(R.id.btnEditarResena);
            btnEliminarResena = itemView.findViewById(R.id.btnEliminarResena);
        }
    }
}
