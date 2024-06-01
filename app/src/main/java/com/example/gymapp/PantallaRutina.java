package com.example.gymapp;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gymapp.funciones.CambioPantallas;
import com.example.gymapp.funciones.RutinaAdapter;
import com.example.gymapp.funciones.Rutina;

import java.util.ArrayList;
import java.util.List;

public class PantallaRutina extends AppCompatActivity {
    private RecyclerView recyclerViewRutinas;
    private RutinaAdapter rutinaAdapter;
    private List<Rutina> listaRutinas;
    private Button botonRegreso;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pantalla_rutina);

        recyclerViewRutinas = findViewById(R.id.recyclerViewRutinas);
        recyclerViewRutinas.setLayoutManager(new LinearLayoutManager(this));

        listaRutinas = new ArrayList<>();
        listaRutinas.add(new Rutina("Rutina de Cardio",
                "30 minutos de correr en la cinta",
                "Correr en la cinta",
                "30 minutos",
                "N/A"));

        listaRutinas.add(new Rutina("Rutina de Fuerza",
                "Fuerza para la parte superior del cuerpo",
                "Press de banca, Curl de bíceps, Press militar",
                "3 series de 10 repeticiones",
                "1 minuto entre series"));

        listaRutinas.add(new Rutina(
                "Rutina de Pecho",
                "Esta rutina se enfoca en desarrollar los músculos pectorales.",
                "Press de banca con barra",
                "3 series de 12 repeticiones",
                "1 minuto de descanso entre series"
        ));


        listaRutinas.add(new Rutina("Rutina de Piernas",
                "Ejercicios para fortalecer las piernas",
                "Sentadillas, Prensa de pierna, Extensiones de pierna",
                "4 series de 12 repeticiones",
                "1.5 minutos entre series"));

        listaRutinas.add(new Rutina("Rutina de Espalda",
                "Fortalecer la espalda y mejorar la postura",
                "Peso muerto, Remo con barra, Jalón al pecho",
                "4 series de 8 repeticiones",
                "2 minutos entre series"));

        listaRutinas.add(new Rutina("Rutina de Abdominales",
                "Ejercicios para tonificar el abdomen",
                "Crunch, Elevaciones de pierna, Plancha",
                "3 series de 15 repeticiones",
                "45 segundos entre series"));

        rutinaAdapter = new RutinaAdapter(listaRutinas);
        recyclerViewRutinas.setAdapter(rutinaAdapter);

        botonRegreso = findViewById(R.id.botonRegreso);
        botonRegreso.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CambioPantallas.CambioMenu(PantallaRutina.this);
            }
        });
    }
}
