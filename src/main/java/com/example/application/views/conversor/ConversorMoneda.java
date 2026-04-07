package com.example.application.views.conversor;

public class ConversorMoneda extends Conversor implements IConversor {

    private final double tasa;

    public ConversorMoneda(String nombre, String unidadOrigen, String unidadDestino, double tasa) {
        super(nombre, "Moneda", unidadOrigen, unidadDestino);
        if (!Double.isFinite(tasa) || tasa <= 0.0) {
            throw new IllegalArgumentException("tasa debe ser finita y mayor que cero");
        }
        this.tasa = tasa;
    }

    public double tasa() {
        return tasa;
    }

    @Override
    public double convertir(double valor) {
        return valor * tasa;
    }
}
