package com.example.moviflexx.model;

public class Datos {

    private String nombre;

    private int numero;

    private String correo;

    private String password;

    private String confirmpassword;

    public Datos(String nombre, int numero, String correo, String password, String confirmpassword){
        this.nombre = nombre;
        this.numero = numero;
        this.correo = correo;
        this.password = password;
        this.confirmpassword = confirmpassword;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setConfirmpassword(String confirmpassword) {
        this.confirmpassword = confirmpassword;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNumero() {
        return numero;
    }

    public String getCorreo() {
        return correo;
    }

    public String getPassword() {
        return password;
    }

    public String getConfirmpassword() {
        return confirmpassword;
    }
}
