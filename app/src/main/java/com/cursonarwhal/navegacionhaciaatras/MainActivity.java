package com.cursonarwhal.navegacionhaciaatras;
// Asegúrate de que este sea el nombre correcto de tu paquete

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

// Esta es la clase principal que extiende AppCompatActivity
public class MainActivity extends AppCompatActivity {

    // Método que se ejecuta cuando se crea la actividad (pantalla)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Enlaza esta clase con su diseño en XML (activity_main.xml)
        setContentView(R.layout.activity_main);

        // Referencia al botón definido en el layout
        Button btnToB = findViewById(R.id.btnToB);

        // Asignamos un evento al hacer clic en el botón
        btnToB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Creamos un Intent para pasar de esta pantalla a ActivityB
                Intent intent = new Intent(MainActivity.this, ActivityB.class);
                // Iniciamos la nueva Activity
                startActivity(intent);
            }
        });
    }
}