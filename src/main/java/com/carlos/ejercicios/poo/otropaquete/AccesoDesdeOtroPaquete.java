package com.carlos.ejercicios.poo.otropaquete;

import com.carlos.ejercicios.poo.ModificadoresDeAcceso;

/**
 * Subclase de {@link ModificadoresDeAcceso} en OTRO paquete: solo ve lo público y lo
 * protegido. Quita las barras de las líneas comentadas para ver el error del compilador.
 *
 * @author Carlos
 */
public class AccesoDesdeOtroPaquete extends ModificadoresDeAcceso {

    private void mostrar() {
        System.out.println("== Desde una subclase de otro paquete ==");
        System.out.println("public    nombre   = " + nombre);
        System.out.println("protected usuario  = " + usuario);
        // System.out.println(edad);     // no compila: solo es visible en su paquete
        // System.out.println(apellido); // no compila: es privado de la otra clase
        System.out.println("default y private: no son accesibles desde aquí");
    }

    public static void main(String[] args) {
        new AccesoDesdeOtroPaquete().mostrar();
    }
}
