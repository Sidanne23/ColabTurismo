package com.example.colabturismo.controller;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.colabturismo.R;
import com.example.colabturismo.model.AppDatabase;
import com.example.colabturismo.model.LugarDao;
import com.example.colabturismo.model.LugarTuristico;
import com.example.colabturismo.model.Resena;
import com.example.colabturismo.model.ResenaDao;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ResenaActivity extends AppCompatActivity {

    Spinner spLugares;
    EditText etComentario, etRecomendacion;
    Button btnGuardarResena;

    LugarDao lugarDao;
    ResenaDao resenaDao;

    int idResena;
    int idLugarOriginal;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_resena);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        spLugares = findViewById(R.id.spLugares);
        etComentario = findViewById(R.id.etComentario);
        etRecomendacion = findViewById(R.id.etRecomendacion);
        btnGuardarResena = findViewById(R.id.btnGuardarResena);

        AppDatabase db = AppDatabase.getInstance(this);
        lugarDao = db.lugarDao();
        resenaDao = db.resenaDao();

        spLugares.setEnabled(false);
        btnGuardarResena.setEnabled(false);

        btnGuardarResena.setOnClickListener(
                v -> guardarResena()
        );


        idResena = getIntent().getIntExtra("id_resena", 0);
        idLugarOriginal = getIntent().getIntExtra("id_lugar", 0);
        if (idResena != 0) {
            etComentario.setText(
                    getIntent().getStringExtra("comentario")
            );

            etRecomendacion.setText(
                    getIntent().getStringExtra("recomendacion")
            );

            btnGuardarResena.setText("Guardar cambios");
        }
        cargarLugares();
    }

    private void cargarLugares() {

        executor.execute(() -> {

            try {
                List<LugarTuristico> lugares = lugarDao.listar();
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) {
                        return;
                    }
                    ArrayAdapter<LugarTuristico> adapter =
                            new ArrayAdapter<>(
                                    this,
                                    android.R.layout.simple_spinner_item,
                                    lugares
                            );
                    adapter.setDropDownViewResource(
                            android.R.layout.simple_spinner_dropdown_item
                    );
                    spLugares.setAdapter(adapter);
                    if (idResena != 0) {
                        for (int i = 0; i < lugares.size(); i++) {
                            if (lugares.get(i).getId() == idLugarOriginal) {
                                spLugares.setSelection(i);
                                break;
                            }
                        }
                    }
                    boolean hayLugares = !lugares.isEmpty();
                    spLugares.setEnabled(hayLugares && idResena == 0);
                    btnGuardarResena.setEnabled(hayLugares);

                    if (!hayLugares) {
                        Toast.makeText(
                                this,
                                "Primero registra un lugar",
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });

            } catch (Exception e) {
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) {
                        return;
                    }
                    Toast.makeText(
                            this,
                            "No se pudieron cargar los lugares. "
                                    + "Vuelve a abrir el formulario para reintentar.",
                            Toast.LENGTH_LONG
                    ).show();
                });
            }
        });
    }

    private void guardarResena() {

        LugarTuristico lugar =
                (LugarTuristico) spLugares.getSelectedItem();
        if (lugar == null || lugar.getId() <= 0) {
            Toast.makeText(
                    this,
                    "Selecciona un lugar válido",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }
        String comentario =
                etComentario.getText().toString().trim();
        String recomendacion =
                etRecomendacion.getText().toString().trim();
        if (comentario.isEmpty()) {
            Toast.makeText(
                    this,
                    "Escribe tu reseña",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        Resena resena = new Resena(
                lugar.getId(),
                comentario,
                recomendacion,
                System.currentTimeMillis()
        );

        resena.setId(idResena);
        if (idResena == 0) {
            resenaDao.insertar(resena);
        } else {
            resenaDao.actualizar(resena);
        }
        btnGuardarResena.setEnabled(false);
        executor.execute(() -> {
            try {
                resenaDao.insertar(resena);
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) {
                        return;
                    }
                    Toast.makeText(
                            this,
                            "Reseña guardada correctamente",
                            Toast.LENGTH_SHORT
                    ).show();
                    finish();
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) {
                        return;
                    }
                    btnGuardarResena.setEnabled(true);
                    Toast.makeText(
                            this,
                            "No se pudo guardar la reseña. Intenta nuevamente.",
                            Toast.LENGTH_LONG
                    ).show();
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