package com.example.gymapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.gymapp.funciones.BackgroundUtils;
import com.example.gymapp.funciones.Utils;

public class PantallaAdmin extends AppCompatActivity {

    Button btnCerrarSesion,btnVerUsuarios,button3;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pantalla_admin);

        BackgroundUtils.applyUserBackground(this);

        btnCerrarSesion = findViewById(R.id.btnCerrarSesion);
        btnCerrarSesion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Utils.btnCerrarSesion(PantallaAdmin.this);
            }
        });

        btnVerUsuarios = findViewById(R.id.btnVerUsuarios);
        btnVerUsuarios.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PantallaAdmin.this, ListaUsuariosActivity.class);
                startActivity(intent);
            }
        });
        button3 = findViewById(R.id.button3);
        /*button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                    Intent intent = new Intent(PantallaAdmin.this, PantallaUsuarios.class);
                    startActivity(intent);
            }
        });*/

    }

}
