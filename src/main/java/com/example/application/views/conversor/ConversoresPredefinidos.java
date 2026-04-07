package com.example.application.views.conversor;

import java.util.List;

public final class ConversoresPredefinidos {

    private ConversoresPredefinidos() {
    }

    public static List<IConversor> todos() {
        return List.of(
                new ConversorMagnitud("Kilómetros a Millas", "Longitud", "km", "mi", 0.621371),
                new ConversorMagnitud("Metros a Pies", "Longitud", "m", "ft", 3.28084),
                new ConversorMagnitud("Kilogramos a Libras", "Masa", "kg", "lb", 2.2046226218),
                new ConversorMagnitud("Litros a Galones (US)", "Volumen", "L", "gal", 0.2641720524),
                new ConversorMagnitud("Horas a Minutos", "Tiempo", "h", "min", 60.0),
                new ConversorMagnitud("Megabytes a Gigabytes", "Datos", "MB", "GB", 1.0 / 1024.0),
                new ConversorTemperatura("Celsius a Fahrenheit", "°C", "°F", 9.0 / 5.0, 32.0),
                new ConversorMoneda("USD a EUR (tasa fija)", "USD", "EUR", 0.92));
    }
}
