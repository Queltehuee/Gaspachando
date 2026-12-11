package com.example.gaspachando.model;

public class Destinatario {
    private String rut;
    private String nombre;
    private String apPaterno;
    private String apMaterno;
    private String direccion;
    private String telefono;
    private int numeroPaquetes;

    public Destinatario() {
    }

    public Destinatario(String rut, String nombre, String apPaterno, String apMaterno, String direccion, String telefono, int numeroPaquetes) {
        setRut(rut);
        setNombre(nombre);
        setApPaterno(apPaterno);
        setApMaterno(apMaterno);
        setDireccion(direccion);
        setTelefono(telefono);
        this.numeroPaquetes = numeroPaquetes;
    }

    public Destinatario(String rut, String nombre, String apPaterno, String apMaterno, String direccion, String telefono) {
        this(rut, nombre, apPaterno, apMaterno, direccion, telefono, 0);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombre = nombre.trim();
    }

    public String getApPaterno() {
        return apPaterno;
    }

    public void setApPaterno(String apPaterno) {
        if (apPaterno == null || apPaterno.isBlank()) {
            throw new IllegalArgumentException("El Apellido Paterno no puede estar vacio");
        }
        this.apPaterno = apPaterno.trim();
    }

    public String getApMaterno() {
        return apMaterno;
    }

    public void setApMaterno(String apMaterno) {
        if (apMaterno == null || apMaterno.isBlank()) {
            throw new IllegalArgumentException("El Apellido Materno no puede estar vacio");
        }
        this.apMaterno = apMaterno.trim();
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || !rut.trim().matches("[0-9]{7,8}-[0-9Kk]")) {
            throw new IllegalArgumentException("RUT inválido (formato esperado: 12345678-9)");
        }
        this.rut = rut.trim().toUpperCase();
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        if (direccion == null || direccion.isBlank()) {
            throw new IllegalArgumentException("La direccion no puede estar vacia");
        }
        this.direccion = direccion.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || !telefono.trim().matches("[0-9]{9}")) {
            throw new IllegalArgumentException("El telefono debe tener 9 digitos numéricos sin espacios");
        }
        this.telefono = telefono.trim();
    }

    public int getNumeroPaquetes() {
        return numeroPaquetes;
    }

    public void setNumeroPaquetes(int numeroPaquetes) {
        this.numeroPaquetes = numeroPaquetes;
    }

    public String getNombreCompleto() {
        return nombre + " " + apPaterno + " " + apMaterno;
    }

    public void sumarPaquete() {
        if (numeroPaquetes >= 6) {
            throw new IllegalArgumentException("El destinatario ya tiene el máximo de 6 paquetes en bodega");
        }
        numeroPaquetes++;
    }

    public void paqueteEntregado() {
        if (numeroPaquetes > 0) {
            numeroPaquetes--;
        }
    }
}