package com.example.gymapp;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.gymapp.funciones.CambioPantallas;
import com.example.gymapp.funciones.Utils;

import com.example.gymapp.db.DbUsuarios;
import com.google.android.material.snackbar.Snackbar;

public class PantallaRegristro extends AppCompatActivity {

    EditText txtUser,txtPass;
    Button btnAgregar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pantalla_regristro);
        txtUser = findViewById(R.id.txtUser);
        txtPass = findViewById(R.id.txtPass);
        btnAgregar = findViewById(R.id.btnAgregar);
        CambioPantallas.btnAgregarOnClickListener(PantallaRegristro.this,btnAgregar, txtUser, txtPass, this);

    }

}