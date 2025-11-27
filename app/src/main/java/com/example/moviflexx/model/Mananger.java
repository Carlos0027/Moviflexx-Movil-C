package com.example.moviflexx.model;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

public class Mananger {

    private ConexionBd conexionBd;

    private SQLiteDatabase db;

    public  Mananger(Context context){

        conexionBd = new ConexionBd(context);
    }

    public void openBdWr(){
        db=conexionBd.getWritableDatabase();
    }

    public void openBdRd(){
        db=conexionBd.getReadableDatabase();
    }

    public void closeBd(){
        db.close();
    }

    public long insertData(Datos datos) {
        openBdWr();
        ContentValues values = new ContentValues();
        values.put("NOMBRE", datos.getNombre());
        values.put("NUMERO", datos.getNumero());
        values.put("CORREO", datos.getCorreo());
        values.put("PASSWORD", datos.getPassword());
        values.put("CONFIRMPASSWORD", datos.getConfirmpassword());

        long id = db.insert("DATOS", null, values);

        closeBd();
        return id;
    }

}
