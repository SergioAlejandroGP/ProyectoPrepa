package com.example.gymapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageButton;
import androidx.appcompat.widget.Toolbar;


import com.example.gymapp.funciones.Utils;

public class MenuBienvenida extends AppCompatActivity {

    Button btnCerrarSesion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu_bienvenida);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        // Setup image buttons with animation
        setupImageButtons();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menuCerrar) {
            Utils.btnCerrarSesion(MenuBienvenida.this);
            return true;
        }else if (id == R.id.menuCredits) {
            // Implementar la acción para los créditos
            showCredits();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void setupImageButtons() {
        findViewById(R.id.imageButton1).setOnClickListener(this::onImageButtonClick);
        findViewById(R.id.imageButton2).setOnClickListener(this::onImageButtonClick);
        findViewById(R.id.imageButton3).setOnClickListener(this::onImageButtonClick);
        findViewById(R.id.imageButton4).setOnClickListener(this::onImageButtonClick);
    }

    private void onImageButtonClick(View view) {
        Animation scaleAnimation = AnimationUtils.loadAnimation(this, R.anim.anim);
        view.startAnimation(scaleAnimation);

        scaleAnimation.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
                // No se necesita implementación aquí
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                int id = view.getId();
                if (id == R.id.imageButton1) {
                    startActivity(new Intent(MenuBienvenida.this, PantallaRutina.class));
                } else if (id == R.id.imageButton2) {
                    startActivity(new Intent(MenuBienvenida.this, PantallaSuplementacion.class));
                } else if (id == R.id.imageButton3) {
                    startActivity(new Intent(MenuBienvenida.this, PantallaComida.class));
                } else if (id == R.id.imageButton4) {
                    startActivity(new Intent(MenuBienvenida.this, PantallaEjercicios.class));
                }
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
                // No se necesita implementación aquí
            }
        });
    }
    private void showCredits() {
        Intent intent = new Intent(MenuBienvenida.this, Creditos.class);
        startActivity(intent);
    }
}
