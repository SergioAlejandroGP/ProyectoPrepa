package com.example.gymapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

import com.example.gymapp.funciones.AdaptadorDietas;
import com.example.gymapp.funciones.BackgroundUtils;
import com.example.gymapp.funciones.CambioPantallas;
import com.example.gymapp.funciones.Dieta;

import java.util.ArrayList;

public class PantallaComida extends AppCompatActivity {
    private ListView listaDietas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pantalla_comida);

        BackgroundUtils.applyUserBackground(this);

        listaDietas = findViewById(R.id.lista_dietas);

        ArrayList<Dieta> dietas = new ArrayList<>();
        dietas.add(new Dieta("Dieta Mediterránea", "Descripción de la dieta mediterránea...", "Información científica..."));
        // Añadir más dietas según sea necesario

        AdaptadorDietas adaptador = new AdaptadorDietas(this, dietas);
        listaDietas.setAdapter(adaptador);

        listaDietas.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Dieta dietaSeleccionada = (Dieta) adapterView.getItemAtPosition(i);
                Intent intent = new Intent(PantallaComida.this, DietaMediterranea.class);
                intent.putExtra("nombreDieta", dietaSeleccionada.getNombre());
                startActivity(intent);
            }
        });
        Button backButton = findViewById(R.id.button_back);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CambioPantallas.CambioMenu(PantallaComida.this);
                finish();
            }
        });
    }
}
