package com.example.gymapp.funciones;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.EditText;
import androidx.appcompat.app.AlertDialog;
import com.example.gymapp.InicioDeSecion;
import com.example.gymapp.PantallaAdmin;

public class Utils {

    public static void MensajeErrorC(Context context){
        new AlertDialog.Builder(context)
                .setTitle("Error")
                .setMessage("Usuario o contraseña incorrectos")
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }

    public static void MensajeErrorS(Context context){
        new AlertDialog.Builder(context)
                .setTitle("Error")
                .setMessage("Por favor, complete todos los campos")
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }

    public static void ValidarSesion(Activity activity){
        SharedPreferences preferences = activity.getSharedPreferences("sesion", activity.MODE_PRIVATE);
        boolean isLoggedIn = preferences.getBoolean("isLoggedIn", false);
        String username = preferences.getString("username", "");

        if (isLoggedIn) {
            if (username.equals("admin")) {
                CambioPantallas.Admin(activity);

            } else {
                CambioPantallas.InicioDeSecion(activity);

            }
            activity.finish();
        }else{
            CambioPantallas.InicioDeSecion(activity);
        }
    }

    public static void btnCerrarSesion(Activity activity){
        SharedPreferences preferences = activity.getSharedPreferences("sesion", activity.MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putBoolean("isLoggedIn", false);
        editor.putString("username", "");
        editor.apply();

        Intent intent = new Intent(activity, InicioDeSecion.class);
        activity.startActivity(intent);
        activity.finish();
    }

    public static void limpiar(EditText txtUser, EditText txtPass){
        txtUser.setText("");
        txtPass.setText("");
    }

    public static void GuardarSesion(Context context, String usuario){
        SharedPreferences preferences = context.getSharedPreferences("sesion",context.MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putBoolean("isLoggedIn", true);
        editor.putString("username", usuario);
        editor.apply();
    }
}
