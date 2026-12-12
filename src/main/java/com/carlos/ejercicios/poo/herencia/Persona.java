package com.carlos.ejercicios.poo.herencia;

/**
 * Clase base del ejemplo de herencia. Sus atributos son privados y se accede a ellos
 * con métodos (encapsulamiento). Solo la edad tiene un set, que además la valida; lo
 * que no debe cambiar se declara {@code final}.
 *
 * @author Carlos
 */
public class Persona {

    private final String nombre;
    private final String apellido;
    private int edad;

    public Persona(String nombre, String apellido, int edad) {
        this.nombre = nombre;
        this.apellido = apellido;
        validarEdad(edad);
        this.edad = edad;
    }

    private static void validarEdad(int edad) {
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa");
        }
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        validarEdad(edad);
        this.edad = edad;
    }

    @Override
    public String toString() {
        return nombre + " " + apellido + ", " + edad + " años";
    }
}
