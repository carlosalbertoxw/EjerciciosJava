# EjerciciosJava

Colección de ejercicios de programación en Java, **clasificados por tema** y ordenados
**de lo más básico a lo más avanzado**. El proyecto usa **Maven** (Java 25) y se importa
directamente en Eclipse, IntelliJ o NetBeans.

## Estructura del proyecto

Layout estándar de Maven. Todo el código vive bajo el paquete raíz
`com.carlos.ejercicios`:

```
src/main/java/com/carlos/ejercicios/
├── basico/            (01) Fundamentos del lenguaje
├── poo/               (02) Programación orientada a objetos
├── estructurasdedatos/(03) Estructuras de datos y algoritmos
├── archivos/          (04) Lectura y escritura de archivos
├── patrones/          (05) Patrones de diseño
├── imagenes/          (06) Procesamiento de imágenes
└── moderno/           (07) Java moderno
src/test/java/...      Pruebas automatizadas con JUnit
```

Cada ejercicio tiene su propio método `main`, así que puede ejecutarse de forma
independiente. Cuando un ejercicio usa varias clases, abajo se indica cuál ejecutar.

## Ruta de aprendizaje

### 01 · `basico` — Fundamentos del lenguaje
Primer contacto con la sintaxis: entrada/salida, tipos, operadores y control de flujo.

| # | Clase | Tema |
|---|-------|------|
| 1 | `HolaMundo` | Imprimir por consola, con la sintaxis simplificada de Java 25 |
| 2 | `TiposDeDatos` | Tipos primitivos y sus rangos |
| 3 | `Operadores` | Operadores aritméticos, relacionales, lógicos, de asignación e incremento |
| 4 | `IngresarDatosScanner`, `IngresarDatosBufferedReader`, `IngresarDatosDialogos` | Tres formas de leer datos del usuario |
| 5 | `SentenciaIfElse` | Condicional `if / else` |
| 6 | `SentenciaSwitch` | Condicional `switch`, clásico y con flechas |
| 7 | `CicloWhile` | Bucle `while` |
| 8 | `CicloDoWhile` | Bucle `do-while` |
| 9 | `CicloFor` | Bucle `for` (tabla de multiplicar) |

> Los ejercicios 4–9 son interactivos: piden datos por consola. Solo
> `IngresarDatosDialogos` abre ventanas.

### 02 · `poo` — Programación orientada a objetos
Clases, encapsulamiento y los pilares de la POO.

- `Clase` — estructura de una clase.
- `ModificadoresDeAcceso`, `otropaquete/AccesoDesdeOtroPaquete` — visibilidad (`public/protected/default/private`) desde la propia clase y desde otro paquete.
- `herencia/` — `Persona`, `Alumno`: reutilización mediante herencia. Ejecuta `DemoHerencia`.
- `polimorfismo/` — `Animal`, `Perro`, `Vaca`: sobreescritura y polimorfismo. Ejecuta `DemoPolimorfismo`.

### 03 · `estructurasdedatos` — Estructuras de datos y algoritmos
Desde el uso de la API de Java hasta implementaciones propias.

- `ListasApiJava` — operaciones con `ArrayList`, `LinkedList` y `List.of`.
- `ComparativaListas` — mide `ArrayList` frente a `LinkedList`: por qué importa la estructura de datos.
- `PilaApiJava` — comportamiento LIFO con `ArrayDeque`.
- `MetodosDeBusqueda` — búsqueda lineal y binaria (arreglo y matriz).
- `ArbolBinarioOrdenado` — árbol binario de búsqueda con recorridos y altura.
- `listas/` — `Lista<T>`, `ListaBase`, `ListaEnlazadaSimple`, `ListaCircular`, `ListaDoblementeEnlazada`.
- `ordenamiento/` — `BubbleSort`, `InsertionSort`, `SelectionSort`, `QuickSort`.

### 04 · `archivos` — Entrada/salida en archivos
- `EscribirEnArchivoDeTexto`, `LeerArchivoDeTexto` — `Files`, `Path` y try-with-resources. Ejecuta
  primero el de escribir: crea `Texto.txt` (no versionado), que lee el otro.

### 05 · `patrones` — Patrones de diseño
| Paquete | Patrón | Clase que se ejecuta |
|---------|--------|----------------------|
| `factory/` | **Factory** por consola | `DemoFactory` |
| `factoryswing/` | **Factory** con una ventana Swing | `VentanaFiguras` |
| `singleton/` | **Singleton** con `enum`, por consola | `DemoSingleton` |
| `singletonswing/` | **Singleton** aplicado a una ventana Swing | `VentanaPrincipal` |

### 06 · `imagenes` — Procesamiento de imágenes
- `RedimensionarImagen` — genera una miniatura conservando la proporción. Su `main` crea una
  imagen de ejemplo y la miniatura en la carpeta `salida/` del proyecto (no versionada).

### 07 · `moderno` — Java moderno
| Clase | Tema |
|-------|------|
| `Records` | Clases de datos inmutables y `var` |
| `SealedYPatrones` | Tipos sellados y `switch` por patrones |
| `Streams` | Lambdas y procesamiento de colecciones |
| `OptionalEjemplo` | Representar un valor que puede faltar |
| `BloquesDeTexto` | Cadenas de varias líneas |
| `HilosVirtuales` | Concurrencia con hilos virtuales |

## Requisitos

- **JDK 25** o superior.
- No hace falta instalar Maven: el proyecto incluye Maven Wrapper (`mvnw`), que descarga
  la versión correcta la primera vez.

## Compilar y ejecutar

En Windows usa `mvnw.cmd` en lugar de `./mvnw`.

Compilar todo el proyecto y correr las pruebas, que también ejecutan todos los ejercicios
de consola:

```bash
./mvnw clean verify
```

Cada ejercicio tiene su propio método `main`. Para ejecutar uno cualquiera:

```bash
./mvnw exec:java -Dexec.mainClass=com.carlos.ejercicios.basico.HolaMundo
```

O, sin Maven, tras compilar:

```bash
java -cp target/classes com.carlos.ejercicios.estructurasdedatos.ordenamiento.QuickSort
```

## Importar en Eclipse

1. `File > Import... > Maven > Existing Maven Projects`.
2. Selecciona la carpeta del proyecto (la que contiene `pom.xml`).
3. Finaliza. Eclipse resuelve el `pom.xml` y configura el classpath automáticamente.
4. Ejecuta cualquier ejercicio con clic derecho sobre la clase → `Run As > Java Application`.

## Licencia

[MIT](LICENSE)
