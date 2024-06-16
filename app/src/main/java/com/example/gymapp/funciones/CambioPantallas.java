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
import com.example.gymapp.PantallaComida;
import com.example.gymapp.PantallaRegristro;
import com.example.gymapp.PantallaRutina;
import com.example.gymapp.SettingsActivity;
import com.example.gymapp.db.DbUsuarios;
import com.google.android.material.snackbar.Snackbar;

public class CambioPantallas {

    public  static void CambioFonfo(Context context){
        iniciarActividad(context, SettingsActivity.class);
    }
    public static void CambioMenu(Context context) {
        iniciarActividad(context, MenuBienvenida.class);
    }
    public static void CambioRutina(Context context) {
        iniciarActividad(context, PantallaRutina.class);
    }
    public static void CambioDietas(Context context){
        iniciarActividad(context, PantallaComida.class);
    }
    public static void Registro(Context context) {
        iniciarActividad(context, PantallaRegristro.class);
    }

    public static void Admin(Context context) {
        iniciarActividad(context, PantallaAdmin.class);
    }

    public static void InicioDeSecion(Context context) {
        iniciarActividad(context, InicioDeSecion.class);
    }

    public static void btnAgregarOnClickListener(Activity activity, Button btnAgregar, EditText txtUser, EditText txtPass, Context context) {
        btnAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String usuario = txtUser.getText().toString().trim();
                String contraseña = txtPass.getText().toString().trim();

                if (usuario.isEmpty() || contraseña.isEmpty()) {
                    Utils.MensajeErrorS(context);
                    txtUser.setTextColor(usuario.isEmpty() ? Color.RED : Color.BLACK);
                    txtPass.setTextColor(contraseña.isEmpty() ? Color.RED : Color.BLACK);
                    txtUser.setHintTextColor(usuario.isEmpty() ? Color.RED : Color.BLACK);
                    txtPass.setHintTextColor(contraseña.isEmpty() ? Color.RED : Color.BLACK);
                } else {
                    DbUsuarios dbUsuarios = new DbUsuarios(context);

                    if (dbUsuarios.usuarioExiste(usuario)) {
                        mostrarDialogo(context, "Error", "El usuario ya existe. Por favor, elija un nombre de usuario diferente.");
                        ColorText.ColorRojo(txtUser,txtPass);
                    } else {
                        long id = dbUsuarios.ingresarUsuarios(usuario, contraseña);
                        if (id > 0) {
                            mostrarDialogo(context, "Registro guardado", "Usuario: " + usuario + "\nContraseña: " + contraseña,
                                    new DialogInterface.OnClickListener() {
                                        public void onClick(DialogInterface dialog, int which) {
                                            Utils.GuardarSesion(context, usuario);
                                            iniciarActividad(context, InicioDeSecion.class);
                                            Utils.limpiar(txtUser, txtPass);
                                            activity.finish();
                                        }
                                    });
                        } else {
                            Snackbar.make(v, "Error al guardar", Snackbar.LENGTH_SHORT).show();
                        }
                    }
                }
            }
        });
    }

    private static void iniciarActividad(Context context, Class<?> cls) {
        Intent intent = new Intent(context, cls);
        context.startActivity(intent);
    }

    private static void mostrarDialogo(Context context, String title, String message) {
        new AlertDialog.Builder(context)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }

    private static void mostrarDialogo(Context context, String title, String message, DialogInterface.OnClickListener listener) {
        new AlertDialog.Builder(context)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("Iniciar sesión", listener)
                .show();
    }
}
