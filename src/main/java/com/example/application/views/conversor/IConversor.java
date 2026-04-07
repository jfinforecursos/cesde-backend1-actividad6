package com.example.application.views.conversor;

public interface IConversor {

    String nombre();

    String magnitud();

    String unidadOrigen();

    String unidadDestino();

    double convertir(double valor);

    default String etiqueta() {
        return nombre() + " (" + unidadOrigen() + " → " + unidadDestino() + ")";
    }
}
