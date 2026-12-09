package com.example.gaspachando.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Caja {
    private String codigo;
    private double peso;
    private int cantElementos;
    private String tamanoPaquete;
    private String tipoEmpaquetado;
    private LocalDate fechaIngreso;
    private LocalDate fechaSalida;
    private LocalDate fechaReingreso;
    private int costoTotal;
    private String estado;
    private String ubicacion;
    private Destinatario destinatario;

    public Caja() {
    }

    public Caja(String codigo, double peso, int cantElementos, String tamanoPaquete, String tipoEmpaquetado, LocalDate fechaIngreso, LocalDate fechaSalida, LocalDate fechaReingreso, int costoTotal, String estado, String ubicacion, Destinatario destinatario) {
        this.codigo = codigo;
        this.peso = peso;
        this.cantElementos = cantElementos;
        this.tamanoPaquete = tamanoPaquete;
        this.tipoEmpaquetado = tipoEmpaquetado;
        this.fechaIngreso = fechaIngreso;
        this.fechaSalida = fechaSalida;
        this.fechaReingreso = fechaReingreso;
        this.costoTotal = costoTotal;
        this.estado = estado;
        this.ubicacion = ubicacion;
        this.destinatario = destinatario;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El codigo no puede estar vacio");
        }
        this.codigo = codigo;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (peso <= 0){
            throw new IllegalArgumentException("El peso no puede ser menor o igual a cero");
        }
        this.peso = peso;
    }

    public int getCantElementos() {
        return cantElementos;
    }

    public void setCantElementos(int cantElementos) {
        if (cantElementos <= 0){
            throw new IllegalArgumentException("La cantidad de elementos no puede ser menor o igual a cero");
        }
        this.cantElementos = cantElementos;
    }

    public String getTamanoPaquete() {
        return tamanoPaquete;
    }

    public void setTamanoPaquete(String tamanoPaquete) {
        this.tamanoPaquete = tamanoPaquete;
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

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public LocalDate getFechaReingreso() {
        return fechaReingreso;
    }

    public void setFechaReingreso(LocalDate fechaReingreso) {
        this.fechaReingreso = fechaReingreso;
    }

    public int getCostoTotal() {
        return costoTotal;
    }

    public void setCostoTotal(int costoTotal) {
        this.costoTotal = costoTotal;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        if(ubicacion == null || ubicacion.isBlank()){
            throw new IllegalArgumentException("La ubicacion no puede estar vacia");
        }
        this.ubicacion = ubicacion;
    }

    public Destinatario getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(Destinatario destinatario) {
        this.destinatario = destinatario;
    }
}

