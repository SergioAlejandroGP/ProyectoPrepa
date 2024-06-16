package com.example.gymapp.funciones;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;

import com.example.gymapp.R;

public class BackgroundUtils {

    private static final String PREFS_NAME = "settings";
    private static final String KEY_BACKGROUND = "background";

    public static void applyUserBackground(Activity activity) {
        SharedPreferences preferences = activity.getSharedPreferences(PREFS_NAME, Activity.MODE_PRIVATE);
        int backgroundResId = preferences.getInt(KEY_BACKGROUND, R.drawable.fondo1);
        View rootView = activity.findViewById(android.R.id.content).getRootView();
        rootView.setBackgroundResource(backgroundResId);
    }

    public static void saveUserBackground(Activity activity, int backgroundResId) {
        SharedPreferences preferences = activity.getSharedPreferences(PREFS_NAME, Activity.MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putInt(KEY_BACKGROUND, backgroundResId);
        editor.apply();
    }
}
