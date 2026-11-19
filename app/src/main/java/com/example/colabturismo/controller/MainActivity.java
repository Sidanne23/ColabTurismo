package com.example.colabturismo.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.colabturismo.R;

public class MainActivity extends AppCompatActivity {
    Button btnRegistrarLugar, btnResena, btnListarResenas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.mitoolbar);
        toolbar.setTitle("");
        setSupportActionBar(toolbar);

        btnRegistrarLugar = findViewById(R.id.btnRegistrarLugar);

        btnResena = findViewById(R.id.btnResena);

        btnListarResenas = findViewById(R.id.btnListarResenas);

        btnRegistrarLugar.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, ProponerLugarActivity.class);
            startActivity(i);
        });

        btnResena.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ResenaActivity.class
            );
            startActivity(intent);
        });

        /*btnListarResenas.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ListarResenasActivity.class
            );
            startActivity(intent);
        });
         */
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu){
        MenuInflater inflater = getMenuInflater();
        getMenuInflater().inflate(R.menu.menu1, menu);
        return true;
    }
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId() == R.id.action_Show){
            Intent intent = new Intent(
                    MainActivity.this,
                    CatalogoActivity.class
            );
            startActivity(intent);
        } else if (item.getItemId() == R.id.registro) {
            Intent intent = new Intent(
                    MainActivity.this,
                    RegistroActivity.class
            );
            startActivity(intent);
        }
        else if (item.getItemId() == R.id.IniciarSesion) {
            Intent intent = new Intent(
                    MainActivity.this,
                    LoginActivity.class
            );
            startActivity(intent);
        }

        return super.onOptionsItemSelected(item);
    }
}