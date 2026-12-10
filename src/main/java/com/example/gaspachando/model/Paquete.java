package com.example.gaspachando.model;

import java.time.LocalDate;

public abstract class Paquete {

    private static final int COSTO_BASE = 10000;

    private String codigo;
    private double peso;
    private int cantElementos;
    private String tamanoPaquete;
    private String tipoEmpaquetado;
    private LocalDate fechaIngreso;
    private LocalDate fechaSalida;
    private LocalDate fechaReingreso;
    private String estado;
    private String ubicacion;
    private Destinatario destinatario;

    public Paquete() {
    }

    public Paquete(String codigo, double peso, int cantElementos, String tamanoPaquete, String tipoEmpaquetado, LocalDate fechaIngreso, LocalDate fechaSalida, LocalDate fechaReingreso, String ubicacion, Destinatario destinatario) {
        setCodigo(codigo);
        setPeso(peso);
        setCantElementos(cantElementos);
        setTamanoPaquete(tamanoPaquete);
        this.tipoEmpaquetado = tipoEmpaquetado;
        setFechaIngreso(fechaIngreso);
        this.fechaSalida = fechaSalida;
        this.fechaReingreso = fechaReingreso;
        this.estado = "Almacenado";
        setUbicacion(ubicacion);
        this.destinatario = destinatario;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null || !codigo.matches("[A-Za-z]{2}[0-9]{4}")) {
            throw new IllegalArgumentException("El codigo debe tener 2 letras y 4 digitos");
        }
        this.codigo = codigo.toUpperCase();
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (peso < 1 || peso > 100){
            throw new IllegalArgumentException("Peso tiene que estar entre 1 y 100 kg");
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
        if(tamanoPaquete == null || tamanoPaquete.isBlank()){
            throw new IllegalArgumentException("Tamaño de paquete no puede estar vacio");
        }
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
        if (fechaIngreso == null) {
            throw new IllegalArgumentException("Debe seleccionar una fecha de ingreso");
        }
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

    public int getCostoTotal() {
        return calcularCosto() + recargo();
    }

    public abstract int calcularCosto();

    public int recargo()
    {
        if(fechaReingreso == null)
        {
            return 0;
        }
        int dias = (int) (LocalDate.now().toEpochDay() - fechaReingreso.toEpochDay());
        return 20000 + 5000 * dias;
    }

    protected int calcularCostoTamano(){
        if(tamanoPaquete.equals("Chico"))
        {
            return COSTO_BASE;
        }
        else if(tamanoPaquete.equals("Mediano"))
        {
            return (int) (COSTO_BASE * 1.25);
        }
        else if(tamanoPaquete.equals("Grande")) {
            return (int) (COSTO_BASE * 1.5);
        }
        else
        {
            throw new IllegalArgumentException("Tamaño de paquete no valido");
        }
    }

    protected int calcularCostoPeso(){
        int costoTamano = calcularCostoTamano();

        if(peso <= 5)
        {
            return (int) (costoTamano * 1.15);
        }
        else if(peso <= 35)
        {
            return (int) (costoTamano * 1.25);
        } else if (peso <= 100)
        {
            return (int) (costoTamano * 1.5);
        }
        else
        {
            throw new IllegalArgumentException("Peso no valido");
        }
    }

    public boolean enBodega() {
        return "Almacenado".equals(getEstado());
    }

    public void salida() {
        setEstado("En despacho");
        setFechaSalida(LocalDate.now());
    }

    public void reIngreso() {
        setEstado("Almacenado");
        setFechaReingreso(LocalDate.now());
    }

    public void entregado() {
        setEstado("Entregado");
    }

    public Paquete(String codigo, double peso, int cantElementos, String tamanoPaquete,
                   String tipoEmpaquetado, LocalDate fechaIngreso, LocalDate fechaSalida,
                   LocalDate fechaReingreso, int costoTotal, String estado,
                   String ubicacion, Destinatario destinatario) {
        this(codigo, peso, cantElementos, tamanoPaquete, tipoEmpaquetado,
                fechaIngreso, fechaSalida, fechaReingreso, ubicacion, destinatario);
        this.estado = estado;
    }
}

