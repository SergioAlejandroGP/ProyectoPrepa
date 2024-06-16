package com.example.gymapp;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gymapp.R;
import com.example.gymapp.db.DbRutinas;
import com.example.gymapp.funciones.BackgroundUtils;
import com.example.gymapp.funciones.CambioPantallas;
import com.example.gymapp.funciones.Rutina;
import com.example.gymapp.funciones.Utils;

import java.util.List;

public class AgregarRutinaActivity extends AppCompatActivity {
    private EditText etNombreRutina, etDescripcion, etEjercicios, etSeriesRepeticiones, etDescanso;
    private Button btnAgregarRutina;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agregar_rutina);

        BackgroundUtils.applyUserBackground(this);

        Button backButton = findViewById(R.id.button_back);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CambioPantallas.CambioRutina(AgregarRutinaActivity.this);
                finish();
            }
        });

        etNombreRutina = findViewById(R.id.etNombreRutina);
        etDescripcion = findViewById(R.id.etDescripcion);
        etEjercicios = findViewById(R.id.etEjercicios);
        etSeriesRepeticiones = findViewById(R.id.etSeriesRepeticiones);
        etDescanso = findViewById(R.id.etDescanso);
        btnAgregarRutina = findViewById(R.id.btnAgregarRutina);

        btnAgregarRutina.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                agregarRutina();
            }
        });
    }

    private void agregarRutina() {
        String nombre = etNombreRutina.getText().toString().trim();
        String descripcion = etDescripcion.getText().toString().trim();
        String ejercicios = etEjercicios.getText().toString().trim();
        String seriesRepeticiones = etSeriesRepeticiones.getText().toString().trim();
        String descanso = etDescanso.getText().toString().trim();

        if (nombre.isEmpty() || descripcion.isEmpty() || ejercicios.isEmpty() || seriesRepeticiones.isEmpty() || descanso.isEmpty()) {
            Utils.MensajeErrorS(AgregarRutinaActivity.this);
            return;
        }

        Rutina rutina = new Rutina(nombre, descripcion, ejercicios, seriesRepeticiones, descanso);

        DbRutinas dbRutinas = new DbRutinas(this);
        dbRutinas.agregarRutina(rutina);
        Intent resultIntent = new Intent();
        setResult(RESULT_OK, resultIntent);
        finish();
    }

}
