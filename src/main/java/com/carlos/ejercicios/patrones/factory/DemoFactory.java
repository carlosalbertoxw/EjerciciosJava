package com.carlos.ejercicios.patrones.factory;

import java.util.Scanner;

/**
 * Demuestra el patrón Factory por consola: pide al usuario el tipo de figura y
 * delega su creación en {@link FabricaDeFiguras}.
 *
 * @author Carlos
 */
public class DemoFactory {

    public static void main(String[] args) {
        FabricaDeFiguras fabrica = new FabricaDeFiguras();

        try (Scanner scanner = new Scanner(System.in)) {
            String respuesta;
            do {
                System.out.println("Teclea la figura solicitada (circulo, rectangulo, cuadrado):");
                try {
                    fabrica.crearFigura(scanner.next()).dibujar();
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
                System.out.println("¿Deseas continuar? s/n:");
                respuesta = scanner.next();
            } while (respuesta.equalsIgnoreCase("s"));
        }
        System.out.println("Programa terminado");
    }
}
