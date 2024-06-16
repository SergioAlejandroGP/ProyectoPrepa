package com.example.gymapp.funciones;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import com.example.gymapp.Creditos;
import com.example.gymapp.PantallaComida;
import com.example.gymapp.PantallaEjercicios;
import com.example.gymapp.PantallaRutina;
import com.example.gymapp.PantallaSuplementacion;
import com.example.gymapp.R;
import com.example.gymapp.funciones.Utils;

import java.util.HashMap;
import java.util.Map;

public class MenuBienvenidaF {

    private static final Map<Integer, Class<?>> BUTTON_DESTINATIONS = new HashMap<>();

    static {
        BUTTON_DESTINATIONS.put(R.id.imageButton1, PantallaRutina.class);
        BUTTON_DESTINATIONS.put(R.id.imageButton2, PantallaSuplementacion.class);
        BUTTON_DESTINATIONS.put(R.id.imageButton3, PantallaComida.class);
        BUTTON_DESTINATIONS.put(R.id.imageButton4, PantallaEjercicios.class);
    }

    public static void setupImageButtons(Activity activity) {
        int[] buttonIds = {R.id.imageButton1, R.id.imageButton2, R.id.imageButton3, R.id.imageButton4};
        for (int id : buttonIds) {
            activity.findViewById(id).setOnClickListener(view -> onImageButtonClick(view, activity));
        }
    }

    public static void onImageButtonClick(View view, Context context) {
        Animation scaleAnimation = AnimationUtils.loadAnimation(context, R.anim.anim);
        view.startAnimation(scaleAnimation);

        scaleAnimation.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
                // No action needed
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                Class<?> destination = BUTTON_DESTINATIONS.get(view.getId());
                if (destination != null) {
                    context.startActivity(new Intent(context, destination));
                }
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
                // No action needed
            }
        });
    }

    public static boolean handleOptionsItemSelected(MenuItem item, Activity activity) {
        int id = item.getItemId();
        if (id == R.id.menuCerrar) {
            Utils.btnCerrarSesion(activity);
            activity.finish();
            return true;
        } else if (id == R.id.menuCredits) {
            showCredits(activity);
            return true;
        }else  if (id == R.id.action_settings) {
            CambioPantallas.CambioFonfo(activity);
            return true;
        }
        return false;
    }

    private static void showCredits(Context context) {
        context.startActivity(new Intent(context, Creditos.class));
    }
}
