package com.example.gymapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gymapp.funciones.BackgroundUtils;
import com.example.gymapp.funciones.CambioPantallas;
import com.example.gymapp.funciones.Suplemento;
import com.example.gymapp.funciones.SuplementoAdapter;

import java.util.ArrayList;
import java.util.List;

public class PantallaSuplementacion extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pantalla_suplementacion);

        BackgroundUtils.applyUserBackground(this);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Suplemento> suplementos = new ArrayList<>();
        suplementos.add(new Suplemento("Proteína Whey", "Suplemento de proteína de suero de leche", "La proteína de suero de leche es una rica fuente de aminoácidos esenciales.", R.drawable.prote));
        suplementos.add(new Suplemento("Creatina", "Mejora el rendimiento físico", "La creatina es un compuesto natural que mejora la fuerza y la masa muscular.", R.drawable.crea));
        suplementos.add(new Suplemento("Omega 3", "Ácidos grasos esenciales", "El Omega 3 tiene beneficios para la salud cardiovascular y cerebral.", R.drawable.ome));

        SuplementoAdapter adapter = new SuplementoAdapter(suplementos);
        recyclerView.setAdapter(adapter);
        Button backButton = findViewById(R.id.button_back);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CambioPantallas.CambioMenu(PantallaSuplementacion.this);
                finish();
            }
        });
    }
}
