package com.example.gymapp.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import androidx.annotation.Nullable;

public class DbUsuarios extends DbHelper {

    Context context;
    private SQLiteDatabase database;
    private DbHelper dbHelper;

    public DbUsuarios(@Nullable Context context) {
        super(context);
        this.context = context;
        dbHelper = new DbHelper(context);
        database = dbHelper.getWritableDatabase();
    }

    public long ingresarUsuarios(String usuario, String pass) {
        long id =1;

        try{
            DbHelper dbHelper = new DbHelper(context);
            SQLiteDatabase db = dbHelper.getWritableDatabase();

            ContentValues values = new ContentValues();
            values.put("user", usuario);
            values.put("pass",  pass);

            id = db.insert(TABLA_USUARIOS, null, values);
        }catch (Exception ex) {
            ex.toString();
        }
        return id;
    }


    public boolean verificarUsuario(String usuario, String contraseña) {
        String[] columns = { "id" };
        String selection = "user = ? AND pass = ?";
        String[] selectionArgs = { usuario, contraseña };

        Log.d("DEBUG", "user: " + usuario);
        Log.d("DEBUG", "pass: " + contraseña);

        Cursor cursor = database.query(TABLA_USUARIOS, columns, selection, selectionArgs, null, null, null);
        boolean existeUsuario = cursor.getCount() > 0;
        cursor.close();
        return existeUsuario;
    }

    public boolean usuarioExiste(String usuario) {
        String[] columns = { "user" };
        String selection = "user = ?";
        String[] selectionArgs = { usuario };
        String limit = "1";

        Cursor cursor = database.query(TABLA_USUARIOS, columns, selection, selectionArgs, null, null, null, limit);
        boolean exists = (cursor.getCount() > 0);
        cursor.close();
        return exists;
    }
}


