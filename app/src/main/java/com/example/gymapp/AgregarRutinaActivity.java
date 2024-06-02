package com.example.gymapp;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.example.gymapp.R;
import com.example.gymapp.db.DbRutinas;
import com.example.gymapp.funciones.Rutina;

public class AgregarRutinaActivity extends AppCompatActivity {
    private EditText etNombreRutina, etDescripcion, etEjercicios, etSeriesRepeticiones, etDescanso;
    private Button btnAgregarRutina;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agregar_rutina);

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
        // Obtener los datos ingresados por el usuario
        String nombre = etNombreRutina.getText().toString().trim();
        String descripcion = etDescripcion.getText().toString().trim();
        String ejercicios = etEjercicios.getText().toString().trim();
        String seriesRepeticiones = etSeriesRepeticiones.getText().toString().trim();
        String descanso = etDescanso.getText().toString().trim();

        // Validar que todos los campos estén completos
        if (nombre.isEmpty() || descripcion.isEmpty() || ejercicios.isEmpty() || seriesRepeticiones.isEmpty() || descanso.isEmpty()) {
            // Mostrar un mensaje de error si algún campo está vacío
            // Aquí puedes implementar la lógica para mostrar un mensaje al usuario
            return;
        }

        // Crear un objeto Rutina con los datos ingresados por el usuario
        Rutina rutina = new Rutina(nombre, descripcion, ejercicios, seriesRepeticiones, descanso);

        // Agregar la rutina a la base de datos
        DbRutinas dbRutinas = new DbRutinas(this);
        dbRutinas.agregarRutina(rutina);

        // Devolver el resultado OK a la actividad anterior
        Intent resultIntent = new Intent();
        setResult(RESULT_OK, resultIntent);

        // Cerrar esta actividad y volver a PantallaRutina
        finish();
    }
}
