package com.example.gymapp;

import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import com.example.gymapp.funciones.BackgroundUtils;

public class SettingsActivity extends AppCompatActivity {

    private ConstraintLayout layout;
    private Button btnBackground1, btnBackground2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        layout = findViewById(R.id.layoutSettings);
        btnBackground1 = findViewById(R.id.btnBackground1);
        btnBackground2 = findViewById(R.id.btnBackground2);

        btnBackground1.setOnClickListener(v -> changeBackground(R.drawable.fondo1));
        btnBackground2.setOnClickListener(v -> changeBackground(R.drawable.fondo2));

        // Aplicar el fondo seleccionado al layout de configuración
        BackgroundUtils.applyUserBackground(this);
    }

    private void changeBackground(int backgroundResId) {
        BackgroundUtils.saveUserBackground(this, backgroundResId);
        BackgroundUtils.applyUserBackground(this);
    }
}
