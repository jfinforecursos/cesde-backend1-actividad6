package com.example.application.views.conversor;

public class ConversorMagnitud extends Conversor implements IConversor {

    private final double factor;

    public ConversorMagnitud(String nombre, String magnitud, String unidadOrigen, String unidadDestino, double factor) {
        super(nombre, magnitud, unidadOrigen, unidadDestino);
        if (!Double.isFinite(factor) || factor == 0.0) {
            throw new IllegalArgumentException("factor debe ser finito y distinto de cero");
        }
        this.factor = factor;
    }

    public double factor() {
        return factor;
    }

    @Override
    public double convertir(double valor) {
        return valor * factor;
    }
}
