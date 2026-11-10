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

import java.util.ArrayList;

public class ProponerLugarActivity extends AppCompatActivity {

    EditText etNombre, etDescripcion, etDireccion, etHorario;
    Spinner spCategoria;
    CheckBox cbConfirmar;
    Button btnProponer;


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

        btnProponer.setOnClickListener(v -> {

            Toast.makeText(
                    this,
                    "Propuesta enviada",
                    Toast.LENGTH_SHORT
            ).show();

        });
    }
}