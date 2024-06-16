package com.example.gymapp.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DbHelper extends SQLiteOpenHelper {
    private static final int DATABASE_VERSION = 3;
    private static final String DATABASE_NAME = "usuarios.db";
    public static final String TABLA_USUARIOS = "t_users";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_USER = "user";
    public static final String COLUMN_PASS = "pass";

    // Constantes para la tabla de rutinas
    public static final String TABLE_RUTINAS = "t_rutinas";
    public static final String COLUMN_RUTINA_ID = "id";
    public static final String COLUMN_RUTINA_NOMBRE = "nombre";
    public static final String COLUMN_RUTINA_DESCRIPCION = "descripcion";
    public static final String COLUMN_RUTINA_EJERCICIOS = "ejercicios";
    public static final String COLUMN_RUTINA_SERIES_REPETICIONES = "series_repeticiones";
    public static final String COLUMN_RUTINA_DESCANSO = "descanso";

    public DbHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE " + TABLA_USUARIOS + " ("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_USER + " TEXT,"
                + COLUMN_PASS + " TEXT)");


        db.execSQL("CREATE TABLE " + TABLE_RUTINAS + " ("
                + COLUMN_RUTINA_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_RUTINA_NOMBRE + " TEXT,"
                + COLUMN_RUTINA_DESCRIPCION + " TEXT,"
                + COLUMN_RUTINA_EJERCICIOS + " TEXT,"
                + COLUMN_RUTINA_SERIES_REPETICIONES + " TEXT,"
                + COLUMN_RUTINA_DESCANSO + " TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLA_USUARIOS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RUTINAS);

        onCreate(db);
    }
}
