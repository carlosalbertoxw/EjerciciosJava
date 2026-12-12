package com.carlos.ejercicios.patrones.singletonswing;

import java.awt.Color;

import javax.swing.JFrame;

/**
 * Ventana secundaria con instancia única (patrón Singleton): siempre se obtiene
 * la misma mediante {@link #getInstancia()}. Una clase que hereda de JFrame no puede
 * ser un enum; aquí la forma clásica es segura porque Swing solo la usa desde su
 * hilo de eventos.
 *
 * @author Carlos
 */
public class VentanaSecundaria extends JFrame {

    private static final long serialVersionUID = 1L;
    private static VentanaSecundaria instancia;

    private VentanaSecundaria() {
        setSize(200, 200);
        getContentPane().setBackground(Color.GREEN);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    public static VentanaSecundaria getInstancia() {
        if (instancia == null) {
            instancia = new VentanaSecundaria();
        }
        return instancia;
    }
}
