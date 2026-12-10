package com.example.gaspachando.model;

import java.time.LocalDate;

public class PaqueteQuimico extends Paquete {

    public PaqueteQuimico(String codigo, double peso, int cantElementos, String tamanoPaquete,
                          LocalDate fechaIngreso, LocalDate fechaSalida, LocalDate fechaReingreso,
                          String ubicacion, Destinatario destinatario) {
        super(codigo, peso, cantElementos, tamanoPaquete, "Quimico",
                fechaIngreso, fechaSalida, fechaReingreso, ubicacion, destinatario);
    }

    public PaqueteQuimico(String codigo, double peso, int cantElementos, String tamanoPaquete,
                          LocalDate fechaIngreso, LocalDate fechaSalida, LocalDate fechaReingreso,
                          int costoTotal, String estado, String ubicacion, Destinatario destinatario) {
        super(codigo, peso, cantElementos, tamanoPaquete, "Quimico",
                fechaIngreso, fechaSalida, fechaReingreso, costoTotal, estado, ubicacion, destinatario);
    }

    @Override
    public int calcularCosto() {
        return calcularCostoPeso() + 5000;
    }
}