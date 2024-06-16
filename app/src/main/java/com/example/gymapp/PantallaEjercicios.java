package com.example.gymapp;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gymapp.funciones.BackgroundUtils;
import com.example.gymapp.funciones.CambioPantallas;
import com.example.gymapp.funciones.Exercise;
import com.example.gymapp.funciones.ExerciseAdapter;

import java.util.ArrayList;
import java.util.List;

public class PantallaEjercicios extends AppCompatActivity {

    private RecyclerView exerciseRecyclerView;
    private EditText searchEditText;
    private ExerciseAdapter exerciseAdapter;

    private List<Exercise> exercises;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pantalla_ejercicios);

        BackgroundUtils.applyUserBackground(this);

        exercises = new ArrayList<>();
        exercises.add(new Exercise("Flexiones de Pecho", R.drawable.imgflexiones, "Ejercicio para fortalecer el pecho.", List.of("pecho", "flexiones")));
        exercises.add(new Exercise("Sentadillas", R.drawable.imgsentadilla, "Ejercicio para fortalecer las piernas.", List.of("pierna", "sentadillas")));
        exercises.add(new Exercise("Dominadas", R.drawable.imgdominadas, "Ejercicio para fortalecer las piernas.", List.of("espalda", "dominadas")));
        exercises.add(new Exercise("Curl De biceps", R.drawable.imgbiceps, "Ejercicio para fortalecer las piernas.", List.of("biceps", "curl")));
        exercises.add(new Exercise("Press De Pecho", R.drawable.imgpecho, "Ejercicio para fortalecer las piernas.", List.of("pecho", "press")));
        exercises.add(new Exercise("Laterales De Hombro", R.drawable.imglatera, "Ejercicio para fortalecer las piernas.", List.of("hombro", "laterales")));
        exercises.add(new Exercise("Press Miliatar Hombro", R.drawable.imgmilitar, "Ejercicio para fortalecer las piernas.", List.of("hombro", "militar")));
        exercises.add(new Exercise("Pecho En polea alta", R.drawable.imgpechopolea, "Ejercicio para fortalecer las piernas.", List.of("pecho", "polea")));
        exercises.add(new Exercise("Fondos En Paralelas", R.drawable.imgfondosparelelas, "Ejercicio para fortalecer las piernas.", List.of("pecho", "fondos")));
        exercises.add(new Exercise("Prensa De Piernas Inclinada", R.drawable.prensa, "Ejercicio para fortalecer las piernas.", List.of("pierna", "prensa")));
        exercises.add(new Exercise("Levantamiento De Piernas Abdomen ", R.drawable.imgabdominales, "Ejercicio para fortalecer las piernas.", List.of("abdomen", "abdominales")));
        exercises.add(new Exercise("Curl En Predicador Con Barra ", R.drawable.imgpredicador, "Ejercicio para fortalecer las piernas.", List.of("biceps", "curl")));

         exerciseRecyclerView = findViewById(R.id.exerciseRecyclerView);
        searchEditText = findViewById(R.id.searchEditText);
        exerciseAdapter = new ExerciseAdapter(this, exercises);
        exerciseRecyclerView.setAdapter(exerciseAdapter);
        exerciseRecyclerView.setLayoutManager(new LinearLayoutManager(this));

         searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterExercises(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        Button backButton = findViewById(R.id.button_back);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CambioPantallas.CambioMenu(PantallaEjercicios.this);
                finish();
            }
        });
    }

    private void filterExercises(String query) {
        List<Exercise> filteredExercises = new ArrayList<>();
        if (query.isEmpty()) {
            filteredExercises.addAll(exercises);
        } else {
            for (Exercise exercise : exercises) {
                for (String keyword : exercise.getKeywords()) {
                    if (keyword.contains(query.toLowerCase())) {
                        filteredExercises.add(exercise);
                        break;
                    }
                }
            }
        }
        exerciseAdapter = new ExerciseAdapter(this, filteredExercises);
        exerciseRecyclerView.setAdapter(exerciseAdapter);
    }
}
