package com.carlos.ejercicios.patrones.factory;

/**
 * Producto del patrón Factory: define la operación común ({@link #dibujar()}) que
 * implementarán todas las figuras concretas.
 *
 * @author Carlos
 */
public interface Figura {
    void dibujar();
}
