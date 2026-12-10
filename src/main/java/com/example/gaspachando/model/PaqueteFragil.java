package com.example.gaspachando.model;

import java.time.LocalDate;

public class PaqueteFragil extends Paquete {

    public PaqueteFragil() {
    }

    public PaqueteFragil(String codigo, double peso, int cantElementos, String tamanoPaquete, LocalDate fechaIngreso, LocalDate fechaSalida, LocalDate fechaReingreso, String ubicacion, Destinatario destinatario) {
        super(codigo, peso, cantElementos, tamanoPaquete, "Fragil",fechaIngreso, fechaSalida, fechaReingreso, ubicacion, destinatario);
    }

    @Override
    public int calcularCosto() {
        return (int) (calcularCostoPeso() * 1.25);
    }

}
