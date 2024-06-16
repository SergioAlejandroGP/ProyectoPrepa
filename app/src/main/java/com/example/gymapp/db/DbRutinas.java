package com.example.gymapp.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.gymapp.funciones.Rutina;

import java.util.ArrayList;
import java.util.List;

public class DbRutinas extends DbHelper {
    private SQLiteDatabase database;

    public DbRutinas(Context context) {
        super(context);
        database = getWritableDatabase();
        inicializarDatosPorDefecto();
    }

    private void inicializarDatosPorDefecto() {

        if (obtenerNumeroDeRutinas() == 0) {
            agregarRutina(new Rutina(
                    "Rutina para principiantes",
                    "Rutina diseñada para principiantes en el gimnasio",
                    "Press de banca, Sentadillas, Dominadas, Plancha",
                    "3 series de 10 repeticiones cada ejercicio",
                    "1 minuto de descanso entre cada serie"
            ));

            agregarRutina(new Rutina(
                    "Rutina de fuerza avanzada",
                    "Rutina intensa para aumentar la fuerza muscular",
                    "Peso muerto, Press militar, Fondos en paralelas, Peso corporal",
                    "5 series de 5 repeticiones cada ejercicio",
                    "2 minutos de descanso entre cada serie"
            ));

            agregarRutina(new Rutina(
                    "Rutina de cardio",
                    "Rutina cardiovascular para mejorar resistencia y quemar calorías",
                    "Correr en cinta, Saltos al cajón, Remo en máquina, Burpees",
                    "Intervalos de 1 minuto de actividad seguido de 30 segundos de descanso",
                    "Descanso activo entre ejercicios"
            ));
        }
    }
    private int obtenerNumeroDeRutinas() {
        Cursor cursor = database.rawQuery("SELECT COUNT(*) FROM " + TABLE_RUTINAS, null);
        cursor.moveToFirst();
        int count = cursor.getInt(0);
        cursor.close();
        return count;
    }

    public long agregarRutina(Rutina rutina) {
        ContentValues values = new ContentValues();
        values.put(COLUMN_RUTINA_NOMBRE, rutina.getNombre());
        values.put(COLUMN_RUTINA_DESCRIPCION, rutina.getDescripcion());
        values.put(COLUMN_RUTINA_EJERCICIOS, rutina.getEjercicios());
        values.put(COLUMN_RUTINA_SERIES_REPETICIONES, rutina.getSeriesRepeticiones());
        values.put(COLUMN_RUTINA_DESCANSO, rutina.getDescanso());

        return database.insert(TABLE_RUTINAS, null, values);
    }

    public List<Rutina> obtenerTodasLasRutinas() {
        List<Rutina> rutinas = new ArrayList<>();
        Cursor cursor = database.query(TABLE_RUTINAS, null, null, null, null, null, null);
        if (cursor.moveToFirst()) {
            do {
                String nombre = cursor.getString(cursor.getColumnIndex(COLUMN_RUTINA_NOMBRE));
                String descripcion = cursor.getString(cursor.getColumnIndex(COLUMN_RUTINA_DESCRIPCION));
                String ejercicios = cursor.getString(cursor.getColumnIndex(COLUMN_RUTINA_EJERCICIOS));
                String seriesRepeticiones = cursor.getString(cursor.getColumnIndex(COLUMN_RUTINA_SERIES_REPETICIONES));
                String descanso = cursor.getString(cursor.getColumnIndex(COLUMN_RUTINA_DESCANSO));

                Rutina rutina = new Rutina(nombre, descripcion, ejercicios, seriesRepeticiones, descanso);
                rutinas.add(rutina);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return rutinas;
    }

    public void eliminarRutina(String nombreRutina) {
        database.delete(TABLE_RUTINAS, COLUMN_RUTINA_NOMBRE + " = ?", new String[]{nombreRutina});
    }
}
