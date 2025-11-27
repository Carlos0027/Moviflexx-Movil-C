package com.example.moviflexx.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.example.moviflexx.R;

public class Bienvenido extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_bienvenido);

    }
    public void irLogin(View view){
        Intent siguiente = new Intent( Bienvenido.this, Login.class);
        startActivity(siguiente);
    }
}