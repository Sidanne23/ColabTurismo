package com.example.colabturismo.controller;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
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

import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProponerLugarActivity extends AppCompatActivity {

    EditText etNombre, etDescripcion, etDireccion, etHorario;
    Spinner spCategoria;
    CheckBox cbConfirmar;
    Button btnProponer;

    private LugarDao lugarDao;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_proponer_lugar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etNombre = findViewById(R.id.etNombreLugar);
        etDescripcion = findViewById(R.id.etDescripcion);
        etDireccion = findViewById(R.id.etDireccion);
        etHorario = findViewById(R.id.etHorario);

        spCategoria = findViewById(R.id.spCategoria);
        cbConfirmar = findViewById(R.id.cbConfirmar);
        btnProponer = findViewById(R.id.btnProponer);

        lugarDao = AppDatabase.getInstance(this).lugarDao();

        ArrayList<String> categorias = new ArrayList<>();

        categorias.add("Cultural");
        categorias.add("Gastronómico");
        categorias.add("Natural");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                categorias
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spCategoria.setAdapter(adapter);

        btnProponer.setOnClickListener(v -> guardarLugar());
    }
    private void guardarLugar() {

        String nombre = etNombre.getText().toString().trim();
        String descripcion = etDescripcion.getText().toString().trim();
        String direccion = etDireccion.getText().toString().trim();
        String horario = etHorario.getText().toString().trim();
        String categoria = spCategoria.getSelectedItem().toString();

        if (nombre.isEmpty() || descripcion.isEmpty() || direccion.isEmpty() || horario.isEmpty()) {
            Toast.makeText(
                    this,
                    "Completa todos los campos",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        if (!cbConfirmar.isChecked()) {

            Toast.makeText(
                    this,
                    "Debes confirmar los datos",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        LugarTuristico lugar = new LugarTuristico(
                nombre,
                descripcion,
                direccion,
                categoria,
                horario,
                android.R.drawable.ic_menu_mapmode
        );

        btnProponer.setEnabled(false);
        executor.execute(() -> {

            try {
                lugarDao.insertar(lugar);
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) {
                        return;
                    }
                    Toast.makeText(
                            ProponerLugarActivity.this,
                            "Lugar guardado correctamente",
                            Toast.LENGTH_SHORT
                    ).show();
                    finish();
                });

            } catch (Exception e) {
                runOnUiThread(() -> {
                    if (isFinishing() || isDestroyed()) {
                        return;
                    }
                    btnProponer.setEnabled(true);

                    Toast.makeText(
                            ProponerLugarActivity.this,
                            "No se pudo guardar el lugar. Intenta nuevamente.",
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