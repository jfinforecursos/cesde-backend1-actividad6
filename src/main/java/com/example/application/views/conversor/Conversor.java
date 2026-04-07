package com.example.application.views.conversor;

import java.util.Objects;

public abstract class Conversor {

    private String nombre;
    private String magnitud;
    private String unidadOrigen;
    private String unidadDestino;

    protected Conversor(String nombre, String magnitud, String unidadOrigen, String unidadDestino) {
        setNombre(nombre);
        setMagnitud(magnitud);
        setUnidadOrigen(unidadOrigen);
        setUnidadDestino(unidadDestino);
    }

    public String nombre() {
        return getNombre();
    }

    public String magnitud() {
        return getMagnitud();
    }

    public String unidadOrigen() {
        return getUnidadOrigen();
    }

    public String unidadDestino() {
        return getUnidadDestino();
    }

    public String etiqueta() {
        return nombre() + " (" + unidadOrigen() + " → " + unidadDestino() + ")";
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = validarTexto(nombre, "nombre");
    }

    public String getMagnitud() {
        return magnitud;
    }

    public void setMagnitud(String magnitud) {
        this.magnitud = validarTexto(magnitud, "magnitud");
    }

    public String getUnidadOrigen() {
        return unidadOrigen;
    }

    public void setUnidadOrigen(String unidadOrigen) {
        this.unidadOrigen = validarTexto(unidadOrigen, "unidadOrigen");
    }

    public String getUnidadDestino() {
        return unidadDestino;
    }

    public void setUnidadDestino(String unidadDestino) {
        this.unidadDestino = validarTexto(unidadDestino, "unidadDestino");
    }

    @Override
    public String toString() {
        return etiqueta();
    }

    private static String validarTexto(String valor, String campo) {
        String v = Objects.requireNonNull(valor, campo).trim();
        if (v.isEmpty()) {
            throw new IllegalArgumentException(campo + " no puede estar vacío");
        }
        return v;
    }
}
