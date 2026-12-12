package com.carlos.ejercicios.patrones.factory;

/**
 * Fábrica que crea la {@link Figura} adecuada según el tipo solicitado. Es el
 * corazón del patrón Factory: centraliza la creación de los objetos.
 *
 * @author Carlos
 */
public class FabricaDeFiguras {

    /**
     * @throws IllegalArgumentException si el tipo de figura no existe
     */
    public Figura crearFigura(String tipo) {
        return switch (tipo.toUpperCase()) {
            case "CIRCULO" -> new Circulo();
            case "RECTANGULO" -> new Rectangulo();
            case "CUADRADO" -> new Cuadrado();
            default -> throw new IllegalArgumentException("Figura no disponible: " + tipo);
        };
    }
}
