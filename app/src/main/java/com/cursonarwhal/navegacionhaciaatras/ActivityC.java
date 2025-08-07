package com.cursonarwhal.navegacionhaciaatras;
// Reemplaza con el nombre real de tu paquete si es diferente

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

// Clase que representa la Pantalla C
public class ActivityC extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Asociamos esta clase con su layout XML
        setContentView(R.layout.activity_c);

        // Habilitamos el botón "Up" (←) en la barra superior
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // Referencia al botón que lleva de vuelta a Pantalla A (MainActivity)
        Button btnBackToA = findViewById(R.id.btnBackToA);

        // Al hacer clic, volvemos directamente a la Pantalla A
        btnBackToA.setOnClickListener(v -> {
            Intent intent = new Intent(ActivityC.this, MainActivity.class);

            // Estas flags limpian la pila de Activities para no acumular pantallas
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent); // Inicia MainActivity nuevamente
        });
    }

    // Este método se ejecuta cuando el usuario presiona el botón "Up"
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish(); // Finaliza esta actividad y vuelve a ActivityB
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // Este método intercepta el botón físico "Atrás"
    @Override
    public void onBackPressed() {
        // Creamos un diálogo para confirmar la acción del usuario
        new AlertDialog.Builder(this)
                .setTitle("¿Volver?")
                .setMessage("¿Estás seguro de que quieres regresar a la pantalla anterior?")
                .setPositiveButton("Sí", (dialog, which) -> {
                    // Si el usuario confirma, se llama al comportamiento por defecto
                    ActivityC.super.onBackPressed();
                })
                .setNegativeButton("No", null) // Si elige "No", no se hace nada
                .show(); // Mostramos el diálogo en pantalla
    }
}
