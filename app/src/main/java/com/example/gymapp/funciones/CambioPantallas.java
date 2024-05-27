package com.example.gymapp.funciones;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AlertDialog;

import com.example.gymapp.InicioDeSecion;
import com.example.gymapp.MenuBienvenida;
import com.example.gymapp.PantallaAdmin;
import com.example.gymapp.PantallaRegristro;
import com.example.gymapp.db.DbUsuarios;
import com.google.android.material.snackbar.Snackbar;

public class CambioPantallas {
    public static void CambioMenu(Context context) {
        Intent intent = new Intent(context, MenuBienvenida.class);
        context.startActivity(intent);
    }

    public static void Registro(Context context){
        Intent intent = new Intent(context, PantallaRegristro.class);
        context.startActivity(intent);
    }

    public static void Admin(Context context){
        Intent intent = new Intent(context, PantallaAdmin.class);
        context.startActivity(intent);
    }
    public static void InicioDeSecion(Context context) {
        Intent intent = new Intent(context, InicioDeSecion.class);
        context.startActivity(intent);
    }
    public static void btnAgregarOnClickListener(Activity activity, Button btnAgregar, EditText txtUser, EditText txtPass, Context context) {
        btnAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String usuario = txtUser.getText().toString().trim();
                String contraseña = txtPass.getText().toString().trim();

                if (usuario.isEmpty() || contraseña.isEmpty()) {
                    Utils.MensajeErrorS(context);
                    if (usuario.isEmpty()) {
                        txtUser.setTextColor(Color.RED);
                    } else {
                        txtUser.setTextColor(Color.WHITE);
                    }
                    if (contraseña.isEmpty()) {
                        txtPass.setTextColor(Color.RED);
                    } else {
                        txtPass.setTextColor(Color.WHITE);
                    }
                } else {
                    DbUsuarios dbUsuarios = new DbUsuarios(context);

                    if (dbUsuarios.usuarioExiste(usuario)) {
                        new AlertDialog.Builder(context)
                                .setTitle("Error")
                                .setMessage("El usuario ya existe. Por favor, elija un nombre de usuario diferente.")
                                .setPositiveButton(android.R.string.ok, null)
                                .show();
                    } else {
                        long id = dbUsuarios.ingresarUsuarios(usuario, contraseña);
                        if (id > 0) {
                            new AlertDialog.Builder(context)
                                    .setTitle("Registro guardado")
                                    .setMessage("Usuario: " + usuario + "\nContraseña: " + contraseña)
                                    .setPositiveButton("Iniciar sesión", new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int which) {
                                            Utils.GuardarSesion(context, usuario);
                                            Intent intent = new Intent(context, InicioDeSecion.class);
                                            context.startActivity(intent);
                                            Utils.limpiar(txtUser, txtPass);
                                            activity.finish();
                                        }
                                    })
                                    .show();
                        } else {
                            Snackbar.make(v, "Error al guardar", Snackbar.LENGTH_SHORT).show();
                        }
                    }
                }
            }
        });
    }


}
