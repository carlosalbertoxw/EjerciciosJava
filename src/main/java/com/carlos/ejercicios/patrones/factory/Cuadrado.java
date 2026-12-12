package com.carlos.ejercicios.patrones.factory;

/**
 * Figura concreta (cuadrado) del patrón Factory; imprime su dibujo por consola.
 *
 * @author Carlos
 */
public class Cuadrado implements Figura {

    @Override
    public void dibujar() {
        System.out.println("Dibujando un cuadrado");
    }
}
