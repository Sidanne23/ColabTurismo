package com.example.colabturismo.view;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.colabturismo.R;
import com.example.colabturismo.model.LugarTuristico;

import java.io.File;
import java.util.List;

public class LugarAdapter extends RecyclerView.Adapter<LugarAdapter.ViewHolder> {
    private final List<LugarTuristico> lista;
    private final OnItemClickListener listener;

    private OnCalificacionListener calificacionListener;

    public interface OnItemClickListener {
        void onItemClick(LugarTuristico lugarTuristico);
    }

    public interface OnCalificacionListener {
        void onCalificar(LugarTuristico lugar, int puntuacion);
    }
    public LugarAdapter(List<LugarTuristico> lista, OnItemClickListener listener) {
        this.lista = lista;
        this.listener = listener;
    }
    public void setOnCalificacionListener(
            OnCalificacionListener listener
    ) {
        calificacionListener = listener;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView tvNombreLugar, tvCategoriaLugar;
        ImageView ivLugar;
        Spinner spCalificacion;

        public ViewHolder(View itemView) {
            super(itemView);

            tvNombreLugar = itemView.findViewById(R.id.tvNombreLugar);
            tvCategoriaLugar = itemView.findViewById(R.id.tvCategoriaLugar);
            ivLugar = itemView.findViewById(R.id.ivLugar);

            spCalificacion = itemView.findViewById(R.id.spCalificacion);

            String[] opciones = {
                    "Sin calificar",
                    "1",
                    "2",
                    "3",
                    "4",
                    "5"
            };

            ArrayAdapter<String> adapter = new ArrayAdapter<>(
                    itemView.getContext(),
                    android.R.layout.simple_spinner_item,
                    opciones
            );

            adapter.setDropDownViewResource(
                    android.R.layout.simple_spinner_dropdown_item
            );

            spCalificacion.setAdapter(adapter);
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
        String foto = lugar.getRutaFoto();

        holder.ivLugar.setImageURI(null);

        if (foto != null && !foto.isEmpty()) {
            File archivo = new File(
                    holder.itemView.getContext().getFilesDir(),
                    foto
            );

            holder.ivLugar.setImageURI(Uri.fromFile(archivo));
        } else {
            holder.ivLugar.setImageResource(lugar.getImagen());
        }

        holder.itemView.setOnClickListener(v -> {
            listener.onItemClick(lugar);
        });

        holder.spCalificacion.setOnItemSelectedListener(null);
        holder.spCalificacion.setSelection(lugar.getCalificacion());

        holder.spCalificacion.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            View view,
                            int posicion,
                            long id
                    ) {
                        if (posicion == 0) {
                            holder.spCalificacion.setSelection(
                                    lugar.getCalificacion()
                            );
                            return;
                        }

                        if (posicion != lugar.getCalificacion()
                                && calificacionListener != null) {

                            calificacionListener.onCalificar(
                                    lugar,
                                    posicion
                            );
                        }
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                }
        );


    }

    @Override
    public int getItemCount() {
        return lista.size();
    }
}
