package com.edgaragudelo.saludojava;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.widget.TextView;
import android.widget.EditText;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText editTextNombre = findViewById(R.id.IdEdtNombre);
        Button buttonMostrar = findViewById(R.id.IdBtnMostrar);
        TextView textViewMostrar = findViewById(R.id.IdTxvNombre);

        buttonMostrar.setOnClickListener(v -> {
            String nombre = editTextNombre.getText().toString();
            String saludo = "Saludo" + nombre.toString();
            textViewMostrar.setText(saludo);
        });
    }
}