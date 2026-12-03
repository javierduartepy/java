# Curso de Java desde cero: resumen completo, explicado paso a paso

> **Para quién es esto:** para alguien que arranca de cero. Cada tema se explica despacio, con analogías, ejemplos que podés copiar y ejecutar, y al final de cada lección hay **preguntas escondidas** para que te autoevalúes.
>
> **Cómo usar las preguntas escondidas:** leé la pregunta, respondé vos primero (en voz alta o en papel) y recién después tocá **"Ver respuesta"**. Si te equivocaste, volvé a leer esa sección. Equivocarse acá es gratis; en el examen, no.
>
> **Documento complementario:** el tema POO y Herencia está desarrollado con todavía más detalle (y con 3 ejercicios) en `01-POO-y-herencia.md`. Este documento cubre **las 12 lecciones** en el orden en que las tenés que estudiar.

---

## Índice

| # | Lección | Link original |
|---|---|---|
| 1 | [Conceptos básicos y tu primer programa](#lección-1--conceptos-básicos-y-tu-primer-programa) | [01-conceptos-basicos](https://facundouferer.ar/cursos/java/01-conceptos-basicos/) |
| 2 | [Variables, tipos de datos y operadores](#lección-2--variables-tipos-de-datos-y-operadores) | [02-variables-tipos-datos-y-operadores](https://facundouferer.ar/cursos/java/02-variables-tipos-datos-y-operadores/) |
| 3 | [Control de flujo y bucles](#lección-3--control-de-flujo-y-bucles) | [03-control-de-flujo-y-bucles](https://facundouferer.ar/cursos/java/03-control-de-flujo-y-bucles/) |
| 4 | [Arrays y Strings](#lección-4--arrays-y-strings) | [04-arrays-y-strings](https://facundouferer.ar/cursos/java/04-arrays-y-strings/) |
| 5 | [Métodos y funciones](#lección-5--métodos-y-funciones) | [05-metodos-y-funciones](https://facundouferer.ar/cursos/java/05-metodos-y-funciones/) |
| 6 | [Algoritmia: especificación, verificación y complejidad](#lección-6--algoritmia-especificación-verificación-y-complejidad) | [23-algoritmia-verificacion-y-complejidad](https://facundouferer.ar/cursos/java/23-algoritmia-verificacion-y-complejidad/) |
| 7 | [Introducción y pilares de la POO](#lección-7--introducción-y-pilares-de-la-poo) | [06-introduccion-y-pilares-poo](https://facundouferer.ar/cursos/java/06-introduccion-y-pilares-poo/) |
| 8 | [Clases, objetos y atributos](#lección-8--clases-objetos-y-atributos) | [07-fundamentos-poo-clases-y-objetos](https://facundouferer.ar/cursos/java/07-fundamentos-poo-clases-y-objetos/) |
| 9 | [Constructores y encapsulamiento](#lección-9--constructores-modificadores-de-acceso-y-gettersetters) | [07-constructores-y-encapsulamiento](https://facundouferer.ar/cursos/java/07-constructores-y-encapsulamiento/) |
| 10 | [Arrays de objetos](#lección-10--arrays-de-objetos) | [09-arrays-de-objetos](https://facundouferer.ar/cursos/java/09-arrays-de-objetos/) |
| 11 | [Herencia, polimorfismo y sobrecarga](#lección-11--herencia-polimorfismo-y-sobrecarga) | [08-herencia-polimorfismo-y-sobrecarga](https://facundouferer.ar/cursos/java/08-herencia-polimorfismo-y-sobrecarga/) |
| 12 | [Clases abstractas, interfaces y organización del código](#lección-12--clases-abstractas-interfaces-y-organización-del-código) | [09-clases-abstractas-interfaces-y-modelado](https://facundouferer.ar/cursos/java/09-clases-abstractas-interfaces-y-modelado/) |

---
---

# Lección 1 — Conceptos básicos y tu primer programa

📎 Original: https://facundouferer.ar/cursos/java/01-conceptos-basicos/

## 1.1 ¿Qué es Java y por qué se usa tanto?

Java es un **lenguaje de programación**: una forma de escribirle instrucciones a la computadora que un humano puede leer. Se usa en bancos, sistemas de empresas, apps de Android y servidores. Es popular porque es **robusto** (te frena muchos errores antes de ejecutar) y porque **corre en cualquier sistema operativo**.

## 1.2 La idea WORA: "escribilo una vez, ejecutalo en cualquier lado"

### El problema histórico

En lenguajes como C o C++, el programa se traduce directamente al "idioma" del procesador y del sistema operativo. Un programa compilado para Windows **no corre** en Mac ni en Linux: hay que compilarlo de nuevo para cada uno.

### La solución de Java

Java agrega un **intermediario**. Pensalo así:

> Escribís una carta en **español** (tu código). Un traductor la pasa a un **idioma universal** (el *bytecode*). En cada país (Windows, Mac, Linux) hay un **intérprete local** (la *JVM*) que entiende ese idioma universal y lo lee en voz alta en el idioma del lugar.

Así, el mismo archivo traducido funciona en cualquier sistema que tenga su JVM instalada.

## 1.3 JDK, JRE y JVM: las tres "cajas"

Son tres cosas que vienen **una adentro de otra**, como mamushkas:

```
┌─────────────────────────────── JDK ───────────────────────────────┐
│  Herramientas para PROGRAMAR: javac (compilador), jar, javadoc,   │
│  jdb (depurador)...                                               │
│  ┌──────────────────────────── JRE ────────────────────────────┐  │
│  │  Librerías estándar (java.lang, java.util, java.io, ...)     │  │
│  │  ┌──────────────────────── JVM ──────────────────────────┐   │  │
│  │  │  Class Loader · Bytecode Verifier · JIT · Garbage C.   │   │  │
│  │  └────────────────────────────────────────────────────────┘   │  │
│  └──────────────────────────────────────────────────────────────┘  │
└────────────────────────────────────────────────────────────────────┘
```

| Sigla | Nombre | Para quién | Qué trae |
|---|---|---|---|
| **JDK** | Java Development Kit | **Programadores** (vos) | Todo lo del JRE + el compilador `javac` y herramientas |
| **JRE** | Java Runtime Environment | Quien solo quiere **ejecutar** programas | La JVM + las librerías estándar |
| **JVM** | Java Virtual Machine | La que **ejecuta** el bytecode | Un "procesador simulado por software" |

### Las partes de la JVM (para que te suenen)

- **Class Loader (cargador de clases):** carga los archivos `.class` en memoria.
- **Bytecode Verifier (verificador):** revisa que el código sea seguro antes de ejecutarlo.
- **Compilador JIT (Just-In-Time):** las partes del código que se ejecutan muchas veces las traduce a código nativo del procesador para que vayan más rápido.
- **Garbage Collector (recolector de basura):** libera automáticamente la memoria de los objetos que ya nadie usa. En Java **no tenés que liberar memoria a mano**.

## 1.4 El flujo: de tu texto a un programa que corre

Java usa **compilación en dos fases**:

```
 HolaMundo.java  ──javac──▶  HolaMundo.class  ──java (JVM)──▶  programa corriendo
 (código fuente,             (bytecode,                       (en Windows, Mac
  lo escribís vos)            idioma universal)                 o Linux)
```

1. **Código fuente (`.java`)**: el texto que escribís vos.
2. **`javac`**: el compilador. Revisa que esté bien escrito y lo traduce.
3. **Bytecode (`.class`)**: el resultado, independiente del sistema.
4. **JVM**: lo ejecuta en la máquina real.

## 1.5 Anatomía del primer programa

En Java **todo el código vive dentro de una clase**. No hay código "suelto".

```java
public class HolaMundo {
    public static void main(String[] args) {
        System.out.println("¡Hola, Mundo desde Java!");
    }
}
```

Palabra por palabra:

| Pieza | Qué significa |
|---|---|
| `public` | "Público": accesible desde cualquier parte del proyecto |
| `class` | "Acá defino una clase" (el bloque base de Java) |
| `HolaMundo` | El nombre de la clase. **Regla de oro:** el archivo se tiene que llamar **exactamente** `HolaMundo.java` (mayúsculas incluidas) |
| `static` | El método pertenece a la clase, no a un objeto. La JVM lo puede llamar sin crear nada antes |
| `void` | "Vacío": el método hace algo pero **no devuelve** ningún valor |
| `main` | El **punto de entrada**. La JVM busca un método llamado exactamente `main` para empezar |
| `String[] args` | Una lista de textos que llegan desde la consola (los "argumentos") |
| `System.out.println(...)` | Imprime en la consola y agrega un salto de línea |

> 💡 Las llaves `{ }` marcan dónde empieza y termina cada bloque. La de afuera es la clase; la de adentro, el método `main`.

## 1.6 Compilar y ejecutar desde la consola

1. Guardá el código en `HolaMundo.java`.
2. Compilá:
   ```
   javac HolaMundo.java
   ```
   Si no hay errores, aparece el archivo `HolaMundo.class`.

   > 💡 En Windows, si tu código tiene acentos o ñ (por ejemplo `"¡Hola!"`), compilá con `javac -encoding UTF-8 HolaMundo.java` para evitar errores de caracteres. Si la consola muestra `�` en lugar de `é`, ejecutá `chcp 65001` antes de `java`.
3. Ejecutá (¡**sin** `.class`!):
   ```
   java HolaMundo
   ```
   Salida:
   ```
   ¡Hola, Mundo desde Java!
   ```

## 1.7 Recibir argumentos por consola

`args` es un array (una lista) de textos. `args[0]` es el primero, `args[1]` el segundo, etc. `args.length` dice cuántos llegaron.

```java
public class SaludoPersonalizado {
    public static void main(String[] args) {
        if (args.length > 0) {   // ¿me pasaron al menos un argumento?
            System.out.println("¡Hola, " + args[0] + "! Bienvenido a Java.");
        } else {
            System.out.println("¡Hola, Desarrollador Anónimo! Pasá tu nombre como argumento.");
        }
    }
}
```

```
javac SaludoPersonalizado.java
java SaludoPersonalizado            → ¡Hola, Desarrollador Anónimo! ...
java SaludoPersonalizado Facundo    → ¡Hola, Facundo! Bienvenido a Java.
```

> ⚠️ Si usás `args[0]` sin chequear `args.length > 0` y no pasaste argumentos → `ArrayIndexOutOfBoundsException` (pediste una posición que no existe).

## 1.8 Convenciones de estilo (cómo se escribe "prolijo")

| Qué | Estilo | Ejemplos |
|---|---|---|
| Clases e interfaces | `PascalCase` (cada palabra con mayúscula) | `HolaMundo`, `CuentaBancaria` |
| Métodos y variables | `camelCase` (primera minúscula) | `calcularTotal()`, `nombreUsuario` |
| Constantes | `UPPER_SNAKE_CASE` | `MAX_INTENTOS`, `PI` |

- Cada instrucción termina con **`;`**.
- Comentarios (el compilador los ignora, son notas para humanos):

```java
// Comentario de una línea

/*
   Comentario de
   varias líneas
*/

/**
 * Comentario Javadoc: sirve para generar documentación.
 */
```

## 1.9 Elegir dónde programar

| Entorno | Ventajas | Desventajas | Cuándo |
|---|---|---|---|
| **IDE local** (IntelliJ IDEA, Eclipse, VS Code) | Sin internet, depurador, proyectos grandes | Hay que instalar y configurar | Curso completo y proyectos reales |
| **IDE online** | Arranca rápido, nada que instalar | Necesita internet, límites, tu código queda en un tercero | Pruebas cortas, nunca como única copia |
| **Terminal** (`javac` + `java`) | Ves el proceso real | Sin autocompletado | Aprender fundamentos y diagnosticar |

**Checklist antes de empezar:**
1. Ejecutá `java --version` y `javac --version`: ambos tienen que existir.
2. Configurá el proyecto con esa versión del JDK.
3. Compilá y ejecutá una vez desde la terminal (así distinguís si un error es del código o del IDE).
4. Guardá el proyecto localmente y con control de versiones (git).
5. No pegues contraseñas ni datos personales en servicios online.

> Si aparece `UnsupportedClassVersionError`: el programa se compiló con un Java **más nuevo** que el que lo ejecuta. No cambies código al azar: alineá las versiones.

## 1.10 Leer la documentación oficial (Javadoc)

La **API de Java** es el "manual de instrucciones" de todas las clases que trae Java. **Javadoc** es el formato en que se presenta. Pasos para leerla:

1. Abrí la documentación de **tu misma versión** de Java.
2. Buscá la clase (ej. `String`, que está en el paquete `java.lang`).
3. Leé el resumen de la clase.
4. Buscá la **firma exacta** del método (ojo: puede haber varios con el mismo nombre).
5. Leé qué significa **cada parámetro**. Ej.: en `substring(int beginIndex, int endIndex)`, el inicio **se incluye** y el fin **no**.
6. Leé qué **devuelve** (`substring` devuelve un `String` nuevo; no cambia el original).
7. Leé **Throws**: qué errores puede lanzar (ej. `IndexOutOfBoundsException` si los índices están fuera de rango).
8. Fijate si dice **Deprecated** (obsoleto, hay alternativa) o **Since** (desde qué versión existe).

Ejemplo aplicando el contrato de `substring` sin romperlo:

```java
public class VistaPrevia {
    public static void main(String[] args) {
        if (args.length == 0 || args[0].isBlank()) {
            System.err.println("Uso: java VistaPrevia <texto-no-vacio>");
            return;
        }
        String texto = args[0];
        int finExclusivo = Math.min(10, texto.length());   // nunca más allá del largo real
        System.out.println(texto.substring(0, finExclusivo));
    }
}
```

`Math.min(10, texto.length())` garantiza que nunca pidamos más caracteres de los que hay.

## 1.11 Errores comunes de principiante

| Mensaje | Causa |
|---|---|
| `class HolaMundo is public, should be declared in a file named HolaMundo.java` | El archivo no se llama igual que la clase pública |
| `Could not find or load main class HolaMundo` | Ejecutaste `java HolaMundo.class` (sobra el `.class`) o estás en otra carpeta |
| `ArrayIndexOutOfBoundsException` | Usaste `args[0]` sin verificar que llegaron argumentos |

## 1.12 Ejercicio de la lección

Escribí `PerfilDesarrollador.java` que reciba 2 argumentos (nombre y lenguaje favorito) y los muestre; si no llegan, que muestre cómo usarlo.

<details>
<summary>✅ Ver solución</summary>

```java
public class PerfilDesarrollador {
    public static void main(String[] args) {
        if (args.length >= 2) {
            System.out.println("==========================================");
            System.out.println(" Desarrollador: " + args[0]);
            System.out.println(" Especialidad:  " + args[1]);
            System.out.println("==========================================");
        } else {
            System.out.println("Uso: java PerfilDesarrollador <TuNombre> <TuLenguaje>");
        }
    }
}
```
</details>

## 🧠 Preguntas escondidas — Lección 1

<details>
<summary>1. ¿Qué significa WORA y qué pieza de Java lo hace posible?</summary>

"Write Once, Run Anywhere" (escribí una vez, ejecutá en cualquier lado). Lo hace posible la **JVM**, que ejecuta el mismo bytecode en cualquier sistema operativo.
</details>

<details>
<summary>2. Si solo querés EJECUTAR un programa Java (no programar), ¿qué necesitás como mínimo: JDK, JRE o JVM?</summary>

El **JRE** (que incluye la JVM y las librerías). El JDK es para programar.
</details>

<details>
<summary>3. ¿Qué genera <code>javac</code> y qué extensión tiene?</summary>

Genera **bytecode**, en archivos `.class`.
</details>

<details>
<summary>4. ¿Por qué falla <code>java HolaMundo.class</code>?</summary>

Porque al comando `java` se le pasa el **nombre de la clase**, sin la extensión `.class`.
</details>

<details>
<summary>5. ¿Qué significa <code>void</code> en <code>public static void main</code>?</summary>

Que el método no devuelve ningún valor.
</details>

<details>
<summary>6. Tu clase pública se llama <code>Calculadora</code>. ¿Cómo se tiene que llamar el archivo?</summary>

`Calculadora.java`, exactamente igual (con C mayúscula).
</details>

<details>
<summary>7. ¿Qué hace el Garbage Collector?</summary>

Libera automáticamente la memoria de los objetos que ya no se usan.
</details>

<details>
<summary>8. ¿Cómo se escribe una constante según la convención? ¿Y un método?</summary>

Constante: `UPPER_SNAKE_CASE` (ej. `MAX_INTENTOS`). Método: `camelCase` (ej. `calcularTotal()`).
</details>

<details>
<summary>9. En <code>"Programacion".substring(0, 4)</code>, ¿qué devuelve y por qué?</summary>

`"Prog"`: el índice 0 se incluye y el 4 **no** (fin exclusivo). Toma las posiciones 0, 1, 2 y 3.
</details>

---
---

# Lección 2 — Variables, tipos de datos y operadores

📎 Original: https://facundouferer.ar/cursos/java/02-variables-tipos-datos-y-operadores/

## 2.1 ¿Qué es una variable?

Una **variable** es una **caja con nombre** donde guardás un dato. La caja tiene una **etiqueta de tipo** que dice qué cosas pueden entrar.

```java
int edad = 25;
//↑   ↑     ↑
//tipo nombre valor
```

Java es **estáticamente tipado**: **el tipo se declara y no cambia nunca**. Si la caja es de `int` (enteros), no podés meter un texto.

```java
int edad = 25;
edad = 30;          // ✅ cambia el valor, sigue siendo int
// edad = "treinta"; // ❌ error de compilación: un texto no entra en una caja de int
```

### Constantes

Si un valor **no tiene que cambiar nunca**, se marca con `final`:

```java
final double PI = 3.14159;
// PI = 3; // ❌ error: es final
```

## 2.2 Ámbito (scope): dónde "vive" una variable

El **ámbito** es la zona del código donde una variable existe y se puede usar. La regla básica: **una variable existe desde que se declara hasta que se cierra la llave `}` del bloque donde nació**.

```java
if (edad >= 18) {
    String mensaje = "Acceso permitido";   // nace acá
    System.out.println(mensaje);           // ✅
}                                          // muere acá
// System.out.println(mensaje);            // ❌ ya no existe
```

En Java **no existen variables globales sueltas**: todo lo que está fuera de un método pertenece a una clase.

| Tipo de variable | Dónde se declara | Hasta cuándo vive | ¿Valor automático? |
|---|---|---|---|
| **Local** | Dentro de un método | Hasta el final de su bloque | ❌ **No**: tenés que asignarle algo antes de leerla |
| **De bloque** | Dentro de un `if`, `for`, `while` | Hasta cerrar ese bloque | ❌ No |
| **Parámetro** | En la firma del método | Mientras dura la llamada | Recibe el valor que le pasan |
| **Campo de instancia** | En la clase, sin `static` | Mientras el objeto exista | ✅ Sí (`0`, `false`, `null`) |
| **Campo de clase** | En la clase, con `static` | Desde que se carga la clase | ✅ Sí |

### Asignación definida

```java
int resultado;
// System.out.println(resultado);  // ❌ no compila: puede no tener valor
```

El compilador **exige** que una variable local tenga valor antes de leerla. No le pongas un valor cualquiera "para que compile": poné un valor que tenga sentido.

### Sombreado (shadowing)

Si un parámetro se llama igual que un campo, el parámetro **tapa** al campo. Para hablar del campo se usa `this.`:

```java
public class Cuenta {
    private int saldo;                 // campo

    public Cuenta(int saldo) {         // parámetro con el mismo nombre
        this.saldo = saldo;            // this.saldo = campo; saldo = parámetro
    }
}
```

## 2.3 Tipos primitivos vs. tipos por referencia

### Primitivos: guardan el valor directamente

| Tipo | Tamaño | Para qué | Ejemplo |
|---|---|---|---|
| `byte` | 8 bits | Enteros muy chicos (-128 a 127) | `byte b = 100;` |
| `short` | 16 bits | Enteros chicos (-32.768 a 32.767) | `short s = 2000;` |
| `int` | 32 bits | **Enteros comunes** (±2.147 millones) | `int edad = 30;` |
| `long` | 64 bits | Enteros enormes (lleva `L`) | `long poblacion = 8000000000L;` |
| `float` | 32 bits | Decimales de poca precisión (lleva `f`) | `float f = 3.14f;` |
| `double` | 64 bits | **Decimales comunes** | `double precio = 99.99;` |
| `boolean` | — | Verdadero/falso | `boolean activo = true;` |
| `char` | 16 bits | **Un solo** carácter, entre comillas simples | `char letra = 'A';` |

> 💡 Para empezar, con `int`, `double`, `boolean`, `char` y `String` resolvés el 95% de los casos.

### Por referencia: guardan una dirección hacia un objeto

`String`, los arrays y cualquier clase que crees. La variable no guarda el objeto, guarda **dónde está** (lo vas a ver mucho en POO).

```java
String nombre = "Facundo";   // nombre "apunta" a un objeto String
```

> Ojo: `'A'` (comillas simples) es un `char`; `"A"` (comillas dobles) es un `String`.

## 2.4 Conversión de tipos (casting)

### Implícito (widening, "agrandar"): automático

De un tipo **chico** a uno **grande**. No se pierde nada, así que Java lo hace solo:

```java
int entero = 10;
double decimal = entero;   // 10.0
```

### Explícito (narrowing, "achicar"): lo pedís vos

De **grande** a **chico**. Se puede perder información, así que Java te obliga a escribir `(tipo)`:

```java
double precioExacto = 45.89;
int precioAproximado = (int) precioExacto;   // 45 → ¡se cortan los decimales, NO redondea!
```

## 2.5 Operadores

### Aritméticos

| Operador | Qué hace | Ejemplo | Resultado |
|---|---|---|---|
| `+` | suma | `7 + 2` | `9` |
| `-` | resta | `7 - 2` | `5` |
| `*` | multiplicación | `7 * 2` | `14` |
| `/` | división | `7 / 2` | `3` ⚠️ |
| `%` | **resto** (módulo) | `7 % 2` | `1` |

> ⚠️ **División entera:** si los dos números son enteros, el resultado es entero (se tiran los decimales). `7 / 2` da `3`, no `3.5`. Para obtener decimales, al menos uno tiene que ser decimal: `7 / 2.0` → `3.5`, o `(double) 7 / 2` → `3.5`.

> 💡 El `%` sirve muchísimo para saber si un número es par: `n % 2 == 0`.

### Relacionales (comparan y devuelven `boolean`)

`==` igual · `!=` distinto · `>` mayor · `<` menor · `>=` mayor o igual · `<=` menor o igual

> ⚠️ `=` **asigna**; `==` **compara**. No los confundas.

### Lógicos (combinan condiciones)

| Operador | Nombre | Es `true` cuando... |
|---|---|---|
| `&&` | Y (AND) | **ambas** son verdaderas |
| `\|\|` | O (OR) | **al menos una** es verdadera |
| `!` | NO (NOT) | invierte: `!true` → `false` |

```java
int edad = 20;
boolean esEstudiante = true;
boolean tieneEdad = edad >= 18;                       // true
boolean puedeIngresar = tieneEdad && esEstudiante;    // true
```

### Incremento y asignación compuesta

```java
int x = 5;
x++;      // x = x + 1  → 6
x--;      // x = x - 1  → 5
x += 3;   // x = x + 3  → 8
x *= 2;   // x = x * 2  → 16
```

## 2.6 Ejercicio de la lección

Declará 3 notas, calculá el promedio con `double` y guardá en un `boolean` si aprobó (promedio ≥ 6).

<details>
<summary>✅ Ver solución</summary>

```java
public class PromedioAlumno {
    public static void main(String[] args) {
        double nota1 = 7.5;
        double nota2 = 5.0;
        double nota3 = 8.0;

        double promedio = (nota1 + nota2 + nota3) / 3;
        boolean aprobo = promedio >= 6.0;

        System.out.println("Promedio: " + promedio);   // 6.833333333333333
        System.out.println("¿Aprobó? " + aprobo);      // true
    }
}
```
</details>

## 🧠 Preguntas escondidas — Lección 2

<details>
<summary>1. ¿Qué significa que Java sea "estáticamente tipado"?</summary>

Que cada variable tiene un tipo declarado que **no puede cambiar** durante la ejecución.
</details>

<details>
<summary>2. ¿Cuánto vale <code>17 / 5</code>? ¿Y <code>17 % 5</code>? ¿Y <code>17 / 5.0</code>?</summary>

`17 / 5` = `3` (división entera). `17 % 5` = `2` (resto). `17 / 5.0` = `3.4`.
</details>

<details>
<summary>3. ¿Qué imprime <code>int n = (int) 9.99; System.out.println(n);</code>?</summary>

`9`. El casting a `int` **corta** los decimales, no redondea.
</details>

<details>
<summary>4. ¿Por qué <code>int x; System.out.println(x);</code> no compila (dentro de un método)?</summary>

Porque las variables **locales** no reciben valor automático y el compilador exige asignación antes de leerlas.
</details>

<details>
<summary>5. ¿Qué valor tienen automáticamente un campo <code>int</code>, uno <code>boolean</code> y uno <code>String</code> de una clase?</summary>

`0`, `false` y `null`.
</details>

<details>
<summary>6. ¿Diferencia entre <code>'A'</code> y <code>"A"</code>?</summary>

`'A'` es un `char` (un carácter primitivo). `"A"` es un `String` (un objeto texto).
</details>

<details>
<summary>7. ¿Qué devuelve <code>true && false</code>? ¿Y <code>true || false</code>? ¿Y <code>!(5 > 3)</code>?</summary>

`false`, `true` y `false`.
</details>

<details>
<summary>8. ¿Cómo sabés si un número <code>n</code> es par?</summary>

`n % 2 == 0`.
</details>

<details>
<summary>9. Declarás <code>String mensaje</code> dentro de un <code>if</code>. ¿Lo podés usar después de cerrar el <code>if</code>?</summary>

No: su **ámbito** termina en la llave que cierra el `if`.
</details>

<details>
<summary>10. ¿Por qué <code>long poblacion = 8000000000;</code> da error y cómo se arregla?</summary>

Porque `8000000000` no entra en un `int` (el tipo por defecto de los números enteros escritos). Se arregla con la `L`: `8000000000L`.
</details>


---
---

# Lección 3 — Control de flujo y bucles

📎 Original: https://facundouferer.ar/cursos/java/03-control-de-flujo-y-bucles/

Hasta ahora los programas se ejecutaban **de arriba hacia abajo, línea por línea**. El **control de flujo** permite dos cosas nuevas:

1. **Decidir**: ejecutar algo **solo si** se cumple una condición (`if`, `switch`).
2. **Repetir**: ejecutar algo **muchas veces** (`for`, `while`, `do-while`).

## 3.1 `if`, `else if`, `else`: tomar decisiones

Es como hablar: *"**Si** llueve, llevo paraguas; **si no**, llevo lentes de sol"*.

```java
int nota = 85;

if (nota >= 90) {
    System.out.println("Excelente");
} else if (nota >= 70) {
    System.out.println("Aprobado");
} else {
    System.out.println("Reprobado");
}
// Imprime: Aprobado
```

Cómo lo lee Java, paso a paso:
1. ¿`85 >= 90`? No → salta.
2. ¿`85 >= 70`? Sí → imprime "Aprobado" y **sale de toda la cadena** (no revisa más).
3. El `else` solo corre si **ninguna** condición anterior fue verdadera.

> 💡 El orden importa: si pusieras primero `nota >= 70`, un 95 diría "Aprobado" y nunca llegaría a "Excelente".

### Operador ternario: un `if` en una línea

```java
String resultado = (nota >= 70) ? "Aprobado" : "Reprobado";
//                  condición   ?  si es true  :  si es false
```

Usalo solo para asignaciones simples; si se complica, volvé al `if`.

## 3.2 `switch`: elegir entre muchos valores fijos

Cuando comparás **una misma variable** contra muchos valores concretos:

```java
int dia = 3;

switch (dia) {
    case 1:
        System.out.println("Lunes");
        break;          // ← ¡importante!
    case 2:
        System.out.println("Martes");
        break;
    case 3:
        System.out.println("Miércoles");
        break;
    default:            // si no coincide con ninguno
        System.out.println("Día no válido");
        break;
}
```

> ⚠️ **¿Para qué el `break`?** Sin él, Java "se cae" al caso siguiente y ejecuta también ese (*fall-through*). Si sacás el `break` del `case 3`, imprimiría "Miércoles" **y** "Día no válido".

### Switch moderno con flechas `->` (recomendado)

No necesita `break` y no se "cae":

```java
// Como expresión: devuelve un valor
String nombreDia = switch (dia) {
    case 1 -> "Lunes";
    case 2 -> "Martes";
    case 3 -> "Miércoles";
    default -> "Día no válido";
};

// Para ejecutar acciones (muy usado en menús)
switch (opcion) {
    case 1 -> System.out.println("Cargar persona");
    case 2 -> System.out.println("Listar personas");
    case 0 -> System.out.println("Fin del programa");
    default -> System.out.println("Opción inválida");
}
```

Si un caso necesita varias líneas: `case 1 -> { ...varias líneas... }`.

## 3.3 Bucles: repetir

### `for`: cuando **sabés cuántas veces**

```java
for (int i = 1; i <= 5; i++) {
    System.out.println("Iteración número: " + i);
}
```

Las tres partes del `for`:

```
for ( int i = 1 ;  i <= 5  ;  i++ )
      ↑ inicio     ↑ condición  ↑ paso
      (una vez)    (antes de     (al final de
                    cada vuelta)  cada vuelta)
```

Recorrido: `i=1` → ¿1≤5? sí → imprime → `i=2` → ... → `i=6` → ¿6≤5? no → termina. Imprime 5 líneas.

### `while`: cuando **no sabés cuántas veces**, pero sí hasta cuándo

Pregunta la condición **antes** de cada vuelta. Si es falsa de entrada, **no se ejecuta nunca**.

```java
int contador = 0;
while (contador < 3) {
    System.out.println("Contador: " + contador);
    contador++;   // ⚠️ sin esto, el bucle es infinito
}
// Contador: 0, Contador: 1, Contador: 2
```

### `do-while`: se ejecuta **al menos una vez**

Pregunta la condición **al final**:

```java
int numero = 10;
do {
    System.out.println("Se ejecuta al menos una vez");
} while (numero < 5);
// Se imprime UNA vez, aunque 10 < 5 es falso
```

Ideal para menús: "mostrá el menú, y repetilo mientras la opción no sea salir".

| Bucle | Pregunta | Mínimo de ejecuciones | Uso típico |
|---|---|---|---|
| `for` | antes | 0 | Cantidad conocida de vueltas |
| `while` | antes | 0 | Repetir mientras algo sea cierto |
| `do-while` | después | **1** | Menús, pedir datos hasta que sean válidos |

## 3.4 `break` y `continue`

- **`break`**: corta el bucle **inmediatamente** y sale.
- **`continue`**: saltea **esta** vuelta y sigue con la siguiente.

```java
for (int i = 1; i <= 10; i++) {
    if (i == 5) continue;   // saltea el 5
    if (i == 8) break;      // al llegar a 8, termina todo
    System.out.print(i + " ");
}
// Imprime: 1 2 3 4 6 7
```

## 3.5 Ejercicio de la lección

Sumá todos los números pares entre 1 y 100.

<details>
<summary>✅ Ver solución</summary>

```java
public class SumaPares {
    public static void main(String[] args) {
        int suma = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                suma += i;
            }
        }
        System.out.println("Suma de pares: " + suma);   // 2550
    }
}
```

Variante más eficiente (saltando de a 2): `for (int i = 2; i <= 100; i += 2) suma += i;`
</details>

## 🧠 Preguntas escondidas — Lección 3

<details>
<summary>1. ¿Qué imprime este código con <code>nota = 95</code>? <code>if (nota >= 70) "Aprobado" else if (nota >= 90) "Excelente"</code></summary>

"Aprobado". La primera condición verdadera gana y las demás ni se revisan. Por eso hay que ordenar de la más exigente a la menos exigente.
</details>

<details>
<summary>2. ¿Qué pasa en un <code>switch</code> clásico si te olvidás un <code>break</code>?</summary>

Se ejecuta también el caso siguiente (*fall-through*), hasta encontrar un `break` o el final.
</details>

<details>
<summary>3. ¿Cuál es la diferencia clave entre <code>while</code> y <code>do-while</code>?</summary>

`while` pregunta antes (puede no ejecutarse nunca); `do-while` pregunta después (se ejecuta al menos una vez).
</details>

<details>
<summary>4. ¿Cuántas veces imprime <code>for (int i = 0; i < 4; i++)</code>?</summary>

4 veces (i = 0, 1, 2, 3).
</details>

<details>
<summary>5. ¿Qué imprime? <code>for (int i=1;i<=6;i++){ if(i%2==0) continue; System.out.print(i); }</code></summary>

`135`. Los pares se saltean con `continue`.
</details>

<details>
<summary>6. ¿Qué pasa con <code>int c = 0; while (c < 3) { System.out.println(c); }</code>?</summary>

Bucle **infinito**: `c` nunca cambia, así que `c < 3` siempre es verdadero. Falta `c++`.
</details>

<details>
<summary>7. Reescribí con ternario: <code>if (edad >= 18) tipo = "Mayor"; else tipo = "Menor";</code></summary>

`String tipo = (edad >= 18) ? "Mayor" : "Menor";`
</details>

<details>
<summary>8. ¿Necesita <code>break</code> el switch con flechas <code>-></code>?</summary>

No. Cada caso ejecuta solo lo suyo y no "se cae" al siguiente.
</details>

---
---

# Lección 4 — Arrays y Strings

📎 Original: https://facundouferer.ar/cursos/java/04-arrays-y-strings/

## 4.1 ¿Por qué existe el array?

Si tenés que guardar las notas de 30 alumnos, no vas a declarar `nota1`, `nota2`, ..., `nota30`. Un **array** es **una sola variable que guarda muchos valores del mismo tipo**, uno al lado del otro, como una **fila de casilleros numerados**.

```
 notas →  [ 7 ][ 9 ][ 4 ][ 8 ][ 6 ]
 índice     0    1    2    3    4
```

Tres reglas que salen de cómo está guardado en memoria (un bloque contiguo, sin huecos):

1. **El índice arranca en 0.** No es "el número de casillero", es "cuántos casilleros me corro desde el inicio". El último índice válido es siempre `length - 1`.
2. **Acceder a cualquier posición es instantáneo** (se calcula con una cuenta: inicio + índice × tamaño). En análisis de algoritmos esto se escribe **O(1)**.
3. **El tamaño es fijo.** Una vez creado, no crece ni se achica.

> ⚠️ `array.length` (sin paréntesis, es un atributo) vs. `texto.length()` (con paréntesis, es un método de String). Error clásico.

## 4.2 Crear arrays

Tres cosas distintas: **declarar** (crear la variable), **instanciar** (reservar el lugar), **inicializar** (poner valores).

```java
// 1) Crear vacío: Java lo llena con valores por defecto
int[] edades = new int[5];               // [0, 0, 0, 0, 0]

// 2) Con valores directamente (el tamaño lo deduce Java)
String[] lenguajes = {"Java", "Python", "Go"};

// 3) Declarar ahora, crear después
double[] precios;                        // vale null: todavía no hay array
precios = new double[3];                 // ahora sí: [0.0, 0.0, 0.0]
```

Usá `int[] edades` (no `int edades[]`, que compila pero es estilo viejo de C).

### Valores por defecto

| Tipo | Valor inicial |
|---|---|
| `int`, `long`, `short`, `byte` | `0` |
| `double`, `float` | `0.0` |
| `char` | `'\u0000'` (carácter nulo) |
| `boolean` | `false` |
| `String` u otros objetos | `null` |

> ⚠️ `new String[3]` **no** te da tres textos vacíos: te da tres `null`. Llamar `.length()` sobre uno → `NullPointerException`.

### Errores de ejecución típicos

```java
int[] datos = new int[3];   // índices válidos: 0, 1, 2
datos[3] = 99;   // 💥 ArrayIndexOutOfBoundsException (el 3 no existe)
datos[-1] = 99;  // 💥 ArrayIndexOutOfBoundsException
int[] otro = new int[-5];   // 💥 NegativeArraySizeException
```

## 4.3 Recorrer un array

```java
String[] frutas = {"Manzana", "Banana", "Naranja"};

// A) for clásico: tenés el índice → podés LEER y MODIFICAR
for (int i = 0; i < frutas.length; i++) {
    System.out.println("Índice " + i + ": " + frutas[i]);
}

// B) for-each: más limpio, solo para LEER
for (String fruta : frutas) {
    System.out.println(fruta);
}

// C) hacia atrás
for (int i = frutas.length - 1; i >= 0; i--) {
    System.out.println(frutas[i]);
}
```

> ⚠️ **El for-each no modifica el array**: la variable es una **copia** del elemento.
> ```java
> int[] numeros = {1, 2, 3};
> for (int n : numeros) { n = n * 2; }       // no cambia nada
> for (int i = 0; i < numeros.length; i++) { numeros[i] *= 2; }   // ✅ ahora [2, 4, 6]
> ```
> Regla: **¿tenés que escribir? → índice. ¿Solo leer? → for-each.**

## 4.4 "Agrandar" un array: crear otro y copiar

No existe `array.add(...)`. Si se llena, se crea uno **nuevo más grande** y se copian los datos:

```java
import java.util.Arrays;

int[] datos = {10, 20, 30, 40};
int[] masGrande = Arrays.copyOf(datos, 8);          // [10, 20, 30, 40, 0, 0, 0, 0]
int[] medio = Arrays.copyOfRange(datos, 1, 3);      // [20, 30]  (el 3 NO se incluye)

int[] destino = new int[8];
System.arraycopy(datos, 0, destino, 0, datos.length);
//               origen, desde, destino, hacia, cuántos
```

Copiar cuesta tiempo (n elementos = n copias). Por eso las listas dinámicas (`ArrayList`) **duplican** la capacidad cuando se llenan, en lugar de agrandar de a uno.

## 4.5 Arrays de primitivos vs. arrays de objetos

- Array de primitivos (`int[]`): **guarda los valores**.
- Array de objetos (`String[]`, `Persona[]`): **guarda referencias** (flechas) a objetos que viven en otro lado.

Consecuencia: `Arrays.copyOf` hace una **copia superficial**: copia las flechas, no los objetos. Los dos arrays apuntan a los **mismos** objetos.

```java
StringBuilder[] original = { new StringBuilder("Hola") };
StringBuilder[] copia = Arrays.copyOf(original, 1);
copia[0].append(" mundo");
System.out.println(original[0]);   // "Hola mundo" ← ¡cambió también!
```

(Con `String` no pasa porque los `String` no se pueden modificar; lo vemos en 4.8.)

## 4.6 Matrices (arrays de arrays)

Java no tiene "matrices" de verdad: tiene **arrays cuyos elementos son arrays**.

```java
int[][] tablero = {
    {1, 2, 3},
    {4, 5, 6},
    {7, 8, 9}
};

System.out.println(tablero[1][2]);   // fila 1, columna 2 → 6

for (int fila = 0; fila < tablero.length; fila++) {
    for (int col = 0; col < tablero[fila].length; col++) {   // largo de ESA fila
        System.out.print(tablero[fila][col] + " ");
    }
    System.out.println();
}
```

Como cada fila es un array independiente, pueden tener **distinto largo** (array irregular o *jagged*):

```java
int[][] datos = new int[3][];          // 3 filas, todavía en null
datos[0] = new int[]{1, 2, 3};
datos[1] = new int[]{4, 5, 6, 7, 8};
datos[2] = new int[]{9, 0};
```

Para imprimir una matriz entera: `Arrays.deepToString(tablero)` (con `toString` solo verías direcciones).

## 4.7 La caja de herramientas `java.util.Arrays`

| Método | Qué hace |
|---|---|
| `Arrays.toString(a)` | Texto legible: `[1, 2, 3]` |
| `Arrays.deepToString(m)` | Lo mismo para matrices |
| `Arrays.sort(a)` | Ordena **modificando** el array |
| `Arrays.binarySearch(a, v)` | Busca rápido — **exige array ordenado** |
| `Arrays.copyOf(a, n)` / `copyOfRange(a, d, h)` | Copias |
| `Arrays.fill(a, v)` | Llena todo con un valor |
| `Arrays.equals(a, b)` | Compara el **contenido** |
| `Arrays.stream(a).sum()` / `.max()` / `.average()` | Estadísticas sin bucles |

```java
int[] numeros = {42, 12, 89, 7, 23};
Arrays.sort(numeros);                                  // [7, 12, 23, 42, 89]
System.out.println(Arrays.binarySearch(numeros, 23));  // 2
System.out.println(Arrays.stream(numeros).sum());      // 173
```

Dos trampas:

```java
int[] a = {1, 2, 3};
int[] b = {1, 2, 3};
System.out.println(a == b);               // false (son dos arrays distintos)
System.out.println(Arrays.equals(a, b));  // true  ✅ (mismo contenido)
```

Y `binarySearch` sobre un array **desordenado** devuelve cualquier cosa **sin avisar**. Siempre ordená antes.

## 4.8 Strings: son inmutables

Un `String` es un objeto que guarda texto. Su regla central: **una vez creado, no cambia nunca**. Ningún método lo modifica: todos devuelven un **String nuevo**.

```java
String texto = "hola";
texto.toUpperCase();                 // devuelve "HOLA"... pero nadie lo guardó
System.out.println(texto);           // "hola" — no cambió

String mayus = texto.toUpperCase();  // ✅ guardás el resultado
System.out.println(mayus);           // "HOLA"
```

> ⚠️ Error número uno con String: **olvidarte de guardar el resultado**. No da error, simplemente no pasa nada.

¿Por qué inmutable? **Seguridad** (una ruta validada no puede cambiar después), **hilos** (se comparte sin riesgo), **velocidad** (su hash se calcula una vez) y **reutilización** (la JVM puede compartir el mismo objeto).

## 4.9 El String Pool y por qué NO usar `==` con textos

La JVM guarda los textos literales (entre comillas) en un "depósito" compartido llamado **String Constant Pool**, para no duplicarlos.

```java
String s1 = "Java";
String s2 = "Java";              // reutiliza el mismo objeto del pool
String s3 = new String("Java");  // fuerza un objeto NUEVO

System.out.println(s1 == s2);       // true  (misma flecha, por casualidad)
System.out.println(s1 == s3);       // false (otro objeto)
System.out.println(s1.equals(s3));  // true  ✅ (mismo contenido)
```

```java
String parte = "Ja";
String c = parte + "va";          // se arma al ejecutar → objeto nuevo
System.out.println("Java" == c);         // false 😱
System.out.println("Java".equals(c));    // true  ✅
```

> 🔑 **Regla de oro:** para comparar textos usá **siempre `.equals()`** (o `.equalsIgnoreCase()` para ignorar mayúsculas). `==` compara si son **el mismo objeto**, no si **dicen lo mismo**.

**Truco anti-NullPointerException:** poné el literal a la izquierda: `"salir".equals(entrada)` nunca explota aunque `entrada` sea `null`.

## 4.10 Métodos esenciales de String

Los textos también se indexan desde 0:

```
 "Java 2026"
  J a v a   2 0 2 6
  0 1 2 3 4 5 6 7 8      length() = 9, último índice = 8
```

| Método | Devuelve |
|---|---|
| `length()` | Cantidad de caracteres |
| `charAt(i)` | El carácter en la posición `i` |
| `substring(d, h)` | Fragmento de `d` a `h-1` (fin **excluido**) |
| `indexOf(s)` | Posición de `s`, o `-1` si no está |
| `contains(s)` / `startsWith(s)` / `endsWith(s)` | `true`/`false` |
| `toUpperCase()` / `toLowerCase()` | Copia en mayúsculas/minúsculas |
| `trim()` / `strip()` | Copia sin espacios en los extremos (`strip` es la moderna) |
| `isEmpty()` / `isBlank()` | ¿Mide 0? / ¿Solo tiene espacios? |
| `replace(a, b)` | Copia reemplazando |
| `split(sep)` | Parte en un `String[]` |
| `String.join(sep, partes)` | Une con un separador |
| `repeat(n)` | Repite `n` veces |
| `toCharArray()` | Un `char[]` |

```java
String texto = "  Aprendiendo Java en 2026  ";
System.out.println(texto.trim());               // "Aprendiendo Java en 2026"
System.out.println(texto.contains("Java"));     // true
System.out.println(texto.indexOf("Java"));      // 14
System.out.println(texto.substring(14, 18));    // "Java"

String csv = "Buenos Aires,Neuquén,Córdoba";
String[] provincias = csv.split(",");           // 3 elementos
System.out.println(String.join(" | ", provincias));   // Buenos Aires | Neuquén | Córdoba

String s = "      ";
System.out.println(s.isEmpty());   // false (tiene 6 espacios)
System.out.println(s.isBlank());   // true  (son todos espacios)
```

### Formatear

```java
String nombre = "Laura";
double promedio = 8.457;
System.out.println("Alumna: %s — promedio %.2f".formatted(nombre, promedio));
// Alumna: Laura — promedio 8,46   (%s = texto, %.2f = decimal con 2 cifras)
```

## 4.11 `StringBuilder`: para armar texto en bucles

Como `String` es inmutable, cada `+=` dentro de un bucle **crea un objeto nuevo y copia todo** lo acumulado. Con miles de vueltas es lentísimo.

```java
// ❌ Lento: 1000 objetos y medio millón de copias
String resultado = "";
for (int i = 0; i < 1000; i++) resultado += i + ", ";

// ✅ Rápido: un único "borrador" modificable
StringBuilder sb = new StringBuilder();
for (int i = 0; i < 1000; i++) sb.append(i).append(", ");
String resultadoFinal = sb.toString();
```

Métodos: `append`, `insert`, `replace`, `deleteCharAt`, `reverse`, `toString`.

> Fuera de un bucle, `"Hola " + nombre + "!"` está perfecto: el compilador ya lo optimiza.
> `StringBuffer` es igual pero más lento (preparado para varios hilos). Usá `StringBuilder`.

## 4.12 Ejercicios de la lección

**Palíndromo:** decidir si un texto se lee igual al revés, ignorando espacios y mayúsculas.

<details>
<summary>✅ Ver solución</summary>

```java
public class VerificadorPalindromo {
    public static boolean esPalindromo(String texto) {
        if (texto == null) return false;
        String limpio = texto.replaceAll("\\s+", "").toLowerCase();   // sin espacios, en minúsculas
        int izq = 0;
        int der = limpio.length() - 1;
        while (izq < der) {                     // dos "dedos" que se acercan al centro
            if (limpio.charAt(izq) != limpio.charAt(der)) return false;
            izq++;
            der--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(esPalindromo("Neuquen"));            // true
        System.out.println(esPalindromo("Anita lava la tina")); // true
        System.out.println(esPalindromo("Java"));               // false
    }
}
```
</details>

**Estadísticas:** mínimo, máximo y promedio en un solo recorrido.

<details>
<summary>✅ Ver solución</summary>

```java
public class EstadisticasTemperaturas {
    public static void main(String[] args) {
        int[] temperaturas = {18, 25, 12, 31, 22, 9, 27};
        int min = temperaturas[0];   // ¡arrancar con el primero, NO con 0!
        int max = temperaturas[0];
        long suma = 0;
        for (int t : temperaturas) {
            if (t < min) min = t;
            if (t > max) max = t;
            suma += t;
        }
        double promedio = (double) suma / temperaturas.length;   // (double) evita la división entera
        System.out.println("Mínima: " + min + " | Máxima: " + max);
        System.out.println("Promedio: %.2f".formatted(promedio));
    }
}
```

¿Por qué no arrancar `max` en 0? Si todas las temperaturas fueran negativas, el máximo daría 0, que ni siquiera está en el array.
</details>

**Contar palabras y la más larga:**

<details>
<summary>✅ Ver solución</summary>

```java
public class AnalizadorTexto {
    public static void main(String[] args) {
        String texto = "  Java  es un lenguaje   compilado e interpretado  ";
        String[] palabras = texto.strip().split("\\s+");   // \\s+ = "uno o más espacios"
        String masLarga = "";
        for (String p : palabras) {
            if (p.length() > masLarga.length()) masLarga = p;
        }
        System.out.println("Palabras: " + palabras.length);   // 7
        System.out.println("Más larga: " + masLarga);         // interpretado
    }
}
```

Con `split(" ")` los espacios dobles generarían "palabras" vacías.
</details>

## 🧠 Preguntas escondidas — Lección 4

<details>
<summary>1. Un array tiene <code>length = 10</code>. ¿Cuál es el primer y el último índice válido?</summary>

Primero: `0`. Último: `9` (`length - 1`).
</details>

<details>
<summary>2. ¿Qué contiene <code>new boolean[4]</code> recién creado? ¿Y <code>new String[2]</code>?</summary>

`[false, false, false, false]` y `[null, null]`.
</details>

<details>
<summary>3. ¿Por qué este for-each no duplica los valores? <code>for (int n : nums) n = n * 2;</code></summary>

Porque `n` es una **copia** de cada elemento; modificarla no toca el array. Hay que usar un `for` con índice.
</details>

<details>
<summary>4. ¿Se puede agregar un elemento a un array lleno? ¿Cómo se "agranda"?</summary>

No se puede: el tamaño es fijo. Se crea un array nuevo más grande (por ejemplo con `Arrays.copyOf`) y se copian los datos.
</details>

<details>
<summary>5. ¿Qué devuelve <code>"Programar".substring(3, 6)</code>?</summary>

`"gra"` (posiciones 3, 4 y 5; el 6 se excluye).
</details>

<details>
<summary>6. ¿Por qué <code>==</code> no sirve para comparar Strings? ¿Qué se usa?</summary>

Porque compara si son el **mismo objeto** en memoria, no si tienen el mismo texto. Se usa `.equals()` (o `.equalsIgnoreCase()`).
</details>

<details>
<summary>7. ¿Qué imprime? <code>String s = "hola"; s.toUpperCase(); System.out.println(s);</code></summary>

`hola`. Los String son inmutables y el resultado de `toUpperCase()` no se guardó.
</details>

<details>
<summary>8. ¿Cuándo conviene usar <code>StringBuilder</code>?</summary>

Cuando armás texto **repetidamente dentro de un bucle**. Evita crear un objeto nuevo y copiar todo en cada vuelta.
</details>

<details>
<summary>9. ¿Qué pasa si usás <code>Arrays.binarySearch</code> sobre un array desordenado?</summary>

Devuelve un resultado incorrecto **sin avisar**. Hay que ordenar antes con `Arrays.sort`.
</details>

<details>
<summary>10. ¿Cómo comparás el contenido de dos arrays <code>a</code> y <code>b</code>?</summary>

`Arrays.equals(a, b)` (para matrices, `Arrays.deepEquals`).
</details>

<details>
<summary>11. ¿Diferencia entre <code>isEmpty()</code> e <code>isBlank()</code> para <code>"   "</code>?</summary>

`isEmpty()` → `false` (tiene 3 caracteres). `isBlank()` → `true` (son todos espacios).
</details>

<details>
<summary>12. En <code>int[][] m = new int[3][];</code>, ¿qué vale <code>m[0]</code>?</summary>

`null`: se creó solo el array externo; las filas hay que crearlas aparte.
</details>


---
---

# Lección 5 — Métodos y funciones

📎 Original: https://facundouferer.ar/cursos/java/05-metodos-y-funciones/

## 5.1 ¿Qué es un método?

Un **método** es un **bloque de código con nombre** que hace una tarea concreta y que podés **reutilizar** las veces que quieras. Es como una **receta**: la escribís una vez y la "llamás" cada vez que querés cocinar ese plato.

Sirve para aplicar el principio **DRY** (*Don't Repeat Yourself*, "no te repitas"): si copiás y pegás el mismo código en tres lados, cuando haya que corregirlo te vas a olvidar de uno.

## 5.2 Anatomía de un método

```
[modificadores] tipoDeRetorno nombre(tipo param1, tipo param2) {
    // cuerpo
    return valor;   // obligatorio si el tipo de retorno NO es void
}
```

```java
public class OperacionesMatematicas {

    // Devuelve un int
    public static int multiplicar(int a, int b) {
        return a * b;
    }

    // No devuelve nada (void): solo hace algo
    public static void mostrarMensaje(String mensaje) {
        System.out.println("[LOG]: " + mensaje);
    }

    public static void main(String[] args) {
        int resultado = multiplicar(6, 7);   // 42
        mostrarMensaje("El resultado es: " + resultado);
    }
}
```

Vocabulario:
- **Parámetros**: las variables de la firma (`int a, int b`). Son los "ingredientes" que espera.
- **Argumentos**: los valores concretos que le pasás al llamarlo (`6, 7`).
- **Tipo de retorno**: qué devuelve (`int`, `double`, `String`...) o `void` si nada.
- **`return`**: devuelve el valor **y termina** el método en ese instante.

## 5.3 La pila de llamadas (Call Stack)

Cada vez que llamás un método, Java apila una "hoja" (*stack frame*) con sus parámetros y variables locales. Cuando el método termina, la hoja se saca de la pila.

```
 main llama a multiplicar(6, 7):

 ┌──────────────────────┐
 │ multiplicar          │  ← arriba: el que se está ejecutando
 │   a = 6, b = 7       │
 ├──────────────────────┤
 │ main                 │  ← espera a que multiplicar termine
 │   resultado = ?      │
 └──────────────────────┘
```

Por eso las variables locales de un método **no existen** fuera de él: viven en su hoja, y la hoja se tira al terminar.

## 5.4 Java SIEMPRE pasa por valor

Esto se pregunta muchísimo. **Java copia el valor** de cada argumento al parámetro. Pero "el valor" depende del tipo:

1. **Primitivos (`int`, `double`...)**: se copia **el número**. Cambiar el parámetro **no afecta** al original.
2. **Objetos y arrays**: se copia **la referencia** (la flecha). El método puede **modificar el contenido** del objeto, pero **no puede hacer que la variable original apunte a otro objeto**.

```java
public class DemostracionPasajeValor {
    public static void main(String[] args) {
        int x = 10;
        modificarPrimitivo(x);
        System.out.println(x);            // 10 → no cambió

        int[] numeros = {1, 2, 3};
        modificarArray(numeros);
        System.out.println(numeros[0]);   // 99 → el contenido SÍ cambió
    }

    static void modificarPrimitivo(int numero) {
        numero = 500;   // cambia solo la copia
    }

    static void modificarArray(int[] arr) {
        arr[0] = 99;    // sigue la flecha y modifica el array original
    }
}
```

> Analogía: te paso una **fotocopia de la dirección** de mi casa. Con esa fotocopia podés ir y pintarme la puerta (modificar el contenido). Pero si tachás la dirección de tu fotocopia y escribís otra, mi casa no se muda.

## 5.5 Sobrecarga de métodos

Varios métodos pueden llamarse **igual** si tienen **parámetros distintos** (cantidad, tipo u orden). Java elige cuál usar según los argumentos:

```java
public class CalculadoraAvanzada {
    public static int sumar(int a, int b)            { return a + b; }
    public static int sumar(int a, int b, int c)     { return a + b + c; }
    public static double sumar(double a, double b)   { return a + b; }

    public static void main(String[] args) {
        System.out.println(sumar(5, 10));       // versión (int, int)          → 15
        System.out.println(sumar(5, 10, 15));   // versión (int, int, int)     → 30
        System.out.println(sumar(3.5, 2.5));    // versión (double, double)    → 6.0
    }
}
```

> ⚠️ Cambiar **solo el tipo de retorno** no es sobrecarga válida: `int f()` y `double f()` juntos no compilan.

## 5.6 `static` vs. métodos de instancia

| | Método `static` | Método de instancia (sin `static`) |
|---|---|---|
| Pertenece a... | La **clase** | Cada **objeto** |
| Cómo se llama | `NombreClase.metodo()` | `objeto.metodo()` |
| ¿Necesita `new`? | No | Sí |
| ¿Accede a los atributos del objeto? | No | Sí |
| Ejemplos | `Math.max(3, 7)`, `Math.sqrt(16)` | `cuenta.depositar(100)` |

Los `static` son ideales para utilidades que no dependen de ningún objeto (cálculos puros). Los de instancia se ven a fondo en POO.

## 5.7 Recursión: un método que se llama a sí mismo

Un método **recursivo** resuelve un problema llamándose a sí mismo con una versión **más chica** del problema. Necesita **sí o sí** dos partes:

1. **Caso base**: cuándo parar (si no, se llama infinitamente → `StackOverflowError`).
2. **Caso recursivo**: la llamada a sí mismo, **acercándose** al caso base.

Ejemplo clásico: factorial. `5! = 5 × 4 × 3 × 2 × 1 = 120`, o sea `5! = 5 × 4!`.

```java
public static long factorial(int n) {
    if (n <= 1) {                  // 1) caso base
        return 1;
    }
    return n * factorial(n - 1);   // 2) caso recursivo (n se achica)
}
```

Cómo se ejecuta `factorial(4)`:

```
factorial(4) = 4 * factorial(3)
                   factorial(3) = 3 * factorial(2)
                                      factorial(2) = 2 * factorial(1)
                                                         factorial(1) = 1   ← caso base
                                      = 2 * 1 = 2
                   = 3 * 2 = 6
= 4 * 6 = 24
```

### Formas de recursión

- **Directa**: el método se llama a sí mismo (`factorial`).
- **Indirecta / mutua**: A llama a B, y B llama a A.

```java
static boolean esPar(int n)   { if (n < 0) return false; if (n == 0) return true;  return esImpar(n - 1); }
static boolean esImpar(int n) { if (n < 0) return false; if (n == 0) return false; return esPar(n - 1); }
```

- **De cola**: la llamada recursiva es lo **último** que hace el método. ⚠️ Java **no** la optimiza: igual consume pila.

### Recursión con límites (versión segura)

```java
public final class SumaRecursiva {
    private static final int MAX_RECURSIVE_DEPTH = 1_000;

    public static long sumarHasta(int n) {
        if (n < 0) { System.out.println("n no puede ser negativo"); return -1; }
        if (n > MAX_RECURSIVE_DEPTH) { System.out.println("n supera el límite"); return -1; }
        if (n == 0) return 0;              // caso base
        return n + sumarHasta(n - 1);      // caso recursivo
    }
}
```

El `-1` es un **valor centinela documentado**: como ninguna suma válida es negativa, `-1` significa "hubo un error".

### ¿Recursión o bucle?

- Recursión: cuando el problema **es naturalmente recursivo** (árboles, dividir y conquistar) y la profundidad está controlada.
- Bucle: para secuencias lineales (sumar, contar, recorrer un array), entradas grandes o cuando querés memoria predecible.

La recursión **no es "más avanzada"** que un bucle: es otra herramienta, con su costo (memoria de pila).

## 5.8 Ejercicio de la lección

Clase `EstadisticaUtils` con `promedio(int[])` y `promedio(double[])` (sobrecarga), `obtenerMayor(int[])` e `imprimirResumen(String, double)`.

<details>
<summary>✅ Ver solución</summary>

```java
public class EstadisticaUtils {
    public static double promedio(int[] numeros) {
        double suma = 0;
        for (int num : numeros) suma += num;
        return numeros.length > 0 ? suma / numeros.length : 0;
    }

    public static double promedio(double[] numeros) {
        double suma = 0;
        for (double num : numeros) suma += num;
        return numeros.length > 0 ? suma / numeros.length : 0;
    }

    public static int obtenerMayor(int[] numeros) {
        int max = numeros[0];
        for (int num : numeros) if (num > max) max = num;
        return max;
    }

    public static void imprimirResumen(String titulo, double resultado) {
        System.out.println("---------------------------");
        System.out.println(" " + titulo + ": " + resultado);
        System.out.println("---------------------------");
    }

    public static void main(String[] args) {
        int[] notas = {8, 9, 10, 7, 9};
        imprimirResumen("Promedio General", promedio(notas));   // 8.6
        imprimirResumen("Nota Máxima", obtenerMayor(notas));    // 10.0
    }
}
```
</details>

## 🧠 Preguntas escondidas — Lección 5

<details>
<summary>1. ¿Qué diferencia hay entre parámetro y argumento?</summary>

**Parámetro**: la variable declarada en la firma del método. **Argumento**: el valor concreto que se pasa al llamarlo.
</details>

<details>
<summary>2. ¿Qué significa <code>void</code> y qué pasa si un método no-void no tiene <code>return</code>?</summary>

`void` = no devuelve nada. Si el método declara un tipo de retorno (por ejemplo `int`) y no tiene `return` en todos los caminos, **no compila**.
</details>

<details>
<summary>3. Después de llamar <code>cambiar(x)</code> donde el método hace <code>x = 100</code>, ¿cuánto vale la <code>x</code> original (un int que valía 5)?</summary>

Sigue valiendo **5**. Java pasa por valor: se modificó la copia.
</details>

<details>
<summary>4. Si un método recibe un array y hace <code>arr[0] = 7</code>, ¿se ve el cambio afuera? ¿Por qué?</summary>

Sí. Se copió la **referencia**, y ambas apuntan al mismo array; el método modificó su contenido.
</details>

<details>
<summary>5. ¿Java tiene pasaje por referencia?</summary>

**No.** Siempre es por valor. Con objetos, el "valor" que se copia es la referencia.
</details>

<details>
<summary>6. ¿Es sobrecarga válida tener <code>int calcular(int x)</code> y <code>double calcular(int x)</code>?</summary>

No. Solo cambia el tipo de retorno; los parámetros son iguales. No compila.
</details>

<details>
<summary>7. ¿Cuáles son las dos partes obligatorias de un método recursivo?</summary>

Caso base (condición de parada) y caso recursivo (llamada que se acerca al caso base).
</details>

<details>
<summary>8. ¿Qué error aparece con una recursión sin caso base?</summary>

`StackOverflowError` (se llena la pila de llamadas).
</details>

<details>
<summary>9. ¿Cuánto da <code>factorial(5)</code>?</summary>

120.
</details>

<details>
<summary>10. ¿Cómo se llama un método <code>static</code> llamado <code>max</code> de la clase <code>Math</code>?</summary>

`Math.max(a, b)`, sin crear ningún objeto.
</details>

---
---

# Lección 6 — Algoritmia: especificación, verificación y complejidad

📎 Original: https://facundouferer.ar/cursos/java/23-algoritmia-verificacion-y-complejidad/

## 6.1 ¿Qué es un algoritmo?

Un **algoritmo** es una **secuencia finita y ordenada de pasos** que resuelve un problema y **termina** con una respuesta. Una receta de cocina es un algoritmo.

Programar bien no empieza escribiendo Java, sino respondiendo dos preguntas:

1. **¿Mi algoritmo da el resultado correcto?** (corrección)
2. **¿Usa tiempo y memoria razonables cuando los datos crecen?** (eficiencia)

## 6.2 Especificación: el contrato

Antes de programar, se escribe **qué tiene que hacer** el algoritmo, como un contrato:

| Parte | Pregunta | Ejemplo: buscar el máximo |
|---|---|---|
| **Entradas** | ¿Qué recibe? | Un array de enteros |
| **Precondiciones** | ¿Qué tiene que cumplirse ANTES? | El array no es `null` ni está vacío |
| **Salida** | ¿Qué devuelve? | Un entero que está en el array |
| **Postcondición** | ¿Qué tiene que ser cierto DESPUÉS? | Ningún elemento es mayor que el devuelto |
| **Errores** | ¿Qué hace si la entrada es inválida? | Avisa y devuelve un centinela (`Integer.MIN_VALUE`) |

"Buscar un número grande" no se puede verificar. "Devolver un valor del array tal que ninguno sea mayor" **sí**.

```java
static int maximo(int[] valores) {
    if (valores == null || valores.length == 0) {
        System.out.println("Error: valores debe contener al menos un elemento.");
        return Integer.MIN_VALUE;   // valor centinela documentado
    }
    int maximoActual = valores[0];
    for (int i = 1; i < valores.length; i++) {
        if (valores[i] > maximoActual) {
            maximoActual = valores[i];
        }
    }
    return maximoActual;
}
```

> ¿Por qué no devolver `0` si está vacío? Porque `0` **parece** un resultado válido. Un **valor centinela** es un valor especial, acordado y documentado, que significa "hubo un problema".

## 6.3 Fases para desarrollar un algoritmo

1. **Comprender** el problema (objetivo, datos, casos límite).
2. **Especificar** el contrato.
3. **Diseñar** (pseudocódigo, diagramas) antes de escribir Java.
4. **Argumentar** por qué es correcto.
5. **Analizar** la eficiencia.
6. **Implementar** con nombres claros y validaciones.
7. **Probar** casos normales, límites e inválidos.
8. **Medir y mejorar** solo si hay evidencia de que hace falta.

## 6.4 Verificación y pruebas

**Probar** = ejecutar con ejemplos concretos. Las pruebas dan **evidencia**, pero no **demuestran** que funcione en todos los casos.

Pruebas mínimas para `maximo`:

| Caso | Entrada | Esperado | Por qué probarlo |
|---|---|---|---|
| Normal | `{4, 9, 2}` | `9` | El caso típico |
| Todos negativos | `{-8, -3, -10}` | `-3` | Detecta el error de arrancar en 0 |
| Un solo elemento | `{7}` | `7` | Frontera mínima |
| Vacío | `{}` | `Integer.MIN_VALUE` | Entrada inválida |
| `null` | `null` | `Integer.MIN_VALUE` | Entrada inválida |

### Invariante de bucle

Un **invariante** es algo que **siempre es verdad** en cierto punto del bucle. Para `maximo`: *"antes de cada vuelta, `maximoActual` es el mayor de los elementos ya revisados"*. Al terminar, ya revisaste todos → `maximoActual` es el mayor de todo el array. Así se **razona** que es correcto, no solo se prueba.

### Correcto ≠ eficiente

```java
static boolean tieneDuplicadosLento(int[] valores) {
    for (int i = 0; i < valores.length; i++) {
        for (int j = i + 1; j < valores.length; j++) {   // compara cada par
            if (valores[i] == valores[j]) return true;
        }
    }
    return false;
}
```

Es **correcto**, pero con dos bucles anidados se vuelve lento con muchos datos. Una versión con `HashSet` es más rápida **a cambio de usar más memoria**. Optimizar es **elegir un intercambio**.

## 6.5 Complejidad: ¿cómo crece el costo?

- **Complejidad temporal**: cómo crece la **cantidad de operaciones** cuando crece la entrada (`n`).
- **Complejidad espacial**: cómo crece la **memoria extra** que usa.

Medir milisegundos depende de la máquina. Por eso se usa la **notación Big O**: describe la **tendencia de crecimiento**, ignorando constantes.

| Big O | Nombre | Ejemplo | Si n se duplica... |
|---|---|---|---|
| `O(1)` | Constante | Leer `valores[0]` | ...tarda lo mismo |
| `O(log n)` | Logarítmica | Búsqueda binaria | ...tarda **un paso más** |
| `O(n)` | Lineal | Recorrer un array para el máximo | ...tarda el doble |
| `O(n log n)` | Lineal-logarítmica | Ordenamientos eficientes (`Arrays.sort`) | ...un poco más del doble |
| `O(n²)` | Cuadrática | Dos bucles anidados (comparar todos los pares) | ...tarda **el cuádruple** |

Reglas:
- Se queda el **término dominante** y se tiran constantes: `3n + 20` → `O(n)`.
- Big O es una **guía de escalabilidad**, no un cronómetro: `O(n)` no significa "n milisegundos".

### Mejor, promedio y peor caso

Búsqueda lineal: si el valor está **primero** → `O(1)` (mejor caso); si está **último o no está** → `O(n)` (peor caso). Normalmente se informa el **peor caso**, porque es un límite garantizado.

## 6.6 Búsqueda binaria

**Idea:** como buscar una palabra en el diccionario. Abrís al medio; si tu palabra va antes, descartás la mitad derecha; si va después, la izquierda. Repetís. Cada paso **descarta la mitad** → `O(log n)`.

**Precondición crítica:** el array tiene que estar **ordenado**.

```java
static int busquedaBinaria(int[] ordenados, int objetivo) {
    if (ordenados == null) {
        System.out.println("Error: ordenados no puede ser null.");
        return -1;
    }
    int izquierda = 0;
    int derecha = ordenados.length - 1;

    while (izquierda <= derecha) {
        int medio = izquierda + (derecha - izquierda) / 2;   // evita desbordamiento
        int valor = ordenados[medio];

        if (valor == objetivo) return medio;          // ¡encontrado!
        if (valor < objetivo) izquierda = medio + 1;  // está a la derecha
        else derecha = medio - 1;                     // está a la izquierda
    }
    return -1;   // centinela: no está (ningún índice válido es negativo)
}
```

Ejemplo buscando `23` en `[7, 12, 23, 42, 89]`:

```
izq=0, der=4 → medio=2 → valor 23 == 23 → devuelve 2 ✅
```

Buscando `42`:
```
izq=0, der=4 → medio=2 → 23 < 42 → izq=3
izq=3, der=4 → medio=3 → 42 == 42 → devuelve 3 ✅
```

> ¿Por qué `izquierda + (derecha - izquierda) / 2` y no `(izquierda + derecha) / 2`? Porque con números enormes la suma podría pasarse del máximo de `int` (desbordamiento).

Pruebas esenciales: array vacío, objetivo al inicio / al final / en el medio, objetivo ausente, negativos, repetidos y `null`.

## 6.7 Comparar alternativas con honestidad

Muchas búsquedas sobre datos desordenados:

| Estrategia | Preparación | Cada búsqueda |
|---|---|---|
| Búsqueda lineal | nada | `O(n)` |
| Ordenar + búsqueda binaria | `O(n log n)` tiempo + `O(n)` memoria | `O(log n)` |
| `HashSet` | `O(n)` tiempo + `O(n)` memoria | `O(1)` normalmente (pierde el orden) |

Para **una** búsqueda, preparar no conviene. Para **miles**, sí. Depende del caso real.

## 6.8 Errores frecuentes

1. Programar antes de especificar.
2. Probar solo el "camino feliz" (olvidar `null`, vacío, negativos).
3. Creer que "pasó mis pruebas" = "está demostrado".
4. Confundir correcto con eficiente.
5. Tomar Big O como tiempo exacto.
6. Ignorar precondiciones (binaria en array desordenado).
7. Optimizar demasiado pronto, sin evidencia.

## 6.9 Ejercicio integrador

Diseñá `indicePrimero(int[] valores, int objetivo)` que devuelva la primera posición donde aparece `objetivo`, o `-1`.

<details>
<summary>✅ Ver solución</summary>

**Contrato:**
- Entrada: un array de enteros y un objetivo.
- Precondición: ninguna obligatoria; si el array es `null` se avisa y se devuelve `-1`.
- Salida: el **menor** índice `i` con `valores[i] == objetivo`, o `-1` si no está.

```java
public class BuscarPrimero {
    static int indicePrimero(int[] valores, int objetivo) {
        if (valores == null) {
            System.out.println("Error: valores no puede ser null.");
            return -1;
        }
        for (int i = 0; i < valores.length; i++) {
            if (valores[i] == objetivo) {
                return i;   // el primero que aparece
            }
        }
        return -1;          // centinela: no está
    }

    public static void main(String[] args) {
        System.out.println(indicePrimero(new int[]{}, 5));            // -1 (vacío)
        System.out.println(indicePrimero(new int[]{5, 1, 2}, 5));     // 0  (primera posición)
        System.out.println(indicePrimero(new int[]{1, 2, 5}, 5));     // 2  (última)
        System.out.println(indicePrimero(new int[]{3, 5, 5, 5}, 5));  // 1  (duplicados: el primero)
        System.out.println(indicePrimero(new int[]{1, 2, 3}, 9));     // -1 (ausente)
    }
}
```

- **Invariante:** antes de cada vuelta con índice `i`, ningún elemento en las posiciones `0..i-1` es igual al objetivo. Por eso el primero que encontramos es el menor índice.
- **Complejidad:** tiempo `O(n)` (peor caso recorre todo), espacio `O(1)`.
- **¿Por qué no ordenar primero?** Porque ordenar **cambia las posiciones**: el índice que devolverías sería el del array ordenado, no el del original.
</details>

## 🧠 Preguntas escondidas — Lección 6

<details>
<summary>1. ¿Qué es una precondición y qué es una postcondición?</summary>

**Precondición**: lo que tiene que cumplirse **antes** de ejecutar (ej. array no vacío). **Postcondición**: lo que se garantiza **después** (ej. ningún elemento es mayor que el devuelto).
</details>

<details>
<summary>2. ¿Qué es un valor centinela y por qué no usar 0 para el máximo de un array vacío?</summary>

Un valor especial documentado que indica error o ausencia. `0` no sirve porque podría confundirse con un resultado real.
</details>

<details>
<summary>3. ¿Las pruebas demuestran que un algoritmo es correcto?</summary>

No. Dan **evidencia** en los casos probados. Para cubrir propiedades generales se razona (por ejemplo con invariantes).
</details>

<details>
<summary>4. ¿Qué complejidad tiene <code>3n² + 5n + 100</code>?</summary>

`O(n²)`: se queda el término dominante y se ignoran las constantes.
</details>

<details>
<summary>5. ¿Qué complejidad tienen dos bucles anidados que recorren el mismo array?</summary>

`O(n²)`.
</details>

<details>
<summary>6. ¿Cuál es la precondición de la búsqueda binaria y qué complejidad tiene?</summary>

El array tiene que estar **ordenado**. Complejidad `O(log n)` en tiempo, `O(1)` en espacio (versión iterativa).
</details>

<details>
<summary>7. Con 1.000.000 de elementos ordenados, ¿cuántos pasos aproximados necesita la búsqueda binaria en el peor caso?</summary>

Unos **20** (porque 2²⁰ ≈ 1.000.000). La lineal podría necesitar un millón.
</details>

<details>
<summary>8. ¿Mejor y peor caso de la búsqueda lineal?</summary>

Mejor: `O(1)` (está en la primera posición). Peor: `O(n)` (está al final o no está).
</details>

<details>
<summary>9. ¿Qué diferencia hay entre complejidad temporal y espacial?</summary>

Temporal: cómo crece la cantidad de operaciones. Espacial: cómo crece la memoria adicional usada.
</details>

<details>
<summary>10. ¿Por qué se calcula el medio como <code>izq + (der - izq) / 2</code>?</summary>

Para evitar el **desbordamiento** de `int` que podría producir `izq + der` con valores muy grandes.
</details>


---
---

# Lección 7 — Introducción y pilares de la POO

📎 Original: https://facundouferer.ar/cursos/java/06-introduccion-y-pilares-poo/

> 📘 Este tema está desarrollado con mucho más detalle en `01-POO-y-herencia.md`. Acá tenés lo esencial de la lección.

## 7.1 ¿Qué es la Programación Orientada a Objetos?

Es una **forma de pensar** el programa. En vez de tener **datos sueltos** y **funciones sueltas** que los modifican, armamos **objetos**: "cosas" que **guardan sus datos** (estado) y **saben hacer cosas** con ellos (comportamiento).

Analogía: en un restaurante sin POO, cualquier persona entra a la cocina y toca cualquier olla. Con POO, cada cocinero (objeto) es responsable de su estación, y para pedirle algo le mandás un **mensaje** (llamás un método): "haceme una milanesa". No te metés en su olla.

| Criterio | Programación estructurada | POO |
|---|---|---|
| Enfoque | Funciones y pasos | Objetos con responsabilidades |
| Datos | Compartidos por todos | Encapsulados en cada objeto |
| Acoplamiento | **Alto** (un cambio rompe cosas lejanas) | **Bajo** + **alta cohesión** |
| Mantenimiento | Difícil cuando crece | Escalable y reutilizable |

- **Acoplamiento**: cuánto dependen las partes entre sí. Queremos **poco**.
- **Cohesión**: cuánto "tienen que ver" entre sí las cosas dentro de una misma clase. Queremos **mucha**.

## 7.2 Los 4 pilares

### Pilar 1 — Abstracción: quedarte con lo esencial

Modelar **solo** lo que le importa a tu programa, dejando afuera los detalles irrelevantes.

```java
public class Vehiculo {
    // Para gestionar una flota, esto es lo esencial:
    private String patente;
    private String marca;
    private double velocidadActual;

    public void acelerar(double incremento) {
        this.velocidadActual += incremento;
    }
}
```

No modelamos "color del tapizado" porque a la flota no le importa.

### Pilar 2 — Encapsulamiento: proteger el estado

Los datos son **privados**; solo se modifican mediante métodos que **validan**.

```java
public class CuentaBancaria {
    private double saldo;   // nadie lo toca desde afuera

    public CuentaBancaria(double saldoInicial) {
        if (saldoInicial >= 0) this.saldo = saldoInicial;
    }

    public void depositar(double monto) {
        if (monto > 0) this.saldo += monto;   // regla de negocio
    }

    public double getSaldo() { return this.saldo; }
}
```

### Pilar 3 — Herencia: especializar

Una clase hija (**subclase**) recibe todo lo de una clase padre (**superclase**) y agrega o cambia lo suyo. Relación **"es un"**. Se usa `extends`.

```java
public class Animal {
    protected String nombre;
    public Animal(String nombre) { this.nombre = nombre; }
    public void hacerSonido() { System.out.println("Sonido indeterminado"); }
}

public class Perro extends Animal {
    public Perro(String nombre) { super(nombre); }   // llama al constructor del padre

    @Override
    public void hacerSonido() { System.out.println(nombre + " dice: ¡Guau!"); }
}
```

### Pilar 4 — Polimorfismo: un mensaje, muchas respuestas

Objetos de distintas subclases se tratan como si fueran del padre, y cada uno responde **a su manera**. La JVM elige al ejecutar qué versión correr (**despacho dinámico**).

```java
Animal[] animales = { new Perro("Firulais"), new Gato("Michi") };
for (Animal a : animales) {
    a.hacerSonido();   // "¡Guau!" y "¡Miau!": cada uno su versión
}
```

## 7.3 Ejercicio de la lección: `Celular`

Atributos privados `marca`, `modelo`, `porcentajeBateria` (0 a 100). `usarApp(int minutos)` consume 1% cada 5 minutos. `cargarBateria(int cantidad)` sin pasar de 100.

<details>
<summary>✅ Ver solución</summary>

```java
public class Celular {
    private String marca;
    private String modelo;
    private int porcentajeBateria;

    public Celular(String marca, String modelo, int bateriaInicial) {
        this.marca = marca;
        this.modelo = modelo;
        this.porcentajeBateria = Math.min(100, Math.max(0, bateriaInicial));   // la encierra entre 0 y 100
    }

    public void usarApp(int minutos) {
        int consumo = minutos / 5;
        this.porcentajeBateria = Math.max(0, this.porcentajeBateria - consumo);   // nunca negativa
        System.out.println("Usaste " + minutos + " min. Batería: " + porcentajeBateria + "%");
    }

    public void cargarBateria(int cantidad) {
        if (cantidad > 0) {
            this.porcentajeBateria = Math.min(100, this.porcentajeBateria + cantidad);   // nunca > 100
            System.out.println("Batería al: " + porcentajeBateria + "%");
        }
    }

    public int getPorcentajeBateria() { return porcentajeBateria; }
}
```

`Math.min` y `Math.max` son el truco para "encerrar" un valor dentro de un rango.
</details>

## 🧠 Preguntas escondidas — Lección 7

<details>
<summary>1. ¿Qué dos cosas junta un objeto?</summary>

**Estado** (datos/atributos) y **comportamiento** (métodos).
</details>

<details>
<summary>2. Nombrá los 4 pilares y explicá cada uno en una frase.</summary>

**Abstracción**: modelar solo lo esencial. **Encapsulamiento**: proteger los datos y exponer métodos controlados. **Herencia**: una clase hereda de otra ("es un"). **Polimorfismo**: un mismo mensaje produce respuestas distintas según el objeto real.
</details>

<details>
<summary>3. ¿Queremos alto o bajo acoplamiento? ¿Y cohesión?</summary>

**Bajo** acoplamiento y **alta** cohesión.
</details>

<details>
<summary>4. ¿Qué palabra clave implementa la herencia en Java?</summary>

`extends`.
</details>

<details>
<summary>5. ¿Cómo se llama el mecanismo por el cual la JVM elige en tiempo de ejecución qué versión de un método ejecutar?</summary>

**Despacho dinámico** de métodos.
</details>

<details>
<summary>6. ¿Qué devuelve <code>Math.min(100, Math.max(0, 150))</code>? ¿Y con <code>-20</code>?</summary>

`100` y `0`. Encierra el valor entre 0 y 100.
</details>

---
---

# Lección 8 — Clases, objetos y atributos

📎 Original: https://facundouferer.ar/cursos/java/07-fundamentos-poo-clases-y-objetos/

## 8.1 Clase vs. objeto: el plano y la casa

- **Clase** = el **plano** de una casa (o el molde de galletitas). Define qué tendrá y qué podrá hacer cada objeto. **No es** ningún objeto concreto.
- **Objeto** (o **instancia**) = la **casa construida** a partir del plano. Con un plano construís muchas casas, cada una con su color y su número de puerta.

Una clase tiene:
1. **Atributos** (campos) → el **estado**: lo que el objeto *tiene*.
2. **Métodos** → el **comportamiento**: lo que el objeto *hace*.

## 8.2 `new`: cómo se crea un objeto

```java
NombreClase variable = new NombreClase();
```

Qué pasa por dentro al ejecutar `new`:
1. Se **reserva memoria en el Heap** para todos los atributos.
2. Se ponen **valores por defecto**: números → `0`/`0.0`, `boolean` → `false`, objetos (`String`...) → `null`.
3. Se ejecuta el **constructor**.
4. `new` **devuelve la dirección** del objeto, que se guarda en la variable (que vive en el **Stack**).

```
   STACK                    HEAP
 ┌────────┐           ┌──────────────────┐
 │ p1  ─────────────▶ │ Persona          │
 └────────┘           │  nombre = "Laura"│
                      │  edad   = 28     │
                      └──────────────────┘
```

## 8.3 Ejemplo: la clase `Persona`

```java
public class Persona {
    // Atributos (estado)
    public String nombre;
    public int edad;
    public double estatura;

    // Métodos (comportamiento)
    public void saludar() {
        System.out.println("Hola, mi nombre es " + nombre + " y tengo " + edad + " años.");
    }

    public void cumplirAnios() {
        edad++;
        System.out.println("¡Feliz cumpleaños " + nombre + "! Ahora tenés " + edad + " años.");
    }
}
```

```java
public class MainPersona {
    public static void main(String[] args) {
        Persona p1 = new Persona();
        p1.nombre = "Laura";
        p1.edad = 28;

        Persona p2 = new Persona();   // objeto totalmente independiente
        p2.nombre = "Carlos";
        p2.edad = 34;

        p1.saludar();        // Hola, mi nombre es Laura y tengo 28 años.
        p2.saludar();        // Hola, mi nombre es Carlos y tengo 34 años.

        p1.cumplirAnios();   // solo cambia p1 (29)
        System.out.println("Edad de p2: " + p2.edad);   // 34
    }
}
```

> Nota: acá los atributos son `public` solo para aprender. En la próxima lección se vuelven `private` (encapsulamiento).

## 8.4 `this`: "yo, el objeto actual"

Dentro de un método, `this` es una referencia al **objeto que está ejecutando el método**.

**Uso principal:** desempatar cuando un parámetro se llama igual que un atributo (*sombreamiento* o *shadowing*):

```java
public class Estudiante {
    private String nombre;
    private double notaFinal;

    public void setDatos(String nombre, double notaFinal) {
        this.nombre = nombre;          // atributo = parámetro
        this.notaFinal = notaFinal;
    }

    public void mostrarFicha() {
        System.out.println("Estudiante: " + this.nombre + " | Nota: " + this.notaFinal);
    }
}
```

Otro uso: pasar el objeto actual como argumento a otro método (`registro.agregar(this)`).

## 8.5 Referencias: copiar la variable NO copia el objeto

```java
Persona p1 = new Persona();
p1.nombre = "Ana";

Persona p2 = p1;          // se copia la FLECHA, no el objeto
p2.nombre = "Ana María";

System.out.println(p1.nombre);   // "Ana María" — ¡es el mismo objeto!
```

Hay **un** objeto y **dos** variables apuntándolo. Solo `new` crea objetos nuevos.

## 8.6 Ejercicio de la lección: `CuentaBancaria`

Atributos `titular`, `numeroCuenta`, `saldo`. `depositar(monto)` si es positivo; `retirar(monto)` solo si hay fondos y el monto es válido; `mostrarEstado()`.

<details>
<summary>✅ Ver solución</summary>

```java
public class CuentaBancaria {
    public String titular;
    public String numeroCuenta;
    public double saldo;

    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Depósito de $" + monto + " en cuenta " + numeroCuenta);
        } else {
            System.out.println("Error: el monto debe ser mayor a cero.");
        }
    }

    public void retirar(double monto) {
        if (monto > 0 && monto <= this.saldo) {
            this.saldo -= monto;
            System.out.println("Retiro de $" + monto + ". Saldo: $" + this.saldo);
        } else {
            System.out.println("Error: fondos insuficientes o monto inválido.");
        }
    }

    public void mostrarEstado() {
        System.out.println("Titular: " + titular + " | Cta: " + numeroCuenta + " | Saldo: $" + saldo);
    }

    public static void main(String[] args) {
        CuentaBancaria c1 = new CuentaBancaria();
        c1.titular = "Mariana Pérez";
        c1.numeroCuenta = "001-987654";
        c1.saldo = 5000.0;

        c1.mostrarEstado();
        c1.depositar(1500.0);   // saldo 6500
        c1.retirar(2000.0);     // saldo 4500
        c1.retirar(10000.0);    // error: no alcanza
        c1.mostrarEstado();
    }
}
```
</details>

## 🧠 Preguntas escondidas — Lección 8

<details>
<summary>1. ¿Cuál es la diferencia entre clase y objeto?</summary>

La clase es el molde/plano (la definición). El objeto es una instancia concreta creada con `new` a partir de ese molde.
</details>

<details>
<summary>2. ¿Qué cuatro cosas hace <code>new</code>, en orden?</summary>

Reserva memoria en el Heap → pone valores por defecto → ejecuta el constructor → devuelve la referencia.
</details>

<details>
<summary>3. Recién creado con <code>new Persona()</code> (sin constructor propio), ¿cuánto valen <code>nombre</code>, <code>edad</code> y <code>estatura</code>?</summary>

`null`, `0` y `0.0`.
</details>

<details>
<summary>4. ¿Dónde vive el objeto y dónde la variable que lo referencia (en <code>main</code>)?</summary>

El objeto en el **Heap**; la variable local en el **Stack**.
</details>

<details>
<summary>5. ¿Qué es <code>this</code>?</summary>

Una referencia al objeto actual: el que está ejecutando el método.
</details>

<details>
<summary>6. ¿Qué imprime? <code>Persona a = new Persona(); a.edad = 5; Persona b = a; b.edad = 9; System.out.println(a.edad);</code></summary>

`9`. `a` y `b` apuntan al mismo objeto.
</details>

<details>
<summary>7. ¿Qué es el "sombreamiento" (shadowing)?</summary>

Cuando una variable local o parámetro tiene el mismo nombre que un atributo y lo "tapa". Se resuelve con `this.atributo`.
</details>

---
---

# Lección 9 — Constructores, modificadores de acceso y getters/setters

📎 Original: https://facundouferer.ar/cursos/java/07-constructores-y-encapsulamiento/

## 9.1 El problema: objetos "rotos"

```java
Persona p1 = new Persona();
p1.nombre = "Laura";
p1.edad = 28;
```

Entre la línea 1 y la 3 existe **una persona sin nombre y con edad 0**. Si alguien olvida una línea, ese objeto inválido circula por el programa y explota lejos, donde ya no se entiende por qué.

Dos herramientas lo resuelven:
- **Constructores** → el objeto **nace completo y válido**.
- **Encapsulamiento** → **nadie lo puede dejar inválido** después.

## 9.2 El constructor

Bloque especial que se ejecuta **automáticamente durante `new`**, y solo ahí. Reglas:
1. Se llama **igual que la clase**.
2. **No tiene tipo de retorno** (ni `void`).

```java
public class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }
}

Producto p = new Producto("Yerba", 3200);
```

### Las 5 etapas de `new` (el constructor es la 4ª)

1. Reserva en el Heap.
2. Valores por defecto (`0`, `false`, `null`).
3. Inicializadores de los campos (`int x = 5;`) y bloques `{ }`, en orden.
4. **Cuerpo del constructor** (tu código: validar, asignar).
5. Devuelve la referencia.

Si en la etapa 4 el constructor detecta datos inválidos, **los reemplaza por un valor seguro y avisa**. Así **ningún objeto sale con datos rotos**.

## 9.3 El constructor por defecto y su trampa

- Si no escribís constructores, Java regala uno vacío: `public Persona() { }`.
- Si escribís **uno propio**, el regalo **desaparece**.

```java
public class Persona {
    private String nombre;
    public Persona(String nombre) { this.nombre = nombre; }
}

new Persona();          // ❌ ERROR de compilación
new Persona("Laura");   // ✅
```

Es intencional: declaraste que una persona **necesita** nombre, y el compilador lo hace cumplir. **El constructor es un contrato.**

## 9.4 Sobrecarga de constructores y `this(...)`

Varios constructores con distintos parámetros. Para no repetir validaciones, se elige un **constructor canónico** con toda la lógica y los demás **delegan** con `this(...)`:

```java
public class Producto {
    private String nombre;
    private double precio;

    public Producto()               { this("Sin nombre", 0); }   // delega
    public Producto(String nombre)  { this(nombre, 0); }         // delega

    // CANÓNICO: única fuente de la validación
    public Producto(String nombre, double precio) {
        if (!setNombre(nombre)) {
            this.nombre = "Sin nombre";
            System.out.println("Nombre inválido, se usó \"Sin nombre\".");
        }
        if (!setPrecio(precio)) {
            this.precio = 0;
            System.out.println("Precio inválido, se usó 0.");
        }
    }

    // Setters que validan: true si aceptan, false si rechazan (sin tocar el atributo)
    public boolean setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) return false;
        this.nombre = nombre;
        return true;
    }

    public boolean setPrecio(double precio) {
        if (precio < 0) return false;
        this.precio = precio;
        return true;
    }
}
```

Reglas de `this(...)`: **primera sentencia** del constructor y **sin ciclos**.

## 9.5 Encapsulamiento de verdad

> **El objeto es dueño de su estado y el único responsable de mantenerlo consistente.**

No es "poner todo `private` y generar getters/setters con el IDE". Es que **las reglas vivan dentro del objeto**.

- Con `public double precio;` → cualquiera hace `p.precio = -500;`. Cuando aparece el error, el culpable puede estar **en cualquier parte** del proyecto.
- Con `private` + `setPrecio` que valida → el valor inválido se **rechaza en la línea exacta** que lo intentó.

## 9.6 Los 4 modificadores de acceso

| Modificador | Misma clase | Mismo paquete | Subclase en otro paquete | Cualquiera |
|---|:---:|:---:|:---:|:---:|
| `private` | ✅ | ❌ | ❌ | ❌ |
| *(sin modificador)* "package-private" | ✅ | ✅ | ❌ | ❌ |
| `protected` | ✅ | ✅ | ✅ | ❌ |
| `public` | ✅ | ✅ | ✅ | ✅ |

**Regla:** atributos **siempre `private`**; métodos `public` solo si son parte del "contrato" de la clase. Abrir después es fácil; cerrar algo ya publicado rompe a todos.

## 9.7 Getters y setters bien hechos

Un getter/setter que no hace nada más que leer/escribir es **un campo público disfrazado**:

```java
public void setPrecio(double precio) { this.precio = precio; }   // no protege nada
```

Valen la pena cuando **validan, transforman o directamente no existen**. Ejemplo: una cuenta **no** debería tener `setSaldo`; debería tener operaciones del negocio:

```java
public class CuentaBancaria {
    private final String titular;   // final: no cambia después del constructor
    private double saldo;

    public CuentaBancaria(String titular, double saldoInicial) {
        if (titular == null || titular.isBlank()) titular = "Cuenta sin titular";
        if (saldoInicial < 0) saldoInicial = 0;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public double getSaldo() { return saldo; }   // leer: sí

    public boolean depositar(double monto) {     // en vez de setSaldo
        if (monto <= 0) return false;
        saldo += monto;
        return true;
    }

    public boolean retirar(double monto) {
        if (monto <= 0 || monto > saldo) return false;
        saldo -= monto;
        return true;
    }
}
```

```java
cuenta.setSaldo(cuenta.getSaldo() - 5000);   // ❓ ¿se validó algo? No se entiende la intención
cuenta.retirar(5000);                         // ✅ clara y con la regla aplicada
```

> **Los métodos deberían nombrar operaciones del negocio, no movimientos de datos.**

## 9.8 Fuga de referencia

```java
public class Curso {
    private final String[] alumnos = new String[30];
    private int cantidad = 0;

    public String[] getAlumnos() {
        return alumnos;   // ⚠️ entrega la flecha al array interno
    }
}

c.getAlumnos()[0] = "Intruso";   // modificó el interior del Curso desde afuera
```

`private` protege la **variable**, no el **objeto** al que apunta. Soluciones:

```java
// 1. Copia defensiva
public String[] getAlumnos() {
    return java.util.Arrays.copyOf(alumnos, cantidad);
}

// 2. (Mejor) No exponer el array: ofrecer operaciones
public boolean inscribir(String alumno) {
    if (alumno == null || alumno.isBlank() || cantidad == alumnos.length) return false;
    alumnos[cantidad] = alumno;
    cantidad++;
    return true;
}
public int cantidadInscriptos() { return cantidad; }
```

Lo mismo al **recibir** un array en el constructor: copialo al entrar (`Arrays.copyOf`).

## 9.9 Inmutabilidad: lo que no cambia, no se rompe

Un objeto **inmutable** no cambia nunca después de nacer: no puede quedar inconsistente y se puede compartir sin miedo.

```java
public final class Coordenada {            // final: nadie hereda y rompe las reglas
    private final double latitud;          // final: se asignan solo en el constructor
    private final double longitud;

    public Coordenada(double latitud, double longitud) {
        if (latitud < -90 || latitud > 90) latitud = 0;
        if (longitud < -180 || longitud > 180) longitud = 0;
        this.latitud = latitud;
        this.longitud = longitud;
    }

    public double getLatitud() { return latitud; }
    public double getLongitud() { return longitud; }

    // Para "modificar", devuelve una coordenada NUEVA
    public Coordenada desplazar(double dLat, double dLon) {
        return new Coordenada(latitud + dLat, longitud + dLon);
    }
}
```

Desde Java 16 existe el **`record`**, que genera constructor, getters, `equals`, `hashCode` y `toString` solo:

```java
public record Punto(double x, double y) { }
// Punto p = new Punto(1, 2);  p.x() → 1.0
```

## 9.10 Errores frecuentes

| Error | Qué pasa | Arreglo |
|---|---|---|
| `public void Producto(...)` | Es un método común, no un constructor | Sacar el `void` |
| `nombre = nombre;` | El atributo queda en `null` | `this.nombre = nombre;` |
| Llamar métodos sobrescribibles desde el constructor | La subclase corre con campos sin inicializar | Llamar solo métodos `private` o `final` |
| Validar en el setter pero no en el constructor | El objeto puede nacer inválido | El constructor delega en el setter |
| Getters y setters para todo, por reflejo | Encapsulamiento de mentira | Exponer solo lo necesario |

## 9.11 Ejercicio de la lección: `Estudiante`

`nombre` (no cambia nunca) y `promedio` (0 a 10). Constructor canónico que valida; constructor de conveniencia solo con nombre (promedio 0) **sin duplicar validación**; `setPromedio` que devuelve `boolean`; `aprobo()` si promedio ≥ 6.

<details>
<summary>✅ Ver solución</summary>

```java
public class Estudiante {
    private final String nombre;
    private double promedio;

    public Estudiante(String nombre) {
        this(nombre, 0.0);   // delega, no duplica
    }

    public Estudiante(String nombre, double promedio) {
        if (nombre == null || nombre.isBlank()) {
            System.out.println("Nombre inválido, se usó \"Sin nombre\".");
            nombre = "Sin nombre";
        }
        this.nombre = nombre;
        if (!setPromedio(promedio)) {
            this.promedio = 0.0;
            System.out.println("Promedio inválido, se usó 0.0.");
        }
    }

    public String getNombre() { return nombre; }
    public double getPromedio() { return promedio; }

    public boolean setPromedio(double promedio) {
        if (promedio < 0.0 || promedio > 10.0) return false;   // la regla vive UNA vez
        this.promedio = promedio;
        return true;
    }

    public boolean aprobo() { return promedio >= 6.0; }

    @Override
    public String toString() {
        return nombre + " — promedio " + promedio + (aprobo() ? " (aprobado)" : " (desaprobado)");
    }

    public static void main(String[] args) {
        Estudiante e1 = new Estudiante("Laura Giménez", 8.4);
        System.out.println(e1);                                   // aprobado
        Estudiante e2 = new Estudiante("Carlos Ruiz");
        System.out.println("¿Aceptó 7.2? " + e2.setPromedio(7.2));   // true
        System.out.println("¿Aceptó 15? " + e2.setPromedio(15.0));   // false, sigue en 7.2
        System.out.println(e2);
        System.out.println(new Estudiante("", 5.0));              // Sin nombre — promedio 5.0
    }
}
```

La regla del rango 0–10 está escrita **una sola vez** (en `setPromedio`). Si cambia, se cambia en un solo lugar.
</details>

## 🧠 Preguntas escondidas — Lección 9

<details>
<summary>1. ¿Cuáles son las dos reglas sintácticas de un constructor?</summary>

Se llama igual que la clase y no tiene tipo de retorno.
</details>

<details>
<summary>2. ¿En qué etapa de <code>new</code> se ejecuta el constructor?</summary>

En la 4ª (después de reservar memoria, poner valores por defecto e inicializadores).
</details>

<details>
<summary>3. ¿Por qué deja de compilar <code>new Persona()</code> cuando escribís <code>Persona(String nombre)</code>?</summary>

Porque Java solo regala el constructor vacío si no escribiste ninguno. Al escribir uno propio, desaparece.
</details>

<details>
<summary>4. ¿Qué es un constructor canónico y qué ventaja da?</summary>

El constructor principal que concentra toda la validación. Los demás delegan en él con `this(...)`, así la regla se escribe una sola vez.
</details>

<details>
<summary>5. ¿Desde dónde se puede acceder a un miembro <code>protected</code>?</summary>

Desde la misma clase, desde clases del mismo paquete y desde subclases (aunque estén en otro paquete).
</details>

<details>
<summary>6. ¿Por qué un getter que devuelve un array interno rompe el encapsulamiento?</summary>

Porque entrega la referencia al array real; quien la recibe puede modificar su contenido. Hay que devolver una copia o no exponerlo.
</details>

<details>
<summary>7. ¿Qué significa <code>final</code> en un atributo?</summary>

Que se asigna una sola vez (en la declaración o en el constructor) y no cambia más.
</details>

<details>
<summary>8. ¿Qué es un objeto inmutable y qué ventajas tiene?</summary>

Un objeto que no cambia después de crearse. No puede quedar inconsistente, no necesita setters y se puede compartir (incluso entre hilos) sin riesgo.
</details>

<details>
<summary>9. ¿Por qué es mejor <code>retirar(monto)</code> que <code>setSaldo(...)</code>?</summary>

Porque expresa la operación del negocio y aplica la regla (no retirar más de lo que hay). Con `setSaldo` cualquiera pone cualquier valor.
</details>

<details>
<summary>10. ¿Qué pasa si escribís <code>public void Producto(String n) {...}</code>?</summary>

No es un constructor: es un método común llamado `Producto`. No se ejecuta al hacer `new` y Java no avisa.
</details>


---
---

# Lección 10 — Arrays de objetos

📎 Original: https://facundouferer.ar/cursos/java/09-arrays-de-objetos/

## 10.1 Juntar arrays + clases

Si tenés 500 personas, no vas a declarar `p1`, `p2`, ..., `p500`. Usás un array, igual que con números. Pero hay un detalle que cambia todo:

> 🔑 **Un array de objetos NO guarda objetos: guarda referencias (flechas) a objetos.**

```
 int[] edades = {28, 35, 41};        → [ 28 ][ 35 ][ 41 ]          (el valor está ADENTRO)

 Persona[] personas = {...};         → [ref][ref][ref]
                                         │    │    └──▶ Persona "Ana", 41
                                         │    └───────▶ Persona "Carlos", 35
                                         └────────────▶ Persona "Laura", 28
```

De ahí salen tres reglas:
1. **Crear el array no crea los objetos.** Son dos pasos.
2. **Copiar una casilla copia la flecha, no el objeto.**
3. **Una casilla puede no apuntar a nada (`null`).**

## 10.2 Los dos pasos de la creación

```java
Persona[] personas = new Persona[3];          // paso 1: 3 casillas... en null
System.out.println(personas.length);          // 3
System.out.println(personas[0]);              // null
// personas[0].getNombre();                   // 💥 NullPointerException
```

Es como **comprar 3 sobres** (el array) sin **escribir las cartas** (los objetos).

Tres formas de llenarlo:

```java
// A) Literal
Persona[] personas = {
    new Persona("Laura", 28),
    new Persona("Carlos", 35),
    new Persona("Ana", 41)
};

// B) Casilla por casilla
Persona[] equipo = new Persona[3];
equipo[0] = new Persona("Laura", 28);
equipo[1] = new Persona("Carlos", 35);
equipo[2] = new Persona("Ana", 41);

// C) En un bucle (el caso real)
String[] nombres = {"Laura", "Carlos", "Ana"};
int[] edades = {28, 35, 41};
Persona[] plantel = new Persona[nombres.length];
for (int i = 0; i < plantel.length; i++) {
    plantel[i] = new Persona(nombres[i], edades[i]);   // el constructor valida cada uno
}
```

La clase `Persona` usada en esta lección:

```java
public class Persona {
    private final String nombre;
    private final int edad;

    public Persona(String nombre, int edad) {
        if (nombre == null || nombre.isBlank()) nombre = "Sin nombre";
        if (edad < 0 || edad > 130) edad = 0;
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }

    @Override
    public String toString() { return nombre + " (" + edad + ")"; }
}
```

## 10.3 Defenderse del `null`

```java
Persona[] personas = new Persona[5];
personas[0] = new Persona("Laura", 28);
personas[1] = new Persona("Carlos", 35);
for (Persona p : personas) {
    System.out.println(p.getNombre());   // 💥 en la 3ª vuelta: casilla null
}
```

Defensas, de mejor a peor:
1. **No tener casillas de más**: creá el array del tamaño exacto.
2. **Verificar antes de usar**: `if (p != null) { ... }`.
3. **Fallar temprano** si nunca debería ser null: `Objects.requireNonNull(p, "mensaje")`.

## 10.4 Recorrer y mostrar: `toString()`

```java
System.out.println(java.util.Arrays.toString(personas));
// Sin toString propio:  [Persona@1b6d3586, Persona@4554617c, ...]  ← inútil
// Con toString propio:  [Laura (28), Carlos (35), Ana (41)]
```

> **Escribí `toString()` en toda clase que vayas a meter en un array.** Tres líneas que te ahorran horas.

## 10.5 Buscar

Con objetos buscás "el objeto cuyo atributo cumple algo". Siempre es un recorrido:

```java
public static Persona buscarPorNombre(Persona[] personas, String nombre) {
    for (Persona p : personas) {
        if (p != null && p.getNombre().equalsIgnoreCase(nombre)) {   // null primero
            return p;
        }
    }
    return null;   // no está
}

Persona encontrada = buscarPorNombre(personas, "Ana");
if (encontrada != null) {
    System.out.println("Encontrada: " + encontrada);
} else {
    System.out.println("No está");
}
```

Tres decisiones clave:
- `equalsIgnoreCase`, **nunca `==`**, para comparar textos.
- `p != null` **antes** de `p.getNombre()` (el orden importa: `&&` corta si lo primero es falso).
- Si devolvés `null`, **quien llama tiene que chequearlo**.

## 10.6 Ordenar a mano (ordenamiento por selección)

`Arrays.sort(personas)` **no sabe** cómo comparar personas (¿por nombre? ¿por edad?). Por ahora se ordena a mano. **Selección**: en cada vuelta buscás el menor del resto y lo traés al frente.

```java
public static void ordenarPorEdad(Persona[] personas) {
    for (int i = 0; i < personas.length - 1; i++) {
        int indiceMenor = i;
        for (int j = i + 1; j < personas.length; j++) {
            if (personas[j].getEdad() < personas[indiceMenor].getEdad()) {
                indiceMenor = j;
            }
        }
        if (indiceMenor != i) {                     // intercambio de FLECHAS
            Persona temporal = personas[i];
            personas[i] = personas[indiceMenor];
            personas[indiceMenor] = temporal;
        }
    }
}
```

Se intercambian **referencias**, no se copian objetos. Y si hay un `null` en el array, explota.

## 10.7 Aliasing: dos casillas, un objeto

```java
equipo[2] = equipo[0];                       // [0] y [2] apuntan al MISMO objeto
System.out.println(equipo[0] == equipo[2]);  // true

Persona[] copia = java.util.Arrays.copyOf(equipo, equipo.length);
System.out.println(copia == equipo);         // false (dos arrays)
System.out.println(copia[0] == equipo[0]);   // true  (mismos objetos) → copia SUPERFICIAL
```

**Copia profunda** (objetos nuevos):

```java
Persona[] profunda = new Persona[equipo.length];
for (int i = 0; i < equipo.length; i++) {
    profunda[i] = new Persona(equipo[i].getNombre(), equipo[i].getEdad());
}
```

> Si la clase es **inmutable** (atributos `final`, sin setters), compartir referencias no hace daño.

## 10.8 Capacidad vs. cantidad

Casi nunca sabés cuántos objetos vas a tener. Solución: reservar de más y **llevar la cuenta**.

- **Capacidad** = `datos.length` (casillas reservadas).
- **Cantidad** = cuántas están realmente ocupadas.

```
 [Laura][Carlos][Ana][null][null][null]
  └──── cantidad = 3 ───┘
  └────────────── length = 6 ─────────────┘
```

> 🔑 **Recorré hasta `cantidad`, nunca hasta `length`.**

```java
import java.util.Arrays;

public class Registro {
    private Persona[] datos = new Persona[6];
    private int cantidad = 0;

    public void agregar(Persona p) {
        if (cantidad == datos.length) {
            datos = Arrays.copyOf(datos, datos.length * 2);   // se llenó: duplicar
        }
        datos[cantidad] = p;
        cantidad++;
    }

    public boolean eliminar(int indice) {
        if (indice < 0 || indice >= cantidad) return false;
        for (int i = indice; i < cantidad - 1; i++) {
            datos[i] = datos[i + 1];          // correr todo a la izquierda
        }
        datos[cantidad - 1] = null;           // liberar la referencia sobrante
        cantidad--;
        return true;
    }

    public void listar() {
        for (int i = 0; i < cantidad; i++) System.out.println(datos[i]);
    }
}
```

`datos[cantidad - 1] = null` evita una pequeña fuga de memoria (el recolector no podría liberar ese objeto). Esta clase es, en miniatura, una **lista dinámica** (base del futuro TAD Lista).

## 10.9 Array de objetos como atributo: copia defensiva

```java
public Curso(String nombre, Persona[] alumnos) {
    this.nombre = nombre;
    this.alumnos = Arrays.copyOf(alumnos, alumnos.length);   // copia al ENTRAR
}

public Persona[] getAlumnos() {
    return Arrays.copyOf(alumnos, alumnos.length);           // copia al SALIR
}
```

Sin esas copias, quien te pasó el array (o quien lo recibe del getter) puede modificar el interior de tu `Curso`.

## 10.10 Ejercicios de la lección

**1. Estadísticas en un recorrido:** más joven, más grande y promedio de edad.

<details>
<summary>✅ Ver solución</summary>

```java
public static void informe(Persona[] personas) {
    if (personas == null || personas.length == 0) {
        System.out.println("No hay personas");
        return;
    }
    Persona masJoven = personas[0];    // arrancar con el primero
    Persona masGrande = personas[0];
    long suma = 0;
    for (Persona p : personas) {
        if (p.getEdad() < masJoven.getEdad()) masJoven = p;
        if (p.getEdad() > masGrande.getEdad()) masGrande = p;
        suma += p.getEdad();
    }
    System.out.println("Más joven: " + masJoven);
    System.out.println("Más grande: " + masGrande);
    System.out.println("Promedio: %.1f".formatted((double) suma / personas.length));
}
```

`masJoven` guarda **la persona entera** (la referencia), no solo su edad.
</details>

**2. Filtrar en un array nuevo sin casillas sobrantes:**

<details>
<summary>✅ Ver solución</summary>

```java
public static Persona[] mayoresDe(Persona[] personas, int edadMinima) {
    Persona[] resultado = new Persona[personas.length];   // 1. reservar de más
    int cantidad = 0;
    for (Persona p : personas) {                          // 2. contar
        if (p != null && p.getEdad() >= edadMinima) {
            resultado[cantidad] = p;
            cantidad++;
        }
    }
    return Arrays.copyOf(resultado, cantidad);            // 3. recortar
}
```

Patrón: **reservar de más → contar → recortar**.
</details>

**3. Ordenar por edad descendente** (sin `Arrays.sort`): igual que `ordenarPorEdad` pero buscando el **mayor** (`>` en lugar de `<`).

**4. Agenda con capacidad dinámica:** `agregar`, `buscar(nombre)`, `eliminar(indice)`, `listar()` → misma estructura que `Registro` de 10.8, devolviendo en `listar()` una copia recortada: `Arrays.copyOf(contactos, cantidad)`.

## 🧠 Preguntas escondidas — Lección 10

<details>
<summary>1. ¿Cuántos objetos <code>Persona</code> crea <code>new Persona[10]</code>?</summary>

**Cero.** Crea 10 casillas en `null`.
</details>

<details>
<summary>2. ¿Qué imprime <code>System.out.println(personas)</code> vs. <code>Arrays.toString(personas)</code> sin <code>toString()</code> propio?</summary>

El primero imprime la dirección del array (`[LPersona;@...`). El segundo imprime cada elemento como `Persona@hash`. Hay que sobrescribir `toString()` en `Persona` para ver datos útiles.
</details>

<details>
<summary>3. ¿Por qué en <code>if (p != null && p.getNombre()...)</code> importa el orden?</summary>

Porque `&&` evalúa de izquierda a derecha y corta si lo primero es falso. Si `p` es `null`, nunca se ejecuta `p.getNombre()`, que explotaría.
</details>

<details>
<summary>4. ¿Por qué no se puede usar directamente <code>Arrays.sort(personas)</code>?</summary>

Porque `Persona` no sabe compararse (¿por nombre, por edad?). Compila, pero falla en ejecución. Hay que definir el criterio (por ahora, ordenando a mano).
</details>

<details>
<summary>5. Después de <code>a[2] = a[0]; a[2].cumplirAnios();</code>, ¿cambió <code>a[0]</code>?</summary>

Sí: `a[0]` y `a[2]` apuntan al mismo objeto (aliasing).
</details>

<details>
<summary>6. ¿Qué diferencia hay entre capacidad y cantidad?</summary>

Capacidad = `length` del array (casillas reservadas). Cantidad = casillas realmente ocupadas. Se recorre hasta la cantidad.
</details>

<details>
<summary>7. ¿Qué es una copia superficial y qué una profunda?</summary>

Superficial: nuevo array con las **mismas referencias** (objetos compartidos). Profunda: nuevo array con **objetos nuevos** copiados uno por uno.
</details>

<details>
<summary>8. ¿Para qué sirve <code>datos[cantidad - 1] = null</code> al eliminar?</summary>

Para soltar la referencia sobrante y que el recolector de basura pueda liberar ese objeto (evita una fuga de memoria).
</details>

<details>
<summary>9. ¿Cuáles son los 3 pasos del patrón de filtrado con arrays?</summary>

Reservar de más, contar (llenar solo los que cumplen) y recortar con `Arrays.copyOf(resultado, cantidad)`.
</details>

---
---

# Lección 11 — Herencia, polimorfismo y sobrecarga

📎 Original: https://facundouferer.ar/cursos/java/08-herencia-polimorfismo-y-sobrecarga/

> 📘 Desarrollado a fondo, con diagramas y 3 ejercicios, en `01-POO-y-herencia.md` (secciones 10, 11 y 12).

## 11.1 Herencia con `extends`

`Auto`, `Moto` y `Camion` tienen marca, arrancan y frenan. En vez de copiar eso tres veces, se pone en un padre `Vehiculo` y las hijas lo heredan:

```java
public class Vehiculo {
    protected String marca;
    public Vehiculo(String marca) { this.marca = marca; }
    public void arrancar() { System.out.println("El vehículo arranca."); }
    public void frenar()   { System.out.println("El vehículo frena."); }
}

public class Auto extends Vehiculo {
    public Auto(String marca) { super(marca); }

    @Override
    public void arrancar() { System.out.println("Auto " + marca + " arrancando con botón."); }

    public void abrirBaul() { System.out.println("Baúl abierto."); }
}
```

`Auto` no declara `marca` ni `frenar()`, pero los **tiene**: los heredó.

### La prueba del "ES UN"

- Un `Auto` **es un** `Vehiculo` ✅ → herencia.
- Un `Auto` **es un** `Motor` ❌ → un auto **tiene un** motor → **composición**.

Java tiene **herencia simple**: `extends` de **una sola** clase. Para combinar capacidades: interfaces (lección 12).

## 11.2 `super` y la cadena de constructores

Al hacer `new Auto("Toyota")` se ejecuta **toda la cadena**: las llamadas **suben** (`Auto` → `Vehiculo` → `Object`) y los cuerpos se ejecutan **bajando** (`Object` primero, `Auto` último). Así la hija siempre trabaja sobre una parte heredada ya lista.

Reglas:
1. `super(...)` va en la **primera línea** del constructor.
2. Si no lo escribís, Java inserta `super()` sin argumentos.
3. Si el padre **no tiene** constructor sin argumentos → **error de compilación** (el error más frecuente del tema).

```java
public class Auto extends Vehiculo {
    public Auto() {
        // ❌ Java pone super() y Vehiculo() no existe
    }
}
// Arreglo: public Auto() { super("Sin marca"); }
```

`super.metodo()` llama a la versión del padre, para **extender** en vez de reemplazar:

```java
@Override
public void arrancar() {
    super.arrancar();                                  // lo que hace todo vehículo
    System.out.println("...y activa el arranque sin llave.");
}
```

## 11.3 Sobrescritura y `@Override`

Sobrescribir = redefinir en la hija un método del padre con la **misma firma**. **Escribí siempre `@Override`**: si te equivocás de nombre o parámetros, el compilador te avisa en vez de crear un método nuevo en silencio.

| Al sobrescribir | Regla |
|---|---|
| Nombre y parámetros | Idénticos |
| Tipo de retorno | Igual o un subtipo |
| Visibilidad | Igual o **más abierta** |
| `private`, `static`, `final` | No se sobrescriben |

## 11.4 Sobrecarga vs. sobrescritura

| | Sobrecarga | Sobrescritura |
|---|---|---|
| Dónde | Misma clase | Padre/hija |
| Firma | Mismo nombre, **parámetros distintos** | **Misma** firma |
| Quién decide | **Compilador** (tipos de los argumentos) | **JVM** (objeto real, al ejecutar) |

```java
public class Consola {
    public void imprimir(String texto) { ... }
    public void imprimir(int numero) { ... }
    public void imprimir(String texto, int veces) { ... }
}
```

El tipo de retorno **no cuenta** para la sobrecarga.

## 11.5 Polimorfismo y despacho dinámico

```java
Vehiculo v = new Auto("Toyota");
v.arrancar();   // "Auto Toyota arrancando con botón."
```

> 🔑 El tipo de la **variable** decide qué podés **llamar** (compilador). El tipo del **objeto** decide qué se **ejecuta** (JVM).

Para qué sirve: código que no sabe con qué subclase trabaja:

```java
public class Taller {
    public void revisar(Vehiculo[] flota) {
        for (Vehiculo v : flota) {
            v.arrancar();   // cada uno su versión
            v.frenar();
        }
    }
}
```

Agregás `Bicicleta extends Vehiculo` y `Taller` funciona **sin tocarlo**. Sin polimorfismo, tendrías una cadena eterna de `if (v instanceof ...)`.

### Casteo e `instanceof`

```java
Vehiculo v = new Auto("Toyota");
// v.abrirBaul();              // ❌ Vehiculo no declara abrirBaul
if (v instanceof Auto auto) {  // pattern matching (Java 16+)
    auto.abrirBaul();          // ✅
}
```

Castear sin comprobar → `ClassCastException`. Si casteás mucho, ese método probablemente debería estar en el padre.

## 11.6 Cuándo NO heredar: composición

La herencia es la relación **más fuerte**: la hija queda atada al padre. Regla de la industria: **preferí composición**.

```java
public class Auto {
    private final Motor motor;               // Auto TIENE UN Motor
    public Auto(Motor motor) { this.motor = motor; }
    public void arrancar() { motor.encender(); }   // delega
}
```

`final` en la clase (`public final class X`) impide heredar; en un método, impide sobrescribirlo.

## 11.7 Todo hereda de `Object`

Toda clase hereda de `Object` → trae `toString()`, `equals()`, `hashCode()`. Sin sobrescribir `toString()`, imprimir un objeto da `Auto@1b6d3586`.

```java
@Override
public String toString() { return "Auto{marca='" + marca + "'}"; }
```

## 11.8 Errores frecuentes

| Error | Arreglo |
|---|---|
| Sobrescribir cambiando parámetros (método fantasma) | `@Override` siempre |
| Hija sin `super(...)` cuando el padre no tiene constructor vacío | `super(args)` en la 1ª línea |
| Llamar métodos sobrescribibles desde el constructor del padre | Solo métodos `private`/`final` |
| Castear sin `instanceof` | `if (v instanceof Auto a)` |
| Heredar sin "es un" | Composición |
| Confundir sobrecarga con sobrescritura | Ver tabla 11.4 |

## 11.9 Ejercicio de la lección: nómina de empleados

`Empleado` (nombre, sueldoBase, `calcularSalario()`), `Gerente` (+ bono), `Vendedor` (+ 8% de ventas). Un `Empleado[]` recorrido **una vez**, sin `instanceof` ni casteos.

<details>
<summary>✅ Ver solución</summary>

```java
public class Empleado {
    private final String nombre;
    private final double sueldoBase;

    public Empleado(String nombre, double sueldoBase) {
        if (nombre == null || nombre.isBlank()) nombre = "Sin nombre";
        if (sueldoBase < 0) sueldoBase = 0;
        this.nombre = nombre;
        this.sueldoBase = sueldoBase;
    }

    public String getNombre() { return nombre; }
    public double calcularSalario() { return sueldoBase; }

    @Override
    public String toString() { return getClass().getSimpleName() + " " + nombre; }
}

public class Gerente extends Empleado {
    private final double bono;
    public Gerente(String nombre, double sueldoBase, double bono) {
        super(nombre, sueldoBase);
        this.bono = bono < 0 ? 0 : bono;
    }
    @Override
    public double calcularSalario() { return super.calcularSalario() + bono; }
}

public class Vendedor extends Empleado {
    private static final double COMISION = 0.08;
    private final double ventasDelMes;
    public Vendedor(String nombre, double sueldoBase, double ventasDelMes) {
        super(nombre, sueldoBase);
        this.ventasDelMes = ventasDelMes < 0 ? 0 : ventasDelMes;
    }
    @Override
    public double calcularSalario() { return super.calcularSalario() + ventasDelMes * COMISION; }
}

public class MainNomina {
    public static void main(String[] args) {
        Empleado[] nomina = {
            new Empleado("Ana Torres", 800000),
            new Gerente("Luis Paz", 1500000, 400000),
            new Vendedor("Sofía Ríos", 700000, 2500000)
        };
        double total = 0;
        for (Empleado e : nomina) {               // sin instanceof ni casteos
            double salario = e.calcularSalario();
            total += salario;
            System.out.printf("%-22s $ %,.2f%n", e, salario);
        }
        System.out.printf("%-22s $ %,.2f%n", "TOTAL", total);
    }
}
```

`getClass().getSimpleName()` devuelve el nombre de la clase real del objeto ("Gerente", "Vendedor"...).
</details>

## 🧠 Preguntas escondidas — Lección 11

<details>
<summary>1. ¿Qué pregunta te hacés antes de escribir <code>extends</code>?</summary>

"¿Un X **es un** Y?". Si suena raro, no es herencia.
</details>

<details>
<summary>2. ¿En qué orden se ejecutan los cuerpos de los constructores en <code>new Auto()</code>?</summary>

De arriba hacia abajo: `Object` → `Vehiculo` → `Auto`.
</details>

<details>
<summary>3. ¿Qué inserta Java si no escribís <code>super(...)</code>?</summary>

`super()` sin argumentos, como primera línea.
</details>

<details>
<summary>4. ¿Se puede sobrescribir un método <code>public</code> haciéndolo <code>protected</code>?</summary>

No. La visibilidad solo puede quedar igual o abrirse más.
</details>

<details>
<summary>5. ¿Qué decide el tipo de la variable y qué el tipo del objeto?</summary>

La variable decide qué métodos se pueden **llamar** (compilador). El objeto decide qué código se **ejecuta** (JVM).
</details>

<details>
<summary>6. ¿Sobrecarga o sobrescritura se resuelve en tiempo de ejecución?</summary>

La **sobrescritura**.
</details>

<details>
<summary>7. ¿Por qué "preferir composición antes que herencia"?</summary>

Porque la herencia ata fuertemente a la hija con el padre (cualquier cambio arriba puede romperla). La composición permite cambiar o reemplazar la parte sin tocar al todo.
</details>

<details>
<summary>8. ¿Qué imprime <code>System.out.println(obj)</code> si la clase no sobrescribe <code>toString()</code>?</summary>

Algo como `NombreClase@1b6d3586` (nombre de la clase + código hash).
</details>

<details>
<summary>9. ¿Qué hace <code>final</code> en una clase? ¿Y en un método?</summary>

Clase `final`: nadie puede heredarla. Método `final`: no se puede sobrescribir.
</details>

---
---

# Lección 12 — Clases abstractas, interfaces y organización del código

📎 Original: https://facundouferer.ar/cursos/java/09-clases-abstractas-interfaces-y-modelado/

## 12.1 El problema

Con `Vehiculo` se puede hacer `new Vehiculo("Ford")`, pero un "vehículo genérico" no existe: es un **concepto**. Y `Vehiculo.arrancar()` tuvo que inventar un texto que nadie usa. Dos herramientas:

- **Clase abstracta**: un **molde incompleto**. Trae estado y código, y deja **huecos** obligatorios para las hijas.
- **Interfaz**: un **contrato puro**. Dice **qué** hay que saber hacer, no **cómo**.

## 12.2 Clases abstractas

```java
public abstract class Figura {
    protected final String nombre;

    protected Figura(String nombre) { this.nombre = nombre; }   // tiene constructor

    public abstract double calcularArea();        // sin cuerpo: obligatorio para las hijas
    public abstract double calcularPerimetro();

    public void describir() {                      // concreto: se hereda tal cual
        System.out.printf("%s → área %.2f, perímetro %.2f%n",
                nombre, calcularArea(), calcularPerimetro());
    }
}

public class Circulo extends Figura {
    private final double radio;
    public Circulo(double radio) {
        super("Círculo");
        this.radio = radio <= 0 ? 1 : radio;
    }
    @Override public double calcularArea()      { return Math.PI * radio * radio; }
    @Override public double calcularPerimetro() { return 2 * Math.PI * radio; }
}

public class Rectangulo extends Figura {
    private final double base, altura;
    public Rectangulo(double base, double altura) {
        super("Rectángulo");
        this.base = base;
        this.altura = altura;
    }
    @Override public double calcularArea()      { return base * altura; }
    @Override public double calcularPerimetro() { return 2 * (base + altura); }
}
```

```java
// Figura f = new Figura("x");   // ❌ "Figura is abstract; cannot be instantiated"
Figura[] figuras = { new Circulo(3), new Rectangulo(4, 5) };
for (Figura f : figuras) f.describir();
```

- `describir()` llama a métodos **que todavía no existen**: el padre escribe el algoritmo general y las hijas completan los pasos (esto se llama patrón **Template Method**).
- Si una hija no implementa todos los abstractos, también tiene que ser `abstract`.

## 12.3 Interfaces

```java
public interface Pagable {
    boolean pagar(double monto);   // public abstract por defecto
    boolean estaDisponible();
}

public class TarjetaCredito implements Pagable {
    private final String numero;
    private double limiteDisponible;

    public TarjetaCredito(String numero, double limiteDisponible) {
        this.numero = numero;
        this.limiteDisponible = limiteDisponible;
    }

    @Override
    public boolean pagar(double monto) {
        if (monto > limiteDisponible) {
            System.out.println("Límite insuficiente.");
            return false;
        }
        limiteDisponible -= monto;
        System.out.println("Pagado con tarjeta " + numero);
        return true;
    }

    @Override
    public boolean estaDisponible() { return limiteDisponible > 0; }
}
```

**`implements` no gasta tu único `extends`.** Esa es la ventaja decisiva.

### Métodos `default` y `static` (Java 8+)

```java
public interface Pagable {
    boolean pagar(double monto);
    boolean estaDisponible();

    default void pagarSiPuede(double monto) {        // con cuerpo; se hereda
        if (estaDisponible()) pagar(monto);
        else System.out.println("Medio no disponible.");
    }

    static boolean esMontoValido(double monto) {     // utilidad de la interfaz
        return monto > 0 && monto < 1_000_000;
    }
}
```

- `default` existe para **agregar métodos a una interfaz sin romper** las clases que ya la implementaban. Usalos con moderación.
- Los `static` de una interfaz **no se heredan**: se llaman como `Pagable.esMontoValido(500)`.
- Los "atributos" de una interfaz son siempre **constantes** `public static final`.

### Clases adaptadoras

Si una interfaz tiene muchos métodos y te interesa uno solo, una **clase adaptadora** la implementa entera con métodos vacíos y vos extendés la adaptadora sobrescribiendo solo lo que necesitás. Ejemplo clásico en Swing: `WindowListener` (7 métodos) y `WindowAdapter`:

```java
class EventosDeVentana extends WindowAdapter {
    @Override
    public void windowActivated(WindowEvent e) {
        System.out.println("VENTANA ACTIVA");
    }
}
```

Contra: al ser una clase, ocupa tu único `extends`.

## 12.4 Implementar varias interfaces

```java
public class Pato extends Ave implements Nadable, Volable {
    @Override public void nadar() { System.out.println("El pato nada."); }
    @Override public void volar() { System.out.println("El pato vuela."); }
}

Pato pato = new Pato();
Ave a = pato;        // visto como ave
Nadable n = pato;    // visto como algo que nada
Volable v = pato;    // visto como algo que vuela
```

En un `Nadable[]` pueden convivir un `Pato`, un `Pez` y un `Submarino`, que no comparten ningún ancestro. **La interfaz alcanza.**

## 12.5 ¿Cuál elegir?

| Criterio | Clase abstracta | Interfaz |
|---|---|---|
| Relación | "**es un**" (identidad) | "**es capaz de**" (capacidad) |
| Cuántas | Una (`extends`) | Todas las que quieras (`implements`) |
| Estado (atributos) | Sí | No (solo constantes) |
| Constructores | Sí | No |
| Visibilidad de métodos | Cualquiera | Siempre `public` |
| Agregar un método después | Rompe a las hijas si es abstracto | No rompe si es `default` |

> **Interfaz por defecto. Clase abstracta solo cuando hay estado o código realmente compartido.** Y se combinan: una clase abstracta puede implementar una interfaz y resolver la parte repetitiva.

## 12.6 Paquetes = namespaces de Java

Un **namespace** (espacio de nombres) es un contenedor que agrupa nombres para **evitar choques**: dos clases `Usuario` de dos librerías distintas pueden coexistir si están en paquetes distintos.

Java no tiene la palabra `namespace`: usa **`package`** + **FQCN** + **`import`**.

```java
package com.facundouferer.tienda.dominio;   // 1ª línea del archivo

public class Producto { ... }
```

- **El paquete tiene que coincidir con las carpetas**: `com/facundouferer/tienda/dominio/Producto.java`.
- **FQCN** (*Fully Qualified Class Name*): el nombre completo y único, `com.facundouferer.tienda.dominio.Producto`.
- **`import`** no carga código: solo te deja usar el nombre corto.

### Colisión de nombres

```java
import java.util.Date;
// import java.sql.Date;   // ❌ "Date is already defined in a single-type import"

public class AuditoriaServicio {
    private Date fechaOperacion = new Date();                                        // java.util.Date
    private java.sql.Date fechaBD = new java.sql.Date(System.currentTimeMillis());   // FQCN para la otra
}
```

Solución: importás una y a la otra la escribís con su **FQCN completo**.

### Reglas para paquetes

- Dominio **al revés**: `facundouferer.ar` → `com.facundouferer` (así son únicos en el mundo).
- **Todo en minúsculas**, sin tildes ni guiones.
- Un `.java` por clase pública, con el mismo nombre.
- Agrupá por **responsabilidad** (`dominio`, `servicio`, `repositorio`), no por tipo (`interfaces`, `clases`).
- `package-private` (sin modificador) protege a nivel de paquete.
- `import static java.lang.Math.PI;` existe, pero con moderación.

## 12.7 Relaciones: asociación, agregación y composición

La pregunta que decide: **si destruyo el todo, ¿la parte sigue existiendo?**

| Relación | Ejemplo | La parte... | En el código |
|---|---|---|---|
| **Asociación** | Profesor ↔ Curso | vive por su cuenta; solo se conocen | Uno guarda referencias al otro |
| **Agregación** | Equipo → Jugadores | ya existía y sobrevive | El todo **recibe** las partes de afuera (con copia defensiva) |
| **Composición** | Casa → Habitaciones | muere con el todo | El todo **crea** las partes en su constructor y **no las expone** |

```java
// COMPOSICIÓN
public class Casa {
    private final Habitacion[] habitaciones;

    public Casa(int cantidad) {
        habitaciones = new Habitacion[cantidad];
        for (int i = 0; i < cantidad; i++) {
            habitaciones[i] = new Habitacion(i + 1);   // las crea adentro
        }
    }

    public int cantidadHabitaciones() { return habitaciones.length; }
    // sin getHabitaciones(): nadie de afuera toca las partes
}

// AGREGACIÓN
public class Equipo {
    private final Jugador[] jugadores;
    public Equipo(Jugador[] jugadores) {
        this.jugadores = java.util.Arrays.copyOf(jugadores, jugadores.length);   // los recibe
    }
}
```

## 12.8 Errores frecuentes

| Error | Arreglo |
|---|---|
| Usar clase abstracta donde iba interfaz (gastás el `extends`) | Empezar por interfaz |
| Interfaz con `default` en todo | Los `default` son para evolucionar, no para lógica |
| Campos "mutables" en una interfaz | Todo campo de interfaz es constante; si necesitás estado, usá una clase |
| `package` que no coincide con la carpeta | Que refleje la ruta exacta |
| Dos `import` con el mismo nombre simple | Importar uno y usar FQCN para el otro |
| Modelar como agregación algo que es composición | Crear la parte adentro y no exponerla |
| Un paquete gigante con todo | Separar por responsabilidad |

## 12.9 Ejercicio de la lección: medios de pago

Interfaz `Pagable` (`pagar`, `estaDisponible`, `default pagarSiPuede`); `TarjetaCredito implements Pagable`; clase abstracta `MedioDePagoDigital implements Pagable` con `email` y `activo` (resuelve `estaDisponible`, deja `pagar` abstracto); `MercadoPago extends MedioDePagoDigital`. Un `Pagable[]` cobrado con un solo bucle, sin `instanceof`.

<details>
<summary>✅ Ver solución</summary>

```java
public interface Pagable {
    boolean pagar(double monto);
    boolean estaDisponible();

    default boolean pagarSiPuede(double monto) {
        if (monto <= 0) { System.out.println("  ✗ Monto inválido."); return false; }
        if (estaDisponible()) return pagar(monto);
        System.out.println("  ✗ Medio no disponible.");
        return false;
    }
}

public abstract class MedioDePagoDigital implements Pagable {
    protected final String email;
    protected boolean activo;

    protected MedioDePagoDigital(String email) {
        if (email == null || !email.contains("@")) email = "sin-email@ejemplo.com";
        this.email = email;
        this.activo = true;
    }

    @Override
    public boolean estaDisponible() { return activo; }

    public void desactivar() { this.activo = false; }
    // pagar() sigue abstracto
}

public class MercadoPago extends MedioDePagoDigital {
    private double saldo;

    public MercadoPago(String email, double saldo) {
        super(email);
        this.saldo = saldo;
    }

    @Override
    public boolean estaDisponible() { return super.estaDisponible() && saldo > 0; }   // reutiliza y refina

    @Override
    public boolean pagar(double monto) {
        if (monto > saldo) { System.out.printf("  ✗ MercadoPago (%s) — saldo insuficiente.%n", email); return false; }
        saldo -= monto;
        System.out.printf("  ✓ MercadoPago (%s) — saldo restante $%.2f%n", email, saldo);
        return true;
    }
}

public class TarjetaCredito implements Pagable {
    private final String ultimosCuatro;
    private double limiteDisponible;

    public TarjetaCredito(String ultimosCuatro, double limiteDisponible) {
        this.ultimosCuatro = ultimosCuatro;
        this.limiteDisponible = limiteDisponible;
    }

    @Override public boolean estaDisponible() { return limiteDisponible > 0; }

    @Override
    public boolean pagar(double monto) {
        if (monto > limiteDisponible) { System.out.printf("  ✗ Tarjeta ****%s — límite insuficiente.%n", ultimosCuatro); return false; }
        limiteDisponible -= monto;
        System.out.printf("  ✓ Tarjeta ****%s — límite restante $%.2f%n", ultimosCuatro, limiteDisponible);
        return true;
    }
}

public class MainCobros {
    public static void main(String[] args) {
        Pagable[] medios = {
            new TarjetaCredito("4417", 50000),
            new MercadoPago("facu@mail.com", 30000),
            new MercadoPago("vacio@mail.com", 0)      // sin saldo: se omite
        };
        System.out.println("Cobrando $12.500 a cada medio:");
        for (Pagable medio : medios) {
            medio.pagarSiPuede(12500);                // nadie pregunta el tipo
        }
    }
}
```

`TarjetaCredito` y `MercadoPago` no comparten ancestro y aun así conviven en el mismo `Pagable[]`.
</details>

## 🧠 Preguntas escondidas — Lección 12

<details>
<summary>1. ¿Qué pasa si intentás <code>new</code> de una clase abstracta?</summary>

Error de compilación: una clase abstracta no se puede instanciar.
</details>

<details>
<summary>2. ¿Una clase abstracta puede tener métodos con cuerpo? ¿Y constructor?</summary>

Sí a ambas. Puede mezclar métodos abstractos y concretos, y tiene constructor (lo llaman las hijas con `super`).
</details>

<details>
<summary>3. ¿Qué modificadores tienen implícitamente los métodos sin cuerpo de una interfaz? ¿Y sus campos?</summary>

Métodos: `public abstract`. Campos: `public static final` (constantes).
</details>

<details>
<summary>4. ¿Para qué se inventaron los métodos <code>default</code>?</summary>

Para agregar métodos nuevos a una interfaz sin romper todas las clases que ya la implementaban.
</details>

<details>
<summary>5. ¿Cómo se llama un método <code>static</code> de una interfaz?</summary>

Con el nombre de la interfaz: `Pagable.esMontoValido(500)`. No se hereda a las clases que la implementan.
</details>

<details>
<summary>6. ¿Cómo combina Java capacidades de varios orígenes si no tiene herencia múltiple de clases?</summary>

Implementando varias interfaces: `class Pato extends Ave implements Nadable, Volable`.
</details>

<details>
<summary>7. "Una Impresora <em>es capaz de</em> imprimir; un Gato <em>es un</em> Animal". ¿Interfaz o clase abstracta en cada caso?</summary>

"Es capaz de imprimir" → **interfaz** (`Imprimible`). "Es un Animal" → **clase** (abstracta si `Animal` no tiene sentido instanciado).
</details>

<details>
<summary>8. ¿Qué es el FQCN de una clase?</summary>

Su nombre completo con el paquete, por ejemplo `com.facundouferer.tienda.dominio.Producto`. Es su identidad única para la JVM.
</details>

<details>
<summary>9. Necesitás <code>java.util.Date</code> y <code>java.sql.Date</code> en el mismo archivo. ¿Cómo lo resolvés?</summary>

Importás una (por ejemplo `java.util.Date`) y la otra la escribís con su FQCN: `java.sql.Date`.
</details>

<details>
<summary>10. ¿La declaración <code>package</code> tiene que coincidir con algo?</summary>

Sí, con la ruta de carpetas donde está el archivo.
</details>

<details>
<summary>11. Clasificá: Auto–Rueda, Universidad–Alumno, Médico–Paciente.</summary>

Auto–Rueda: **composición** (más o menos: depende del modelo; si las ruedas se crean y viven con el auto). Universidad–Alumno: **agregación** (el alumno existe aunque la universidad cierre). Médico–Paciente: **asociación** (se conocen, ninguno es dueño del otro).
</details>

<details>
<summary>12. En composición, ¿quién crea las partes y se exponen con un getter?</summary>

Las crea el **todo** (en su constructor) y **no** se exponen.
</details>

---
---

# 🎯 Repaso final: las 20 preguntas que no podés no saber

<details>
<summary>1. ¿Qué es la JVM?</summary>
La máquina virtual que ejecuta el bytecode; hace posible que Java corra en cualquier sistema.
</details>

<details>
<summary>2. ¿Cuánto da <code>9 / 2</code> en Java?</summary>
`4` (división entera).
</details>

<details>
<summary>3. ¿Cómo se comparan dos Strings?</summary>
Con `.equals()`.
</details>

<details>
<summary>4. ¿Último índice válido de un array?</summary>
`length - 1`.
</details>

<details>
<summary>5. ¿Diferencia entre <code>while</code> y <code>do-while</code>?</summary>
`do-while` se ejecuta al menos una vez.
</details>

<details>
<summary>6. ¿Java pasa por valor o por referencia?</summary>
Siempre por valor (con objetos, se copia la referencia).
</details>

<details>
<summary>7. ¿Partes obligatorias de la recursión?</summary>
Caso base y caso recursivo.
</details>

<details>
<summary>8. ¿Complejidad de la búsqueda binaria y su precondición?</summary>
`O(log n)`; array ordenado.
</details>

<details>
<summary>9. ¿Clase vs. objeto?</summary>
Molde vs. instancia concreta creada con `new`.
</details>

<details>
<summary>10. ¿Reglas del constructor?</summary>
Mismo nombre que la clase y sin tipo de retorno.
</details>

<details>
<summary>11. ¿Qué es <code>this</code>? ¿Y <code>super</code>?</summary>
`this`: el objeto actual. `super`: la parte del padre.
</details>

<details>
<summary>12. ¿Modificador por defecto para atributos?</summary>
`private`.
</details>

<details>
<summary>13. ¿Cuántos objetos crea <code>new Persona[5]</code>?</summary>
Ninguno: 5 casillas en `null`.
</details>

<details>
<summary>14. ¿Los 4 pilares?</summary>
Abstracción, encapsulamiento, herencia y polimorfismo.
</details>

<details>
<summary>15. ¿Para qué <code>@Override</code>?</summary>
Para que el compilador verifique que realmente sobrescribís.
</details>

<details>
<summary>16. ¿Sobrecarga vs. sobrescritura?</summary>
Sobrecarga: misma clase, parámetros distintos, decide el compilador. Sobrescritura: hija, misma firma, decide la JVM.
</details>

<details>
<summary>17. ¿Qué decide el tipo de la variable y qué el del objeto?</summary>
Variable: qué se puede llamar. Objeto: qué se ejecuta.
</details>

<details>
<summary>18. ¿Se puede instanciar una clase abstracta?</summary>
No.
</details>

<details>
<summary>19. ¿Cuántas clases se extienden y cuántas interfaces se implementan?</summary>
Una clase; muchas interfaces.
</details>

<details>
<summary>20. ¿"Es un" o "tiene un"? → ¿herencia o composición?</summary>
"Es un" → herencia. "Tiene un" → composición.
</details>

---

¡Éxitos con el estudio! Volvé a las preguntas escondidas cada pocos días: repasar espaciado es lo que fija el conocimiento.
