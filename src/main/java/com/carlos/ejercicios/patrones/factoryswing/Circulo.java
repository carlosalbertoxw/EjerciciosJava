package com.carlos.ejercicios.patrones.factoryswing;

import java.awt.Color;
import java.awt.Graphics;

/**
 * Figura concreta (círculo) que se dibuja con {@link java.awt.Graphics} (versión
 * gráfica del patrón Factory).
 *
 * @author Carlos
 */
public class Circulo implements Figura {

    @Override
    public void dibujar(Graphics g) {
        g.setColor(Color.GREEN);
        g.drawOval(140, 50, 200, 200);
    }
}
