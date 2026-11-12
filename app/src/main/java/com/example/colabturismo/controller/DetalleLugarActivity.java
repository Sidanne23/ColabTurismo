package com.example.colabturismo.controller;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.colabturismo.R;

public class DetalleLugarActivity extends AppCompatActivity {
    TextView tvNombre, tvDescripcion, tvDireccion, tvCategoria, tvHorario;
    ImageView ivLugar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_detalle_lugar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvNombre = findViewById(R.id.tvDetalleNombre);
        tvDescripcion = findViewById(R.id.tvDetalleDescripcion);
        tvDireccion = findViewById(R.id.tvDetalleDireccion);
        tvCategoria = findViewById(R.id.tvDetalleCategoria);
        tvHorario = findViewById(R.id.tvDetalleHorario);
        ivLugar = findViewById(R.id.ivDetalleLugar);


        String nombre = getIntent().getStringExtra("nombre");
        String descripcion = getIntent().getStringExtra("descripcion");
        String direccion = getIntent().getStringExtra("direccion");
        String categoria = getIntent().getStringExtra("categoria");
        String horario = getIntent().getStringExtra("horario");
        int imagen = getIntent().getIntExtra("imagen", 0);

        tvNombre.setText(nombre);
        tvDescripcion.setText(descripcion);
        tvDireccion.setText(direccion);
        tvCategoria.setText(categoria);
        tvHorario.setText(horario);
        ivLugar.setImageResource(imagen);

    }
}