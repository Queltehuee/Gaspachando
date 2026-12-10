package com.example.gaspachando.model;

import java.time.LocalDate;

public class PaqueteFragil extends Paquete {

    public PaqueteFragil(String codigo, double peso, int cantElementos, String tamanoPaquete,
                         LocalDate fechaIngreso, LocalDate fechaSalida, LocalDate fechaReingreso,
                         String ubicacion, Destinatario destinatario) {
        super(codigo, peso, cantElementos, tamanoPaquete, "Fragil",
                fechaIngreso, fechaSalida, fechaReingreso, ubicacion, destinatario);
    }

    public PaqueteFragil(String codigo, double peso, int cantElementos, String tamanoPaquete,
                         LocalDate fechaIngreso, LocalDate fechaSalida, LocalDate fechaReingreso,
                         int costoTotal, String estado, String ubicacion, Destinatario destinatario) {
        super(codigo, peso, cantElementos, tamanoPaquete, "Fragil",
                fechaIngreso, fechaSalida, fechaReingreso, costoTotal, estado, ubicacion, destinatario);
    }

    @Override
    public int calcularCosto() {
        return calcularCostoPeso() + 3000;
    }
}