package com.carlos.ejercicios.basico;

import java.util.Scanner;

/**
 * Pedir datos con {@link Scanner}: la forma más cómoda de leer de la consola.
 *
 * @author Carlos
 */
public class IngresarDatosScanner {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Ingresa tu nombre");
            String nombre = scanner.nextLine();
            System.out.println("Ingresa tu edad");
            int edad = Integer.parseInt(scanner.nextLine());

            System.out.println("Hola. Tu nombre es: " + nombre + " y tienes " + edad + " años");
        }
    }
}
