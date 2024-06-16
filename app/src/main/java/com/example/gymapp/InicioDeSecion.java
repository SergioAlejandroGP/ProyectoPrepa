package com.example.gymapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.health.connect.datatypes.MenstruationFlowRecord;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.example.gymapp.InicioDeSecion;

import com.example.gymapp.db.DbUsuarios;
import com.example.gymapp.funciones.BackgroundUtils;
import com.example.gymapp.funciones.CambioPantallas;
import com.example.gymapp.funciones.ColorText;
import com.google.android.material.snackbar.Snackbar;
import androidx.appcompat.app.AlertDialog;
import com.example.gymapp.funciones.Utils;

public class InicioDeSecion extends AppCompatActivity {

    EditText txtUser,txtPass;
    Button btnAgregar,button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inicio_de_secion);

        BackgroundUtils.applyUserBackground(this);

        txtUser = findViewById(R.id.txtUser);
        txtPass = findViewById(R.id.txtPass);
        btnAgregar = findViewById(R.id.btnAgregar);
        button = findViewById(R.id.button2);
        Utils.ValidarSesion(InicioDeSecion.this);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                CambioPantallas.Registro(InicioDeSecion.this);
            }
        });
        btnAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DbUsuarios dbUsuarios = new DbUsuarios(InicioDeSecion.this);
                String usuario = txtUser.getText().toString().trim();
                String contraseña = txtPass.getText().toString().trim();

                Log.d("DEBUG", "user: " + usuario);
                Log.d("DEBUG", "pass: " + contraseña);

                if (usuario.isEmpty() || contraseña.isEmpty()) {
                    Utils.MensajeErrorS(InicioDeSecion.this);
                     if (usuario.isEmpty() ) {
                        txtUser.setHintTextColor(Color.RED);
                        txtUser.setTextColor(Color.RED);
                    } else {
                        txtUser.setHintTextColor(Color.BLACK);
                        txtUser.setTextColor(Color.BLACK);
                    }
                    if (contraseña.isEmpty()) {
                        txtPass.setHintTextColor(Color.RED);
                        txtPass.setTextColor(Color.RED);
                    } else {
                        txtPass.setHintTextColor(Color.BLACK);
                        txtPass.setTextColor(Color.BLACK);
                    }
                }else if (usuario.equals("admin") && contraseña.equals("admin")) {
                    Utils.GuardarSesion(InicioDeSecion.this,usuario);
                    CambioPantallas.Admin(InicioDeSecion.this);
                    Utils.limpiar(txtUser, txtPass);
                    finish();
                }else if (dbUsuarios.verificarUsuario(usuario, contraseña)) {
                    Utils.GuardarSesion(InicioDeSecion.this,usuario);
                    CambioPantallas.CambioMenu(InicioDeSecion.this);
                    Utils.limpiar(txtUser, txtPass);
                    finish();

                } else {
                    Utils.MensajeErrorC(InicioDeSecion.this);
                    ColorText.ColorRojo(txtUser, txtPass);
                }
            }
        });
    }

}