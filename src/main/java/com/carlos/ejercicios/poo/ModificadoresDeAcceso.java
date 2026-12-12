package com.carlos.ejercicios.poo;

/**
 * Los cuatro niveles de acceso de Java, del más abierto al más cerrado. Se aplican
 * igual a atributos, métodos, constructores y clases internas.
 * <ul>
 * <li>{@code public}: desde cualquier clase.</li>
 * <li>{@code protected}: desde el mismo paquete y desde las subclases de otros.</li>
 * <li>sin modificador (default): solo desde el mismo paquete.</li>
 * <li>{@code private}: solo desde la propia clase.</li>
 * </ul>
 * Aquí, dentro de la propia clase, todo es accesible. La diferencia se ve desde fuera:
 * continúa en {@link com.carlos.ejercicios.poo.otropaquete.AccesoDesdeOtroPaquete}.
 *
 * @author Carlos
 */
public class ModificadoresDeAcceso {

    public String nombre = "Carlos";
    protected String usuario = "carlos99";
    String edad = "30";
    private String apellido = "Pérez";

    public static void main(String[] args) {
        ModificadoresDeAcceso obj = new ModificadoresDeAcceso();

        System.out.println("== Desde la propia clase se accede a todo ==");
        System.out.println("public    nombre   = " + obj.nombre);
        System.out.println("protected usuario  = " + obj.usuario);
        System.out.println("default   edad     = " + obj.edad);
        System.out.println("private   apellido = " + obj.apellido);
    }
}
