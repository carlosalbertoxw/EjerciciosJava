package com.carlos.ejercicios.basico;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * Pedir datos con {@link BufferedReader}: lee línea por línea, es más rápido con
 * entradas grandes y obliga a manejar {@link IOException}.
 * <p>
 * No lo combines con un Scanner sobre {@code System.in}: cada uno lee por adelantado
 * y guarda texto en su propia memoria, así que uno se queda con datos del otro.
 *
 * @author Carlos
 */
public class IngresarDatosBufferedReader {

    public static void main(String[] args) throws IOException {
        try (BufferedReader lector = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.println("Ingresa tu nombre");
            String nombre = lector.readLine();
            System.out.println("Ingresa tu edad");
            int edad = Integer.parseInt(lector.readLine());

            System.out.println("Hola. Tu nombre es: " + nombre + " y tienes " + edad + " años");
        }
    }
}
