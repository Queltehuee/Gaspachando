package com.example.gaspachando.model;

import java.time.LocalDate;

public class PaqueteEstandar extends Paquete{
    public PaqueteEstandar() {
    }

    public PaqueteEstandar(String codigo, double peso, int cantElementos, String tamanoPaquete, LocalDate fechaIngreso, LocalDate fechaSalida, LocalDate fechaReingreso, String ubicacion, Destinatario destinatario) {
        super(codigo, peso, cantElementos, tamanoPaquete, "Estandar", fechaIngreso, fechaSalida, fechaReingreso, ubicacion, destinatario);
    }

    @Override
    public int calcularCosto() {
        return calcularCostoPeso();
    }
}
