package com.carlos.ejercicios.patrones.factory;

/**
 * Figura concreta (círculo) del patrón Factory; imprime su dibujo por consola.
 *
 * @author Carlos
 */
public class Circulo implements Figura {

    @Override
    public void dibujar() {
        System.out.println("Dibujando un círculo");
    }
}
