package com.example.gaspachando.model;

import java.time.LocalDate;

public class Caja {
    private String codigo;
    private double peso;
    private int cantElementos;
    private String tamañoPaquete;
    private String tipoEmpaquetado;
    private LocalDate fechaIngreso;
    private String ubicacion;
    private Destinatario destinatario;

    public Caja() {
    }

    public Caja(String codigo, double peso, int cantElementos, String tamañoPaquete, String tipoEmpaquetado, LocalDate fechaIngreso, String ubicacion, Destinatario destinatario) {
        this.codigo = codigo;
        this.peso = peso;
        this.cantElementos = cantElementos;
        this.tamañoPaquete = tamañoPaquete;
        this.tipoEmpaquetado = tipoEmpaquetado;
        this.fechaIngreso = fechaIngreso;
        this.ubicacion = ubicacion;
        this.destinatario = destinatario;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public int getCantElementos() {
        return cantElementos;
    }

    public void setCantElementos(int cantElementos) {
        this.cantElementos = cantElementos;
    }

    public String getTamañoPaquete() {
        return tamañoPaquete;
    }

    public void setTamañoPaquete(String tamañoPaquete) {
        this.tamañoPaquete = tamañoPaquete;
    }

    public String getTipoEmpaquetado() {
        return tipoEmpaquetado;
    }

    public void setTipoEmpaquetado(String tipoEmpaquetado) {
        this.tipoEmpaquetado = tipoEmpaquetado;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public Destinatario getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(Destinatario destinatario) {
        this.destinatario = destinatario;
    }
}

