package com.example.colabturismo.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.colabturismo.R;
import com.example.colabturismo.model.LugarDatos;
import com.example.colabturismo.model.LugarTuristico;
import com.example.colabturismo.view.LugarAdapter;

import java.util.List;

public class CatalogoActivity extends AppCompatActivity {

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

        List<LugarTuristico> lugares = LugarDatos.obtenerLugares();

        RecyclerView rvLugares = findViewById(R.id.rvLugares);

        rvLugares.setLayoutManager(new LinearLayoutManager(this));

        LugarAdapter adapter = new LugarAdapter(lugares, lugar -> {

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

        rvLugares.setAdapter(adapter);
    }

}