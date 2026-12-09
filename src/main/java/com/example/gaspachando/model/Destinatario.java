package com.example.gaspachando.model;

public class Destinatario {
    private String nombre;
    private String apPaterno;
    private String apMaterno;
    private String rut;
    private String direccion;
    private String telefono;
    private int numeroPaquetes;

    public Destinatario() {
    }

    public Destinatario(String nombre, String apPaterno, String apMaterno, String rut, String direccion, String telefono, int numeroPaquetes) {
        this.nombre = nombre;
        this.apPaterno = apPaterno;
        this.apMaterno = apMaterno;
        this.rut = rut;
        this.direccion = direccion;
        this.telefono = telefono;
        this.numeroPaquetes = numeroPaquetes;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if(nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombre = nombre;
    }

    public String getApPaterno() {
        return apPaterno;
    }

    public void setApPaterno(String apPaterno) {
        if(apPaterno == null || apPaterno.isBlank()){
            throw new IllegalArgumentException("El Apellido no puede estar vacio");
        }
        this.apPaterno = apPaterno;
    }

    public String getApMaterno() {
        return apMaterno;
    }

    public void setApMaterno(String apMaterno) {
        if(apMaterno == null || apMaterno.isBlank()){
            throw new IllegalArgumentException("El Apellido no puede estar vacio");
        }
        this.apMaterno = apMaterno;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if(rut == null || rut.isBlank()){
            throw new IllegalArgumentException("El Rut no puede estar vacio");
        }
        this.rut = rut;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        if(direccion == null || direccion.isBlank()){
            throw new IllegalArgumentException("La direccion no puede estar vacia");
        }
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if(telefono == null || telefono.isBlank()){
            throw new IllegalArgumentException("El telefono no puede estar vacio");
        }
        this.telefono = telefono;
    }

    public int getNumeroPaquetes() {
        return numeroPaquetes;
    }

    public void setNumeroPaquetes(int numeroPaquetes) {
        this.numeroPaquetes = numeroPaquetes;
    }

    public String getNombreCompleto(){
        return nombre + " " + apPaterno + " " + apMaterno;
    }


}
