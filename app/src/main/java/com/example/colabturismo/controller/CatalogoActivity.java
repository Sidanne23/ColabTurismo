package com.example.colabturismo.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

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
import com.example.colabturismo.model.LugarDatos;
import com.example.colabturismo.model.LugarTuristico;
import com.example.colabturismo.view.LugarAdapter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CatalogoActivity extends AppCompatActivity {
    private List<LugarTuristico> todosLosLugares = new ArrayList<>();

    private LugarDao lugarDao;

    private String categoriaSeleccionada = "Todos";

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    private final List<LugarTuristico> lugaresFiltrados =
            new ArrayList<>();

    private LugarAdapter adapter;
    private TextView tvResultados;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_catalogo);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lugarDao = AppDatabase.getInstance(this).lugarDao();

        Spinner spFiltroCategoria = findViewById(R.id.spFiltroCategoria);

        tvResultados = findViewById(R.id.tvResultados);

        RecyclerView rvLugares = findViewById(R.id.rvLugares);

        rvLugares.setLayoutManager(new LinearLayoutManager(this));

        adapter = new LugarAdapter(lugaresFiltrados, lugar -> {

            Intent intent = new Intent(
                    CatalogoActivity.this,
                    DetalleLugarActivity.class
            );

            intent.putExtra("nombre", lugar.getNombre());
            intent.putExtra("descripcion", lugar.getDescripcion());
            intent.putExtra("direccion", lugar.getDireccion());
            intent.putExtra("categoria", lugar.getCategoria());
            intent.putExtra("horario", lugar.getHorario());
            intent.putExtra("imagen", lugar.getImagen());

            startActivity(intent);

        });
        adapter.setOnCalificacionListener((lugar, puntuacion) -> {
            executor.execute(() -> {
                lugarDao.calificar(lugar.getId(), puntuacion);

                runOnUiThread(() -> {
                    lugar.setCalificacion(puntuacion);

                    Toast.makeText(
                            this,
                            "Calificación guardada: " + puntuacion,
                            Toast.LENGTH_SHORT
                    ).show();
                });
            });
        });

        rvLugares.setAdapter(adapter);
        String[] categorias = {
                "Todos",
                "Cultural",
                "Gastronómico",
                "Natural"
        };
        ArrayAdapter<String> adapterCategorias = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                categorias
        );
        adapterCategorias.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spFiltroCategoria.setAdapter(adapterCategorias);

        spFiltroCategoria.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent, View view, int position, long id
                    ) {
                        String categoria = categorias[position];
                        filtrarCategoria(categoria);
                    }
                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                }
        );

        filtrarCategoria("Todos");

    }

    private void filtrarCategoria(String categoria) {
        categoriaSeleccionada = categoria;

        lugaresFiltrados.clear();

        lugaresFiltrados.clear();
        for (LugarTuristico lugar : todosLosLugares) {

            if (categoria.equals("Todos")
                    || categoria.equalsIgnoreCase(lugar.getCategoria())) {

                lugaresFiltrados.add(lugar);
            }
        }
        adapter.notifyDataSetChanged();
        if (lugaresFiltrados.isEmpty()) {
            tvResultados.setText("No hay lugares en esta categoría.");
        } else {
            tvResultados.setText(
                    "Lugares encontrados: " + lugaresFiltrados.size()
            );
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarLugares();
    }

    private void cargarLugares() {

        tvResultados.setText("Cargando lugares...");

        executor.execute(() -> {
            try {
                List<LugarTuristico> lista = lugarDao.listar();

                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) {
                        return;
                    }
                    todosLosLugares = lista;
                    filtrarCategoria(categoriaSeleccionada);
                });

            } catch (Exception e) {
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) {
                        return;
                    }
                    tvResultados.setText(
                            "No se pudieron cargar los lugares. "
                                    + "Vuelve a abrir el catálogo para reintentar."
                    );
                });
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }

}