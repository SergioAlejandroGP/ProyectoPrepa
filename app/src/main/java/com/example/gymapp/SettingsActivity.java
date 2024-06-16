package com.example.gymapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import com.example.gymapp.funciones.BackgroundUtils;
import com.example.gymapp.funciones.CambioPantallas;

public class SettingsActivity extends AppCompatActivity {

    private ConstraintLayout layout;
    private Button btnBackground1, btnBackground2, btnBackground3, btnBackground4, btnBackground5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        BackgroundUtils.applyUserBackground(this);

        layout = findViewById(R.id.layoutSettings);
        btnBackground1 = findViewById(R.id.btnBackground1);
        btnBackground2 = findViewById(R.id.btnBackground2);
        btnBackground3 = findViewById(R.id.btnBackground3);
        btnBackground4 = findViewById(R.id.btnBackground4);
        btnBackground5 = findViewById(R.id.btnBackground5);

        btnBackground1.setOnClickListener(v -> changeBackground(R.drawable.fondo1));
        btnBackground2.setOnClickListener(v -> changeBackground(R.drawable.fondo2));
        btnBackground3.setOnClickListener(v -> changeBackground(R.drawable.fondo3));
        btnBackground4.setOnClickListener(v -> changeBackground(R.drawable.fondo4));
        btnBackground5.setOnClickListener(v -> changeBackground(R.drawable.fondo5));


        BackgroundUtils.applyUserBackground(this);

        Button backButton = findViewById(R.id.button_back);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CambioPantallas.CambioMenu(SettingsActivity.this);
                finish();
            }
        });
    }

    private void changeBackground(int backgroundResId) {
        BackgroundUtils.saveUserBackground(this, backgroundResId);
        BackgroundUtils.applyUserBackground(this);
    }
}
