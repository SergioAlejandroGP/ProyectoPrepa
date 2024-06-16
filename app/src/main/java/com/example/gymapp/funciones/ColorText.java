package com.example.gymapp.funciones;

import android.graphics.Color;
import android.widget.EditText;

public class ColorText {

    public static void ColorRojo(EditText txtUser, EditText txtPass){
        txtUser.setHintTextColor(Color.RED);
        txtPass.setHintTextColor(Color.RED);
        txtUser.setTextColor(Color.RED);
        txtPass.setTextColor(Color.RED);
    }
}
