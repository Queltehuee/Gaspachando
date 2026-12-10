package com.example.gaspachando.model;

public enum ControlDeEstado {
    EN_BODEGA("En Bodega"),
    DESPACHADO("Despachado"),
    REINGRESADO("Reingresado"),
    ENTREGADO("Entregado");

    private final String valor;

    ControlDeEstado(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }

    public static boolean puedeTransicionar(String estadoActual, ControlDeEstado destino) {
        if (estadoActual == null || destino == null) {
            return false;
        }
        return switch (destino) {
            case DESPACHADO -> estadoActual.equals(EN_BODEGA.valor) || estadoActual.equals(REINGRESADO.valor);
            case REINGRESADO, ENTREGADO -> estadoActual.equals(DESPACHADO.valor);
            case EN_BODEGA -> false;
        };
    }
}