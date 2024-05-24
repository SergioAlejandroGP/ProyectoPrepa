package com.example.gymapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.gymapp.db.DbUsuarios;
import com.google.android.material.snackbar.Snackbar;
import androidx.appcompat.app.AlertDialog;

public class InicioDeSecion extends AppCompatActivity {

    EditText txtUser,txtPass;
    Button btnAgregar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inicio_de_secion);
        txtUser = findViewById(R.id.txtUser);
        txtPass = findViewById(R.id.txtPass);
        btnAgregar = findViewById(R.id.btnAgregar);
        //Function agregar usuario
       /* btnAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DbUsuarios dbUsuarios = new DbUsuarios(InicioDeSecion.this);
                long id = dbUsuarios.ingresarUsuarios(txtUser.getText().toString(),txtPass.getText().toString());
                if(id > 0){
                    Toast.makeText(InicioDeSecion.this,"Registro guardado", Toast.LENGTH_SHORT).show();
                    limpiar();
                }else{
                    Toast.makeText(InicioDeSecion.this,"Error al guardar", Toast.LENGTH_SHORT).show();
                }
            }
        });
        */
        btnAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DbUsuarios dbUsuarios = new DbUsuarios(InicioDeSecion.this);
                String usuario = txtUser.getText().toString();
                String contraseña = txtPass.getText().toString();

                if (usuario.equals("admin") && contraseña.equals("admin")) {
                    Intent intent = new Intent(InicioDeSecion.this,PantallaAdmin.class);
                    startActivity(intent);
                }else if (dbUsuarios.verificarUsuario(usuario, contraseña)) {
                    Toast.makeText(InicioDeSecion.this, "Inicio de sesión exitoso", Toast.LENGTH_SHORT).show();
                    hola();
                    limpiar();
                } else {
                    new AlertDialog.Builder(InicioDeSecion.this)
                            .setTitle("Error")
                            .setMessage("Usuario o contraseña incorrectos")
                            .setPositiveButton(android.R.string.ok, null)
                            .show();
                    txtUser.setTextColor(Color.RED);
                    txtPass.setTextColor(Color.RED);
                }

            }
        });
    }
    public void hola() {
        Intent intent = new Intent(this, MenuBienvenida.class);
        startActivity(intent);
    }
    public void limpiar(){
        txtUser.setText("");
        txtPass.setText("");
    }
    /* PARA MOSTAR MENSAJE CON BTN ACEPTAR

            OTRA FORMA
        tvErrorMessage.setText("Usuario o contraseña incorrectos");
                    tvErrorMessage.setVisibility(View.VISIBLE);tvErrorMessage.setText("Usuario o contraseña incorrectos");
                    tvErrorMessage.setVisibility(View.VISIBLE);
    */
}