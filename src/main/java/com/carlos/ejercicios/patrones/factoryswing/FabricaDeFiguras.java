package com.carlos.ejercicios.patrones.factoryswing;

/**
 * Fábrica que crea la {@link Figura} adecuada según el tipo solicitado (versión
 * gráfica del patrón Factory).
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
