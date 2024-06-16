package com.example.gymapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.HorizontalScrollView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.gymapp.funciones.BackgroundUtils;
import com.example.gymapp.funciones.CambioPantallas;

import com.example.gymapp.funciones.CambioPantallas;

public class DietaMediterranea extends AppCompatActivity {
    TextView tituloDieta;
    TextView detalleDieta;

    // Peso normal
    TextView desayunoNormalLunes, almuerzoNormalLunes, cenaNormalLunes, meriendaNormalLunes;
    TextView desayunoNormalMartes, almuerzoNormalMartes, cenaNormalMartes, meriendaNormalMartes;
    TextView desayunoNormalMiercoles, almuerzoNormalMiercoles, cenaNormalMiercoles, meriendaNormalMiercoles;
    TextView desayunoNormalJueves, almuerzoNormalJueves, cenaNormalJueves, meriendaNormalJueves;
    TextView desayunoNormalViernes, almuerzoNormalViernes, cenaNormalViernes, meriendaNormalViernes;
    TextView desayunoNormalSabado, almuerzoNormalSabado, cenaNormalSabado, meriendaNormalSabado;
    TextView desayunoNormalDomingo, almuerzoNormalDomingo, cenaNormalDomingo, meriendaNormalDomingo;

    // Sobrepeso
    TextView desayunoSobrepesoLunes, almuerzoSobrepesoLunes, cenaSobrepesoLunes, meriendaSobrepesoLunes;
    TextView desayunoSobrepesoMartes, almuerzoSobrepesoMartes, cenaSobrepesoMartes, meriendaSobrepesoMartes;
    TextView desayunoSobrepesoMiercoles, almuerzoSobrepesoMiercoles, cenaSobrepesoMiercoles, meriendaSobrepesoMiercoles;
    TextView desayunoSobrepesoJueves, almuerzoSobrepesoJueves, cenaSobrepesoJueves, meriendaSobrepesoJueves;
    TextView desayunoSobrepesoViernes, almuerzoSobrepesoViernes, cenaSobrepesoViernes, meriendaSobrepesoViernes;
    TextView desayunoSobrepesoSabado, almuerzoSobrepesoSabado, cenaSobrepesoSabado, meriendaSobrepesoSabado;
    TextView desayunoSobrepesoDomingo, almuerzoSobrepesoDomingo, cenaSobrepesoDomingo, meriendaSobrepesoDomingo;

    // Bajo peso
    TextView desayunoBajoPesoLunes, almuerzoBajoPesoLunes, cenaBajoPesoLunes, meriendaBajoPesoLunes;
    TextView desayunoBajoPesoMartes, almuerzoBajoPesoMartes, cenaBajoPesoMartes, meriendaBajoPesoMartes;
    TextView desayunoBajoPesoMiercoles, almuerzoBajoPesoMiercoles, cenaBajoPesoMiercoles, meriendaBajoPesoMiercoles;
    TextView desayunoBajoPesoJueves, almuerzoBajoPesoJueves, cenaBajoPesoJueves, meriendaBajoPesoJueves;
    TextView desayunoBajoPesoViernes, almuerzoBajoPesoViernes, cenaBajoPesoViernes, meriendaBajoPesoViernes;
    TextView desayunoBajoPesoSabado, almuerzoBajoPesoSabado, cenaBajoPesoSabado, meriendaBajoPesoSabado;
    TextView desayunoBajoPesoDomingo, almuerzoBajoPesoDomingo, cenaBajoPesoDomingo, meriendaBajoPesoDomingo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dieta_mediterranea);
        tituloDieta = findViewById(R.id.titulo_dieta);
        detalleDieta = findViewById(R.id.detalle_dieta);

        BackgroundUtils.applyUserBackground(this);

        // Peso normal
        desayunoNormalLunes = findViewById(R.id.desayuno_normal_lunes);
        almuerzoNormalLunes = findViewById(R.id.almuerzo_normal_lunes);
        cenaNormalLunes = findViewById(R.id.cena_normal_lunes);
        meriendaNormalLunes = findViewById(R.id.merienda_normal_lunes);
        desayunoNormalMartes = findViewById(R.id.desayuno_normal_martes);
        almuerzoNormalMartes = findViewById(R.id.almuerzo_normal_martes);
        cenaNormalMartes = findViewById(R.id.cena_normal_martes);
        meriendaNormalMartes = findViewById(R.id.merienda_normal_martes);
        desayunoNormalMiercoles = findViewById(R.id.desayuno_normal_miercoles);
        almuerzoNormalMiercoles = findViewById(R.id.almuerzo_normal_miercoles);
        cenaNormalMiercoles = findViewById(R.id.cena_normal_miercoles);
        meriendaNormalMiercoles = findViewById(R.id.merienda_normal_miercoles);
        desayunoNormalJueves = findViewById(R.id.desayuno_normal_jueves);
        almuerzoNormalJueves = findViewById(R.id.almuerzo_normal_jueves);
        cenaNormalJueves = findViewById(R.id.cena_normal_jueves);
        meriendaNormalJueves = findViewById(R.id.merienda_normal_jueves);
        desayunoNormalViernes = findViewById(R.id.desayuno_normal_viernes);
        almuerzoNormalViernes = findViewById(R.id.almuerzo_normal_viernes);
        cenaNormalViernes = findViewById(R.id.cena_normal_viernes);
        meriendaNormalViernes = findViewById(R.id.merienda_normal_viernes);
        desayunoNormalSabado = findViewById(R.id.desayuno_normal_sabado);
        almuerzoNormalSabado = findViewById(R.id.almuerzo_normal_sabado);
        cenaNormalSabado = findViewById(R.id.cena_normal_sabado);
        meriendaNormalSabado = findViewById(R.id.merienda_normal_sabado);
        desayunoNormalDomingo = findViewById(R.id.desayuno_normal_domingo);
        almuerzoNormalDomingo = findViewById(R.id.almuerzo_normal_domingo);
        cenaNormalDomingo = findViewById(R.id.cena_normal_domingo);
        meriendaNormalDomingo = findViewById(R.id.merienda_normal_domingo);

        // Sobrepeso
        desayunoSobrepesoLunes = findViewById(R.id.desayuno_sobrepeso_lunes);
        almuerzoSobrepesoLunes = findViewById(R.id.almuerzo_sobrepeso_lunes);
        cenaSobrepesoLunes = findViewById(R.id.cena_sobrepeso_lunes);
        meriendaSobrepesoLunes = findViewById(R.id.merienda_sobrepeso_lunes);
        desayunoSobrepesoMartes = findViewById(R.id.desayuno_sobrepeso_martes);
        almuerzoSobrepesoMartes = findViewById(R.id.almuerzo_sobrepeso_martes);
        cenaSobrepesoMartes = findViewById(R.id.cena_sobrepeso_martes);
        meriendaSobrepesoMartes = findViewById(R.id.merienda_sobrepeso_martes);
        desayunoSobrepesoMiercoles = findViewById(R.id.desayuno_sobrepeso_miercoles);
        almuerzoSobrepesoMiercoles = findViewById(R.id.almuerzo_sobrepeso_miercoles);
        cenaSobrepesoMiercoles = findViewById(R.id.cena_sobrepeso_miercoles);
        meriendaSobrepesoMiercoles = findViewById(R.id.merienda_sobrepeso_miercoles);
        desayunoSobrepesoJueves = findViewById(R.id.desayuno_sobrepeso_jueves);
        almuerzoSobrepesoJueves = findViewById(R.id.almuerzo_sobrepeso_jueves);
        cenaSobrepesoJueves = findViewById(R.id.cena_sobrepeso_jueves);
        meriendaSobrepesoJueves = findViewById(R.id.merienda_sobrepeso_jueves);
        desayunoSobrepesoViernes = findViewById(R.id.desayuno_sobrepeso_viernes);
        almuerzoSobrepesoViernes = findViewById(R.id.almuerzo_sobrepeso_viernes);
        cenaSobrepesoViernes = findViewById(R.id.cena_sobrepeso_viernes);
        meriendaSobrepesoViernes = findViewById(R.id.merienda_sobrepeso_viernes);
        desayunoSobrepesoSabado = findViewById(R.id.desayuno_sobrepeso_sabado);
        almuerzoSobrepesoSabado = findViewById(R.id.almuerzo_sobrepeso_sabado);
        cenaSobrepesoSabado = findViewById(R.id.cena_sobrepeso_sabado);
        meriendaSobrepesoSabado = findViewById(R.id.merienda_sobrepeso_sabado);
        desayunoSobrepesoDomingo = findViewById(R.id.desayuno_sobrepeso_domingo);
        almuerzoSobrepesoDomingo = findViewById(R.id.almuerzo_sobrepeso_domingo);
        cenaSobrepesoDomingo = findViewById(R.id.cena_sobrepeso_domingo);
        meriendaSobrepesoDomingo = findViewById(R.id.merienda_sobrepeso_domingo);

        // Bajo peso
        desayunoBajoPesoLunes = findViewById(R.id.desayuno_bajo_peso_lunes);
        almuerzoBajoPesoLunes = findViewById(R.id.almuerzo_bajo_peso_lunes);
        cenaBajoPesoLunes = findViewById(R.id.cena_bajo_peso_lunes);
        meriendaBajoPesoLunes = findViewById(R.id.merienda_bajo_peso_lunes);
        desayunoBajoPesoMartes = findViewById(R.id.desayuno_bajo_peso_martes);
        almuerzoBajoPesoMartes = findViewById(R.id.almuerzo_bajo_peso_martes);
        cenaBajoPesoMartes = findViewById(R.id.cena_bajo_peso_martes);
        meriendaBajoPesoMartes = findViewById(R.id.merienda_bajo_peso_martes);
        desayunoBajoPesoMiercoles = findViewById(R.id.desayuno_bajo_peso_miercoles);
        almuerzoBajoPesoMiercoles = findViewById(R.id.almuerzo_bajo_peso_miercoles);
        cenaBajoPesoMiercoles = findViewById(R.id.cena_bajo_peso_miercoles);
        meriendaBajoPesoMiercoles = findViewById(R.id.merienda_bajo_peso_miercoles);
        desayunoBajoPesoJueves = findViewById(R.id.desayuno_bajo_peso_jueves);
        almuerzoBajoPesoJueves = findViewById(R.id.almuerzo_bajo_peso_jueves);
        cenaBajoPesoJueves = findViewById(R.id.cena_bajo_peso_jueves);
        meriendaBajoPesoJueves = findViewById(R.id.merienda_bajo_peso_jueves);
        desayunoBajoPesoViernes = findViewById(R.id.desayuno_bajo_peso_viernes);
        almuerzoBajoPesoViernes = findViewById(R.id.almuerzo_bajo_peso_viernes);
        cenaBajoPesoViernes = findViewById(R.id.cena_bajo_peso_viernes);
        meriendaBajoPesoViernes = findViewById(R.id.merienda_bajo_peso_viernes);
        desayunoBajoPesoSabado = findViewById(R.id.desayuno_bajo_peso_sabado);
        almuerzoBajoPesoSabado = findViewById(R.id.almuerzo_bajo_peso_sabado);
        cenaBajoPesoSabado = findViewById(R.id.cena_bajo_peso_sabado);
        meriendaBajoPesoSabado = findViewById(R.id.merienda_bajo_peso_sabado);
        desayunoBajoPesoDomingo = findViewById(R.id.desayuno_bajo_peso_domingo);
        almuerzoBajoPesoDomingo = findViewById(R.id.almuerzo_bajo_peso_domingo);
        cenaBajoPesoDomingo = findViewById(R.id.cena_bajo_peso_domingo);
        meriendaBajoPesoDomingo = findViewById(R.id.merienda_bajo_peso_domingo);

        String nombreDieta = getIntent().getStringExtra("nombreDieta");
        tituloDieta.setText(nombreDieta);

        if ("Dieta Mediterránea".equals(nombreDieta)) {
            detalleDieta.setText("La dieta mediterránea se basa en los patrones alimentarios tradicionales de los países mediterráneos. Incluye un alto consumo de frutas, verduras, legumbres, frutos secos, semillas, aceite de oliva, pescado y mariscos. El consumo de carnes rojas es limitado, mientras que el vino se consume con moderación.");

            // Set meals for normal weight
            desayunoNormalLunes.setText("Frutas 200g - Desayuno");
            almuerzoNormalLunes.setText("Pescado 150g, Ensalada 200g - Almuerzo");
            cenaNormalLunes.setText("Pollo 100g, Verduras 200g - Cena");
            meriendaNormalLunes.setText("Nueces 50g - Merienda");

            desayunoNormalMartes.setText("Yogurt 200g - Desayuno");
            almuerzoNormalMartes.setText("Pasta 200g, Verduras 200g - Almuerzo");
            cenaNormalMartes.setText("Pescado 150g, Ensalada 200g - Cena");
            meriendaNormalMartes.setText("Frutas 150g - Merienda");

            desayunoNormalMiercoles.setText("Avena 150g, Frutas 100g - Desayuno");
            almuerzoNormalMiercoles.setText("Pollo 150g, Verduras 200g - Almuerzo");
            cenaNormalMiercoles.setText("Pasta 200g, Ensalada 200g - Cena");
            meriendaNormalMiercoles.setText("Yogurt 150g - Merienda");

            desayunoNormalJueves.setText("Tostadas 100g, Aguacate 50g - Desayuno");
            almuerzoNormalJueves.setText("Pescado 150g, Arroz 200g - Almuerzo");
            cenaNormalJueves.setText("Pollo 100g, Ensalada 200g - Cena");
            meriendaNormalJueves.setText("Nueces 50g - Merienda");

            desayunoNormalViernes.setText("Frutas 200g - Desayuno");
            almuerzoNormalViernes.setText("Pescado 150g, Verduras 200g - Almuerzo");
            cenaNormalViernes.setText("Pollo 100g, Arroz 200g - Cena");
            meriendaNormalViernes.setText("Yogurt 150g - Merienda");

            desayunoNormalSabado.setText("Avena 150g, Frutas 100g - Desayuno");
            almuerzoNormalSabado.setText("Pasta 200g, Ensalada 200g - Almuerzo");
            cenaNormalSabado.setText("Pescado 150g, Verduras 200g - Cena");
            meriendaNormalSabado.setText("Frutas 150g - Merienda");

            desayunoNormalDomingo.setText("Yogurt 200g - Desayuno");
            almuerzoNormalDomingo.setText("Pollo 150g, Ensalada 200g - Almuerzo");
            cenaNormalDomingo.setText("Pasta 200g, Verduras 200g - Cena");
            meriendaNormalDomingo.setText("Nueces 50g - Merienda");

            // Set meals for overweight
            desayunoSobrepesoLunes.setText("Frutas 150g - Desayuno");
            almuerzoSobrepesoLunes.setText("Pescado 100g, Ensalada 150g - Almuerzo");
            cenaSobrepesoLunes.setText("Pollo 75g, Verduras 150g - Cena");
            meriendaSobrepesoLunes.setText("Nueces 30g - Merienda");

            desayunoSobrepesoMartes.setText("Yogurt 150g - Desayuno");
            almuerzoSobrepesoMartes.setText("Pasta 150g, Verduras 150g - Almuerzo");
            cenaSobrepesoMartes.setText("Pescado 100g, Ensalada 150g - Cena");
            meriendaSobrepesoMartes.setText("Frutas 100g - Merienda");

            desayunoSobrepesoMiercoles.setText("Avena 100g, Frutas 75g - Desayuno");
            almuerzoSobrepesoMiercoles.setText("Pollo 100g, Verduras 150g - Almuerzo");
            cenaSobrepesoMiercoles.setText("Pasta 150g, Ensalada 150g - Cena");
            meriendaSobrepesoMiercoles.setText("Yogurt 100g - Merienda");

            desayunoSobrepesoJueves.setText("Tostadas 75g, Aguacate 30g - Desayuno");
            almuerzoSobrepesoJueves.setText("Pescado 100g, Arroz 150g - Almuerzo");
            cenaSobrepesoJueves.setText("Pollo 75g, Ensalada 150g - Cena");
            meriendaSobrepesoJueves.setText("Nueces 30g - Merienda");

            desayunoSobrepesoViernes.setText("Frutas 150g - Desayuno");
            almuerzoSobrepesoViernes.setText("Pescado 100g, Verduras 150g - Almuerzo");
            cenaSobrepesoViernes.setText("Pollo 75g, Arroz 150g - Cena");
            meriendaSobrepesoViernes.setText("Yogurt 100g - Merienda");

            desayunoSobrepesoSabado.setText("Avena 100g, Frutas 75g - Desayuno");
            almuerzoSobrepesoSabado.setText("Pasta 150g, Ensalada 150g - Almuerzo");
            cenaSobrepesoSabado.setText("Pescado 100g, Verduras 150g - Cena");
            meriendaSobrepesoSabado.setText("Frutas 100g - Merienda");

            desayunoSobrepesoDomingo.setText("Yogurt 150g - Desayuno");
            almuerzoSobrepesoDomingo.setText("Pollo 100g, Ensalada 150g - Almuerzo");
            cenaSobrepesoDomingo.setText("Pasta 150g, Verduras 150g - Cena");
            meriendaSobrepesoDomingo.setText("Nueces 30g - Merienda");

            // Set meals for underweight
            desayunoBajoPesoLunes.setText("Frutas 250g - Desayuno");
            almuerzoBajoPesoLunes.setText("Pescado 200g, Ensalada 250g - Almuerzo");
            cenaBajoPesoLunes.setText("Pollo 150g, Verduras 250g - Cena");
            meriendaBajoPesoLunes.setText("Nueces 75g - Merienda");

            desayunoBajoPesoMartes.setText("Yogurt 250g - Desayuno");
            almuerzoBajoPesoMartes.setText("Pasta 250g, Verduras 250g - Almuerzo");
            cenaBajoPesoMartes.setText("Pescado 200g, Ensalada 250g - Cena");
            meriendaBajoPesoMartes.setText("Frutas 200g - Merienda");

            desayunoBajoPesoMiercoles.setText("Avena 200g, Frutas 150g - Desayuno");
            almuerzoBajoPesoMiercoles.setText("Pollo 200g, Verduras 250g - Almuerzo");
            cenaBajoPesoMiercoles.setText("Pasta 250g, Ensalada 250g - Cena");
            meriendaBajoPesoMiercoles.setText("Yogurt 200g - Merienda");

            desayunoBajoPesoJueves.setText("Tostadas 150g, Aguacate 75g - Desayuno");
            almuerzoBajoPesoJueves.setText("Pescado 200g, Arroz 250g - Almuerzo");
            cenaBajoPesoJueves.setText("Pollo 150g, Ensalada 250g - Cena");
            meriendaBajoPesoJueves.setText("Nueces 75g - Merienda");

            desayunoBajoPesoViernes.setText("Frutas 250g - Desayuno");
            almuerzoBajoPesoViernes.setText("Pescado 200g, Verduras 250g - Almuerzo");
            cenaBajoPesoViernes.setText("Pollo 150g, Arroz 250g - Cena");
            meriendaBajoPesoViernes.setText("Yogurt 200g - Merienda");

            desayunoBajoPesoSabado.setText("Avena 200g, Frutas 150g - Desayuno");
            almuerzoBajoPesoSabado.setText("Pasta 250g, Ensalada 250g - Almuerzo");
            cenaBajoPesoSabado.setText("Pescado 200g, Verduras 250g - Cena");
            meriendaBajoPesoSabado.setText("Frutas 200g - Merienda");

            desayunoBajoPesoDomingo.setText("Yogurt 250g - Desayuno");
            almuerzoBajoPesoDomingo.setText("Pollo 200g, Ensalada 250g - Almuerzo");
            cenaBajoPesoDomingo.setText("Pasta 250g, Verduras 250g - Cena");
            meriendaBajoPesoDomingo.setText("Nueces 75g - Merienda");
        }
        Button backButton = findViewById(R.id.button_back);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CambioPantallas.CambioDietas(DietaMediterranea.this);
                finish();
            }
        });
    }
}
