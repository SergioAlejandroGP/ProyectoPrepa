package com.example.gymapp;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import com.example.gymapp.funciones.BackgroundUtils;
import com.example.gymapp.funciones.CambioPantallas;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BackgroundUtils.applyUserBackground(this);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                CambioPantallas.InicioDeSecion(MainActivity.this);
                finish();
            }
        }, 3000);
    }

}
