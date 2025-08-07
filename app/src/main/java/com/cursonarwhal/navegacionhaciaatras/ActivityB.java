package com.cursonarwhal.navegacionhaciaatras;
// Reemplaza este nombre por el de tu paquete si es diferente

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

// Clase que representa la Pantalla B
public class ActivityB extends AppCompatActivity {

    // Método que se ejecuta al crear la Activity
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Cargamos el layout XML correspondiente a esta pantalla
        setContentView(R.layout.activity_b);

        // Habilita el botón "Up" (←) en la barra superior
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // Referencia al botón que lleva a la Pantalla C
        Button btnToC = findViewById(R.id.btnToC);

        // Asignamos un evento clic al botón
        btnToC.setOnClickListener(v -> {
            // Creamos un Intent para ir de ActivityB a ActivityC
            Intent intent = new Intent(ActivityB.this, ActivityC.class);
            startActivity(intent); // Inicia la nueva Activity
        });
    }

    // Método para manejar eventos del ActionBar (botón "Up")
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Verifica si el ítem presionado fue el botón "Up"
        if (item.getItemId() == android.R.id.home) {
            finish(); // Cierra la Activity actual y vuelve a la anterior
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
