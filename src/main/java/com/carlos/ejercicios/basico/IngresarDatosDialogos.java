package com.carlos.ejercicios.basico;

import javax.swing.JOptionPane;

/**
 * Pedir y mostrar datos con las ventanas de {@link JOptionPane}. Requiere un entorno
 * con escritorio.
 *
 * @author Carlos
 */
public class IngresarDatosDialogos {

    public static void main(String[] args) {
        String nombre = JOptionPane.showInputDialog("Ingresa tu nombre");
        int edad = Integer.parseInt(JOptionPane.showInputDialog("Ingresa tu edad"));

        JOptionPane.showMessageDialog(null,
                "Hola. Tu nombre es: " + nombre + " y tienes " + edad + " años");
    }
}
