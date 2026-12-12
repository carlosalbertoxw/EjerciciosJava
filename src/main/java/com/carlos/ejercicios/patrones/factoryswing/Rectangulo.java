package com.carlos.ejercicios.patrones.factoryswing;

import java.awt.Color;
import java.awt.Graphics;

/**
 * Figura concreta (rectángulo) que se dibuja con {@link java.awt.Graphics}
 * (versión gráfica del patrón Factory).
 *
 * @author Carlos
 */
public class Rectangulo implements Figura {

    @Override
    public void dibujar(Graphics g) {
        g.setColor(Color.GREEN);
        g.drawRect(40, 50, 400, 200);
    }
}
