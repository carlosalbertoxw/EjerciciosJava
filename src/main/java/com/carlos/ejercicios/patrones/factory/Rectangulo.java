package com.carlos.ejercicios.patrones.factory;

/**
 * Figura concreta (rectángulo) del patrón Factory; imprime su dibujo por consola.
 *
 * @author Carlos
 */
public class Rectangulo implements Figura {

    @Override
    public void dibujar() {
        System.out.println("Dibujando un rectángulo");
    }
}
