package com.example.colabturismo.controller;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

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
        Spinner spLugares = findViewById(R.id.spLugares);
        RecyclerView rvResenas = findViewById(R.id.rvResenas);

        adapter = new ResenaAdapter();

        rvResenas.setLayoutManager(new LinearLayoutManager(this));
        rvResenas.setAdapter(adapter);

        AppDatabase db = AppDatabase.getInstance(this);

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
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }

}