package com.example.application.views.conversor;

public class ConversorTemperatura extends Conversor implements IConversor {

    private final double escala;
    private final double desplazamiento;

    public ConversorTemperatura(String nombre, String unidadOrigen, String unidadDestino, double escala, double desplazamiento) {
        super(nombre, "Temperatura", unidadOrigen, unidadDestino);
        if (!Double.isFinite(escala) || escala == 0.0) {
            throw new IllegalArgumentException("escala debe ser finita y distinta de cero");
        }
        if (!Double.isFinite(desplazamiento)) {
            throw new IllegalArgumentException("desplazamiento debe ser finito");
        }
        this.escala = escala;
        this.desplazamiento = desplazamiento;
    }

    public double escala() {
        return escala;
    }

    public double desplazamiento() {
        return desplazamiento;
    }

    @Override
    public double convertir(double valor) {
        return (valor * escala) + desplazamiento;
    }
}
