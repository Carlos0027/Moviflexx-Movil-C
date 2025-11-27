package com.example.moviflexx.controller;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.moviflexx.R;
import com.example.moviflexx.model.Datos;
import com.example.moviflexx.model.Mananger;

public class Register extends AppCompatActivity {

    // ✅ Declarar variables como atributos de la clase
    Mananger mananger;
    EditText et_nombres, et_phone, et_email, et_password, et_confirm_password;
    Button btn_register;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // ✅ Inicializar variables correctamente
        et_nombres = findViewById(R.id.et_nombres);
        et_phone = findViewById(R.id.et_phone);
        et_email = findViewById(R.id.et_email);
        et_password = findViewById(R.id.et_password);
        et_confirm_password = findViewById(R.id.et_confirm_password);
        btn_register = findViewById(R.id.btn_register);

        // ✅ Crear manager de BD correctamente
        mananger = new Mananger(Register.this);

        btn_register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String nombre = et_nombres.getText().toString();
                String phoneText = et_phone.getText().toString();
                String correo = et_email.getText().toString();
                String password = et_password.getText().toString();
                String confirmPassword = et_confirm_password.getText().toString();

                // ✅ Validar que el número no esté vacío
                if (phoneText.isEmpty()) {
                    Toast.makeText(Register.this, "Ingresa el número", Toast.LENGTH_SHORT).show();
                    return;
                }

                // ✅ Convertir número correctamente
                int numero = Integer.parseInt(phoneText);

                // ✅ Validar contraseñas
                if (!password.equals(confirmPassword)) {
                    Toast.makeText(Register.this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show();
                    return;
                }

                // ✅ Crear objeto
                Datos datos = new Datos(nombre, numero, correo, password, confirmPassword);

                // ✅ Insertar y capturar ID
                long resul = mananger.insertData(datos);

                if (resul > 0) {
                    Toast.makeText(Register.this, "DATOS INSERTADOS ✅ ID: ", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(Register.this, "ERROR AL INSERTAR DATOS ❌", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // ✅ Solo un Toast final BD creada
        Toast.makeText(this, "BD CREADA", Toast.LENGTH_SHORT).show();
    }
}
