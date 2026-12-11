package com.example.gaspachando.model;

public class ControlDeEstado {

    public static final String ALMACENADO = "Almacenado";
    public static final String EN_DESPACHO = "En despacho";
    public static final String ENTREGADO = "Entregado";

    private ControlDeEstado() {
    }

    public static boolean puedeDespachar(String estadoActual) {
        return ALMACENADO.equalsIgnoreCase(estadoActual);
    }

    public static boolean puedeEntregar(String estadoActual) {
        return EN_DESPACHO.equalsIgnoreCase(estadoActual);
    }

    public static boolean puedeReingresar(String estadoActual) {
        return EN_DESPACHO.equalsIgnoreCase(estadoActual);
    }
}