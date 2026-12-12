package com.carlos.ejercicios.patrones.factoryswing;

import java.awt.Graphics;

/**
 * Producto del patrón Factory en su versión gráfica: cada figura se dibuja sobre
 * un contexto {@link java.awt.Graphics}.
 *
 * @author Carlos
 */
public interface Figura {
    void dibujar(Graphics g);
}
