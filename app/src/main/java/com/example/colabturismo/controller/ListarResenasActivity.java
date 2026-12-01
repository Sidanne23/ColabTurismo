package com.example.colabturismo.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.colabturismo.R;
import com.example.colabturismo.model.AppDatabase;
import com.example.colabturismo.model.LugarDao;
import com.example.colabturismo.model.LugarTuristico;
import com.example.colabturismo.model.Resena;
import com.example.colabturismo.model.ResenaDao;
import com.example.colabturismo.view.ResenaAdapter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ListarResenasActivity extends AppCompatActivity {
    List<LugarTuristico> lugares = new ArrayList<>();
    List<Resena> todasLasResenas = new ArrayList<>();

    ResenaAdapter adapter;

    Spinner spLugares;
    ResenaDao resenaDao;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_listar_resenas);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        spLugares = findViewById(R.id.spLugares);
        RecyclerView rvResenas = findViewById(R.id.rvResenas);

        adapter = new ResenaAdapter();

        rvResenas.setLayoutManager(new LinearLayoutManager(this));
        rvResenas.setAdapter(adapter);

        AppDatabase db = AppDatabase.getInstance(this);

        resenaDao = db.resenaDao();

        adapter.setOnResenaListener(new ResenaAdapter.OnResenaListener() {

            @Override
            public void onEditar(Resena resena) {
                editarResena(resena);
            }

            @Override
            public void onEliminar(Resena resena) {
                eliminarResena(resena);
            }
        });

        executor.execute(() -> {
            List<LugarTuristico> listaLugares =
                    db.lugarDao().listar();
            List<Resena> listaResenas =
                    db.resenaDao().listar();

            runOnUiThread(() -> {
                lugares = listaLugares;
                todasLasResenas = listaResenas;
                adapter.setLugares(lugares);

                List<String> nombres = new ArrayList<>();
                nombres.add("Todas");

                for (LugarTuristico lugar : lugares) {
                    nombres.add(lugar.getNombre());
                }
                ArrayAdapter<String> adapterLugares =
                        new ArrayAdapter<>(
                                this,
                                android.R.layout.simple_spinner_item,
                                nombres
                        );
                adapterLugares.setDropDownViewResource(
                        android.R.layout.simple_spinner_dropdown_item
                );
                adapter.setResenas(todasLasResenas);
                spLugares.setAdapter(adapterLugares);
            });
        });

        spLugares.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                        filtrarResenas(position);
                    }
                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                }
        );
    }
    private void editarResena(Resena resena) {
        Intent intent = new Intent(this, ResenaActivity.class);

        intent.putExtra("id_resena", resena.getId());
        intent.putExtra("id_lugar", resena.getIdLugar());
        intent.putExtra("comentario", resena.getComentario());
        intent.putExtra("recomendacion", resena.getRecomendacion());
        intent.putExtra("fecha", resena.getFecha());

        startActivity(intent);
    }

    private void eliminarResena(Resena resena) {

        new AlertDialog.Builder(this)
                .setTitle("Eliminar reseña")
                .setMessage("¿Deseas eliminar esta reseña?")
                .setPositiveButton("Eliminar", (dialog, which) -> {

                    executor.execute(() -> {
                        resenaDao.eliminar(resena);
                        actualizarLista("Reseña eliminada");
                    });
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void actualizarLista(String mensaje) {

        List<Resena> lista = resenaDao.listar();

        runOnUiThread(() -> {
            todasLasResenas = lista;
            filtrarResenas(spLugares.getSelectedItemPosition());

            Toast.makeText(
                    this,
                    mensaje,
                    Toast.LENGTH_SHORT
            ).show();
        });
    }

    private void filtrarResenas(int posicion) {

        if (posicion == 0) {
            adapter.setResenas(todasLasResenas);
            return;
        }
        int idLugar = lugares.get(posicion - 1).getId();
        List<Resena> filtradas = new ArrayList<>();
        for (Resena resena : todasLasResenas) {
            if (resena.getIdLugar() == idLugar) {
                filtradas.add(resena);
            }
        }
        adapter.setResenas(filtradas);
    }
    @Override
    protected void onResume() {
        super.onResume();

        if (spLugares.getAdapter() == null) {
            return;
        }

        executor.execute(() -> {
            List<Resena> lista = resenaDao.listar();

            runOnUiThread(() -> {
                if (isFinishing() || isDestroyed()) {
                    return;
                }

                todasLasResenas = lista;
                filtrarResenas(spLugares.getSelectedItemPosition());
            });
        });
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }

}