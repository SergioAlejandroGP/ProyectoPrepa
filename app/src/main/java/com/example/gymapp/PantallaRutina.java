package com.example.gymapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gymapp.funciones.BackgroundUtils;
import com.example.gymapp.funciones.CambioPantallas;
import com.example.gymapp.funciones.Rutina;
import com.example.gymapp.funciones.RutinaAdapter;
import com.example.gymapp.db.DbRutinas;

import java.util.ArrayList;
import java.util.List;

public class PantallaRutina extends AppCompatActivity {
    private RecyclerView recyclerViewRutinas;
    private RutinaAdapter rutinaAdapter;
    private List<Rutina> listaRutinas;
    private Button botonRegreso;
    private Button botonAgregarRutina;
    private EditText editTextBuscador;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pantalla_rutina);

        BackgroundUtils.applyUserBackground(this);



        recyclerViewRutinas = findViewById(R.id.recyclerViewRutinas);
        recyclerViewRutinas.setLayoutManager(new LinearLayoutManager(this));

        listaRutinas = new ArrayList<>();
        rutinaAdapter = new RutinaAdapter(listaRutinas, this);
        recyclerViewRutinas.setAdapter(rutinaAdapter);

        botonRegreso = findViewById(R.id.botonRegreso);
        botonAgregarRutina = findViewById(R.id.botonAgregarRutina);
        editTextBuscador = findViewById(R.id.editTextBuscador);

        editTextBuscador.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String textoBuscado = s.toString().toLowerCase().trim();
                filtrarRutinas(textoBuscado);
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        botonRegreso.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                CambioPantallas.CambioMenu(PantallaRutina.this);
                finish();
            }
        });

        botonAgregarRutina.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PantallaRutina.this, AgregarRutinaActivity.class);
                startActivityForResult(intent, 1);
            }
        });

        actualizarListaRutinas();
    }

    private void filtrarRutinas(String textoBuscado) {
        List<Rutina> rutinasFiltradas = new ArrayList<>();
        for (Rutina rutina : listaRutinas) {
            if (rutina.getNombre().toLowerCase().contains(textoBuscado)) {
                rutinasFiltradas.add(rutina);
            }
        }
        rutinaAdapter.filtrarLista(rutinasFiltradas);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK) {
            actualizarListaRutinas();
        }
    }

    private void actualizarListaRutinas() {
        listaRutinas.clear();
        DbRutinas dbRutinas = new DbRutinas(this);
        listaRutinas.addAll(dbRutinas.obtenerTodasLasRutinas());
        rutinaAdapter.notifyDataSetChanged();
    }
}
