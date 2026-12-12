package com.carlos.ejercicios;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.awt.Window;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import com.carlos.ejercicios.basico.HolaMundo;
import com.carlos.ejercicios.basico.IngresarDatosBufferedReader;
import com.carlos.ejercicios.basico.IngresarDatosDialogos;
import com.carlos.ejercicios.basico.IngresarDatosScanner;

/**
 * Prueba de humo: ejecuta el {@code main} de cada ejercicio de consola y comprueba que
 * termina sin excepciones. Un ejercicio nuevo queda cubierto sin registrarlo.
 */
class TodosLosEjerciciosTest {

    /** Respuesta válida para todos los ejercicios que piden datos por consola. */
    private static final String ENTRADA = "7\n7\n";

    static List<Class<?>> ejercicios() throws IOException, URISyntaxException {
        Path raiz = Path.of(HolaMundo.class.getProtectionDomain().getCodeSource().getLocation().toURI());
        try (Stream<Path> archivos = Files.walk(raiz)) {
            return archivos
                    .map(archivo -> raiz.relativize(archivo).toString())
                    .filter(nombre -> nombre.endsWith(".class"))
                    .map(nombre -> nombre.replace(".class", "").replace('/', '.').replace('\\', '.'))
                    .sorted()
                    .<Class<?>>map(TodosLosEjerciciosTest::cargar)
                    .filter(clase -> buscarMain(clase) != null)
                    // Los que abren ventanas necesitan un escritorio y a una persona.
                    .filter(clase -> !Window.class.isAssignableFrom(clase) && clase != IngresarDatosDialogos.class)
                    .toList();
        }
    }

    private static Class<?> cargar(String nombre) {
        try {
            return Class.forName(nombre, false, TodosLosEjerciciosTest.class.getClassLoader());
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }

    private static Method buscarMain(Class<?> clase) {
        return Arrays.stream(clase.getDeclaredMethods())
                .filter(metodo -> metodo.getName().equals("main"))
                .findFirst()
                .orElse(null);
    }

    private static String ejecutar(Class<?> clase, String entrada) throws Exception {
        Method main = buscarMain(clase);
        main.setAccessible(true);
        Object objeto = null;
        if (!Modifier.isStatic(main.getModifiers())) { // main simplificado de Java 25
            var constructor = clase.getDeclaredConstructor();
            constructor.setAccessible(true);
            objeto = constructor.newInstance();
        }
        Object[] argumentos = main.getParameterCount() == 0 ? new Object[0] : new Object[] {new String[0]};

        InputStream entradaOriginal = System.in;
        PrintStream salidaOriginal = System.out;
        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(entrada.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(salida, true, StandardCharsets.UTF_8));
            main.invoke(objeto, argumentos);
        } finally {
            System.setIn(entradaOriginal);
            System.setOut(salidaOriginal);
        }
        return salida.toString(StandardCharsets.UTF_8);
    }

    @ParameterizedTest
    @MethodSource("ejercicios")
    void seEjecutaSinErrores(Class<?> clase) throws Exception {
        assertFalse(ejecutar(clase, ENTRADA).isBlank(), "No imprimió nada");
    }

    @Test
    void leenLosDatosIngresados() throws Exception {
        for (Class<?> clase : List.of(IngresarDatosScanner.class, IngresarDatosBufferedReader.class)) {
            assertTrue(ejecutar(clase, "Ana\n30\n").contains("Tu nombre es: Ana y tienes 30 años"), clase.getName());
        }
    }
}
