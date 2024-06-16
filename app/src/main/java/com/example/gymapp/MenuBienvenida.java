package com.example.gymapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.widget.Toolbar;

import com.example.gymapp.db.DbUsuarios;
import com.example.gymapp.funciones.BackgroundUtils;
import com.example.gymapp.funciones.MenuBienvenidaF;
import com.example.gymapp.funciones.Usuario;
import com.example.gymapp.funciones.Utils;

public class MenuBienvenida extends AppCompatActivity {

    private ImageButton imageButton1, imageButton2, imageButton3, imageButton4;
    private TextView textView1, textView2, textView3, textView4;
    private static final String PREFS_NAME = "MenuBienvenidaPrefs";
    private static final String KEY_ANIMATION_SHOWN = "animationShown";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu_bienvenida);

        BackgroundUtils.applyUserBackground(this);


        MenuBienvenidaF.setupImageButtons(this);

        imageButton1 = findViewById(R.id.imageButton1);
        imageButton2 = findViewById(R.id.imageButton2);
        imageButton3 = findViewById(R.id.imageButton3);
        imageButton4 = findViewById(R.id.imageButton4);

        textView1 = findViewById(R.id.textView1);
        textView2 = findViewById(R.id.textView2);
        textView3 = findViewById(R.id.textView3);
        textView4 = findViewById(R.id.textView4);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        MenuBienvenidaF.setupImageButtons(this);

        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.anim);

        SharedPreferences preferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        boolean animationShown = preferences.getBoolean(KEY_ANIMATION_SHOWN, false);

        if (!animationShown) {
            setInitialVisibility(imageButton1, textView1);
            setInitialVisibility(imageButton2, textView2);
            setInitialVisibility(imageButton3, textView3);
            setInitialVisibility(imageButton4, textView4);

            animateView(imageButton1, textView1, fadeIn, 500);
            animateView(imageButton2, textView2, fadeIn, 1000);
            animateView(imageButton3, textView3, fadeIn, 1500);
            animateView(imageButton4, textView4, fadeIn, 2000);

            SharedPreferences.Editor editor = preferences.edit();
            editor.putBoolean(KEY_ANIMATION_SHOWN, true);
            editor.apply();
        } else {
            setVisibility(imageButton1, textView1, View.VISIBLE);
            setVisibility(imageButton2, textView2, View.VISIBLE);
            setVisibility(imageButton3, textView3, View.VISIBLE);
            setVisibility(imageButton4, textView4, View.VISIBLE);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (MenuBienvenidaF.handleOptionsItemSelected(item, this)) {
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        SharedPreferences preferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.remove(KEY_ANIMATION_SHOWN);
        editor.apply();
    }

    private void setInitialVisibility(View button, View text) {
        button.setVisibility(View.INVISIBLE);
        text.setVisibility(View.INVISIBLE);
    }

    private void animateView(View button, View text, Animation animation, int delay) {
        button.postDelayed(() -> {
            button.setVisibility(View.VISIBLE);
            button.startAnimation(animation);
        }, delay);

        text.postDelayed(() -> {
            text.setVisibility(View.VISIBLE);
            text.startAnimation(animation);
        }, delay);
    }

    private void setVisibility(View button, View text, int visibility) {
        button.setVisibility(visibility);
        text.setVisibility(visibility);
    }
}
