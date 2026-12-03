# Programación Orientada a Objetos (POO) y Herencia en Java

### Explicada desde cero, paso a paso y sin apuro

> **Cómo usar este documento**
>
> 1. Leelo **en orden**: cada parte usa lo que se explicó en la anterior.
> 2. Cada vez que aparezca un bloque de código, **copialo y ejecutalo** vos. Leer código no alcanza; hay que verlo funcionar.
> 3. Al final de cada parte grande hay **preguntas escondidas**: tocá "Ver respuesta" solo **después** de responder vos en voz alta o en un papel.
> 4. Al final hay **3 ejercicios** con pistas y soluciones escondidas.
>
> Basado en las lecciones del curso de Facundo Uferer:
> [06 – Pilares de POO](https://facundouferer.ar/cursos/java/06-introduccion-y-pilares-poo/) ·
> [07 – Clases y objetos](https://facundouferer.ar/cursos/java/07-fundamentos-poo-clases-y-objetos/) ·
> [07 – Constructores y encapsulamiento](https://facundouferer.ar/cursos/java/07-constructores-y-encapsulamiento/) ·
> [09 – Arrays de objetos](https://facundouferer.ar/cursos/java/09-arrays-de-objetos/) ·
> [08 – Herencia, polimorfismo y sobrecarga](https://facundouferer.ar/cursos/java/08-herencia-polimorfismo-y-sobrecarga/) ·
> [09 – Clases abstractas e interfaces](https://facundouferer.ar/cursos/java/09-clases-abstractas-interfaces-y-modelado/)

---

## Índice

1. [El problema que la POO viene a resolver](#1-el-problema-que-la-poo-viene-a-resolver)
2. [Clase y objeto: el molde y la galletita](#2-clase-y-objeto-el-molde-y-la-galletita)
3. [Atributos y métodos: lo que un objeto *tiene* y lo que *hace*](#3-atributos-y-métodos)
4. [El operador `new` y qué pasa en la memoria](#4-el-operador-new-y-qué-pasa-en-la-memoria)
5. [Referencias: la variable no guarda el objeto, guarda una flecha](#5-referencias-la-variable-guarda-una-flecha)
6. [La palabra `this`](#6-la-palabra-this)
7. [Constructores: cómo nace un objeto](#7-constructores-cómo-nace-un-objeto)
8. [Encapsulamiento: el objeto cuida sus propios datos](#8-encapsulamiento)
9. [Los 4 pilares de la POO](#9-los-4-pilares-de-la-poo)
10. [**HERENCIA** en profundidad](#10-herencia-en-profundidad)
11. [Polimorfismo: la herencia hace su magia](#11-polimorfismo)
12. [Sobrecarga vs. sobrescritura](#12-sobrecarga-vs-sobrescritura)
13. [Clases abstractas e interfaces](#13-clases-abstractas-e-interfaces)
14. [Cuándo NO heredar: composición](#14-cuándo-no-heredar-composición)
15. [Arrays de objetos + herencia](#15-arrays-de-objetos--herencia)
16. [Errores típicos de principiante](#16-errores-típicos-de-principiante)
17. [Glosario rápido](#17-glosario-rápido)
18. [Ejercicios para hacer vos](#18-ejercicios-para-hacer-vos)

---

## 1. El problema que la POO viene a resolver

Imaginá que estás haciendo un programa para un banco **sin** POO. Tendrías variables sueltas:

```java
String titular1 = "Ana";
double saldo1 = 5000;

String titular2 = "Luis";
double saldo2 = 300;
```

Y funciones sueltas que tocan esas variables:

```java
static double retirar(double saldo, double monto) {
    return saldo - monto;
}
```

¿Qué problemas aparecen?

- **Nada une** `titular1` con `saldo1`. Son dos variables que *vos* sabés que van juntas, pero el lenguaje no lo sabe.
- **Cualquiera puede hacer** `saldo1 = -999999;` y nadie lo impide.
- Si tenés 500 clientes, tenés 1000 variables. Imposible.

La **Programación Orientada a Objetos** propone otra forma de pensar:

> En vez de tener **datos por un lado** y **funciones por otro**, armamos **"cosas"** (objetos) que **guardan sus datos** y **saben hacer cosas con ellos**.

Una cuenta bancaria pasa a ser **una sola cosa** que *tiene* titular y saldo, y que *sabe* depositar y retirar. Y la propia cuenta se encarga de **no dejar** que el saldo quede negativo.

| Programación estructurada | Programación Orientada a Objetos |
|---|---|
| Datos sueltos + funciones sueltas | Objetos que juntan datos + comportamiento |
| Cualquiera toca cualquier dato | Cada objeto protege sus datos |
| Cambiar algo rompe cosas lejanas (**alto acoplamiento**) | Los cambios quedan "encerrados" en el objeto (**bajo acoplamiento**) |
| Difícil de mantener cuando crece | Escala mejor: piezas reutilizables |

### 🧠 Preguntas escondidas

<details>
<summary>1. ¿Cuál es la idea central de la POO, dicha en una sola frase?</summary>

Juntar en una misma "cosa" (objeto) los **datos** y el **comportamiento** que trabaja sobre esos datos, y que ese objeto proteja su propio estado.
</details>

<details>
<summary>2. ¿Qué significa "alto acoplamiento" y por qué es malo?</summary>

Que muchas partes del programa dependen de los mismos datos o se tocan entre sí. Es malo porque un cambio en un lugar rompe cosas en otros lugares que ni sabías que estaban conectados.
</details>

---

## 2. Clase y objeto: el molde y la galletita

Estas dos palabras son **la base de todo**. Si las entendés bien, el resto se acomoda solo.

### La analogía

Pensá en un **molde de galletitas**:

- El **molde** define la forma: todas las galletitas que salgan van a ser estrellas.
- Con **un solo molde** hacés **muchas galletitas**.
- Cada galletita es **independiente**: a una le ponés chocolate, a otra dulce de leche. Comerte una no hace desaparecer las otras.

En Java:

| Mundo real | Java | Qué es |
|---|---|---|
| Molde / plano de una casa | **Clase** | La *definición*: qué datos y qué acciones va a tener cada objeto |
| Galletita / casa construida | **Objeto** (o **instancia**) | Una cosa *concreta* creada a partir de la clase, con sus propios valores |

> ⚠️ **La clase NO es el objeto.** La clase `Persona` no es ninguna persona. Es la *descripción* de lo que tiene y hace una persona. Laura y Carlos sí son objetos (personas concretas).

### Primer ejemplo

```java
// Esto es la CLASE (el molde). Va en un archivo llamado Perro.java
public class Perro {
    String nombre;   // dato que tendrá cada perro
    int edad;        // otro dato

    void ladrar() {  // acción que sabrá hacer cada perro
        System.out.println(nombre + " dice: ¡Guau!");
    }
}
```

```java
// Y acá creamos OBJETOS (galletitas) a partir del molde
public class MainPerro {
    public static void main(String[] args) {
        Perro p1 = new Perro();   // primer perro
        p1.nombre = "Firulais";
        p1.edad = 3;

        Perro p2 = new Perro();   // segundo perro, totalmente independiente
        p2.nombre = "Toby";
        p2.edad = 7;

        p1.ladrar();   // Firulais dice: ¡Guau!
        p2.ladrar();   // Toby dice: ¡Guau!
    }
}
```

Fijate: **un solo molde** (`Perro`), **dos perros distintos** (`p1` y `p2`), cada uno con su propio nombre y edad.

### 🧠 Preguntas escondidas

<details>
<summary>1. Si escribo la clase <code>Auto</code> pero nunca hago <code>new Auto()</code>, ¿cuántos autos existen en mi programa?</summary>

**Cero.** La clase es solo el molde. Los objetos recién existen cuando los creás con `new`.
</details>

<details>
<summary>2. ¿Qué sinónimo de "objeto" se usa mucho?</summary>

**Instancia.** "Crear un objeto" = "instanciar una clase".
</details>

<details>
<summary>3. Si cambio <code>p1.edad = 10</code>, ¿cambia la edad de <code>p2</code>?</summary>

**No.** Cada objeto tiene sus propios datos. Son galletitas distintas.
</details>

---

## 3. Atributos y métodos

Una clase tiene dos tipos de cosas adentro:

| Nombre | También se le dice | Qué representa | Ejemplo en `Perro` |
|---|---|---|---|
| **Atributos** | campos, propiedades, *estado* | Lo que el objeto **TIENE** / **ES** | `nombre`, `edad` |
| **Métodos** | funciones, *comportamiento* | Lo que el objeto **HACE** | `ladrar()` |

Una forma fácil de distinguirlos al modelar algo del mundo real:

- **Sustantivos y adjetivos** → suelen ser **atributos** (color, nombre, precio, saldo).
- **Verbos** → suelen ser **métodos** (acelerar, depositar, saludar, calcular).

### Ejemplo completo: `Persona`

```java
public class Persona {
    // ATRIBUTOS (estado)
    String nombre;
    int edad;
    double estatura;

    // MÉTODOS (comportamiento)
    void saludar() {
        System.out.println("Hola, soy " + nombre + " y tengo " + edad + " años.");
    }

    void cumplirAnios() {
        edad++;   // modifica SU PROPIA edad
        System.out.println("¡Feliz cumpleaños " + nombre + "! Ahora tenés " + edad);
    }
}
```

```java
public class MainPersona {
    public static void main(String[] args) {
        Persona laura = new Persona();
        laura.nombre = "Laura";
        laura.edad = 28;

        Persona carlos = new Persona();
        carlos.nombre = "Carlos";
        carlos.edad = 34;

        laura.cumplirAnios();              // Laura pasa a 29
        System.out.println(carlos.edad);   // 34: Carlos no se enteró de nada
    }
}
```

**El punto (`.`)** es cómo le "hablás" a un objeto: `laura.cumplirAnios()` significa *"Laura, cumplí años"*. Por eso se dice que los objetos **se envían mensajes**.

### 🧠 Preguntas escondidas

<details>
<summary>1. Querés modelar una "Lámpara". Nombrá 2 atributos y 2 métodos.</summary>

Atributos: `encendida` (boolean), `potencia` (int, watts), `color`.
Métodos: `encender()`, `apagar()`, `cambiarColor(String)`.
</details>

<details>
<summary>2. En <code>laura.cumplirAnios()</code>, ¿cómo sabe el método cuál edad aumentar?</summary>

Porque el método se ejecuta **sobre el objeto que está a la izquierda del punto** (`laura`). Dentro del método, `edad` es la edad de *ese* objeto. (Esto se formaliza con `this`, en la sección 6.)
</details>

---

## 4. El operador `new` y qué pasa en la memoria

Java usa dos zonas de memoria. No hace falta saber todo, pero sí esta idea:

| Zona | Qué guarda | Analogía |
|---|---|---|
| **Stack** (pila) | Las variables locales de los métodos (`p1`, `edad`, `i`...) | Tu agenda de bolsillo: anotás direcciones |
| **Heap** (montón) | Los **objetos** creados con `new` | La ciudad: ahí están las casas de verdad |

Cuando escribís:

```java
Persona p1 = new Persona();
```

pasan **cinco cosas en orden**:

1. **Reserva en el Heap**: la JVM aparta un espacio para todos los atributos de `Persona`.
2. **Valores por defecto**: todo queda "en cero":
   - números (`int`, `double`, ...) → `0` / `0.0`
   - `boolean` → `false`
   - objetos (`String`, etc.) → `null` (significa "nada", "no apunta a ningún lado")
3. **Inicializadores**: si declaraste `int edad = 18;`, se asigna ahora.
4. **Se ejecuta el constructor** (lo vemos en la sección 7).
5. **Se devuelve la dirección** del objeto, y esa dirección se guarda en la variable `p1` (que vive en el Stack).

```
   STACK                         HEAP
 ┌──────────┐            ┌──────────────────────┐
 │ p1  ──────────────────▶ Persona              │
 └──────────┘            │   nombre = null      │
                         │   edad   = 0         │
                         │   estatura = 0.0     │
                         └──────────────────────┘
```

> 💡 Por eso, si creás una `Persona` y te olvidás de ponerle nombre, el nombre vale `null`, y la edad `0`. **Es un objeto "roto"**: existe, pero no representa a nadie. La sección 7 resuelve esto.

### 🧠 Preguntas escondidas

<details>
<summary>1. Una clase tiene <code>boolean activo;</code> y <code>String email;</code>. Recién hecho el <code>new</code>, ¿qué valores tienen?</summary>

`activo = false` y `email = null`.
</details>

<details>
<summary>2. ¿Dónde vive el objeto y dónde vive la variable que lo "apunta"?</summary>

El objeto vive en el **Heap**. La variable local (por ejemplo `p1` dentro de `main`) vive en el **Stack** y guarda la **dirección** del objeto.
</details>

---

## 5. Referencias: la variable guarda una flecha

Esto es **lo que más confunde** a todo el mundo al principio, así que vamos despacio.

Con tipos primitivos (`int`, `double`, `boolean`...) la variable **contiene el valor**:

```java
int a = 5;
int b = a;   // b recibe una COPIA del 5
b = 99;
System.out.println(a);   // 5  → a no cambió
```

Con objetos, la variable **NO contiene el objeto**: contiene una **referencia** (una flecha, una dirección) hacia el objeto.

```java
Persona p1 = new Persona();
p1.nombre = "Ana";

Persona p2 = p1;          // ⚠️ NO se copia el objeto. Se copia LA FLECHA.
p2.nombre = "Ana María";

System.out.println(p1.nombre);   // "Ana María"  😱
```

```
 p1 ───┐
       ├──▶  Persona { nombre = "Ana María" }
 p2 ───┘
```

Hay **un solo objeto** y **dos flechas** apuntándolo. Lo que hagas por una flecha se ve por la otra. A esto se le llama **aliasing**.

### Comparar con `==`

- Con objetos, `==` pregunta: **¿estas dos flechas apuntan al MISMO objeto?** (identidad).
- No pregunta si "tienen los mismos datos". Para eso existe `equals()` (por ejemplo con `String`: `nombre.equals("Ana")`).

```java
Persona x = new Persona(); x.nombre = "Ana";
Persona y = new Persona(); y.nombre = "Ana";
System.out.println(x == y);   // false → son DOS objetos distintos, aunque se parezcan
```

### `null`

`null` es una referencia que **no apunta a nada**. Si intentás usar algo que es `null`:

```java
Persona nadie = null;
nadie.saludar();   // 💥 NullPointerException
```

Es como pedirle a una dirección vacía que te abra la puerta.

### 🧠 Preguntas escondidas

<details>
<summary>1. Después de <code>Persona b = a;</code>, ¿cuántos objetos <code>Persona</code> hay?</summary>

**Uno solo** (si antes había uno). `b = a` copia la referencia, no crea nada. Solo `new` crea objetos.
</details>

<details>
<summary>2. ¿Por qué <code>x == y</code> da <code>false</code> si ambos se llaman "Ana"?</summary>

Porque `==` con objetos compara **direcciones de memoria**, y son dos objetos distintos creados con dos `new`.
</details>

<details>
<summary>3. ¿Qué error aparece al llamar un método sobre una variable que vale <code>null</code>?</summary>

`NullPointerException`.
</details>

---

## 6. La palabra `this`

Dentro de un método, `this` significa **"el objeto que está ejecutando este método ahora"**. Es como decir "yo mismo".

### Uso 1: desempatar nombres iguales

Muy seguido el parámetro se llama igual que el atributo:

```java
public class Estudiante {
    private String nombre;   // atributo

    public void setNombre(String nombre) {   // parámetro con el MISMO nombre
        this.nombre = nombre;
        //  ↑ atributo      ↑ parámetro
    }
}
```

- `this.nombre` → el **atributo** del objeto.
- `nombre` solo → el **parámetro** (el más "cercano" gana; esto se llama *sombreamiento*).

### El error silencioso clásico

```java
public void setNombre(String nombre) {
    nombre = nombre;   // ❌ asigna el parámetro a sí mismo. El atributo queda en null.
}
```

¡Compila sin errores y no hace nada! Por eso usá **siempre** `this.` cuando asignás atributos.

### Uso 2: `this(...)` para llamar a otro constructor

Lo vemos en la próxima sección.

### 🧠 Preguntas escondidas

<details>
<summary>1. En <code>laura.saludar()</code>, ¿a quién apunta <code>this</code> dentro de <code>saludar</code>?</summary>

A `laura` (al objeto sobre el que se llamó el método).
</details>

<details>
<summary>2. ¿Qué hace <code>edad = edad;</code> si <code>edad</code> es también el nombre del parámetro?</summary>

Nada útil: se asigna el parámetro a sí mismo. El atributo no cambia. Hay que escribir `this.edad = edad;`.
</details>

---

## 7. Constructores: cómo nace un objeto

### El problema

```java
Persona p = new Persona();
p.nombre = "Laura";
p.edad = 28;
```

Entre la primera y la tercera línea, **existe una persona sin nombre y con edad 0**. Si alguien se olvida de la línea 2, ese objeto roto anda dando vueltas por el programa.

### La solución: el constructor

Un **constructor** es un bloque especial que se ejecuta **automáticamente al hacer `new`**, y solo ahí. Sirve para que el objeto **nazca completo y válido**.

Se reconoce por dos reglas:

1. Se llama **exactamente igual que la clase** (con la misma mayúscula).
2. **No tiene tipo de retorno**. Ni siquiera `void`.

```java
public class Producto {
    private String nombre;
    private double precio;

    // CONSTRUCTOR: mismo nombre que la clase, sin tipo de retorno
    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }
}

// Uso:
Producto yerba = new Producto("Yerba", 3200);   // nace completo en un solo paso
```

### Validar en el constructor

El constructor es el lugar ideal para **revisar los datos** y corregirlos si vienen mal:

```java
public Producto(String nombre, double precio) {
    if (nombre == null || nombre.isBlank()) {
        System.out.println("Nombre inválido, se usó \"Sin nombre\".");
        nombre = "Sin nombre";
    }
    if (precio < 0) {
        System.out.println("Precio inválido, se usó 0.");
        precio = 0;
    }
    this.nombre = nombre;
    this.precio = precio;
}
```

Así **es imposible** que exista un `Producto` con precio negativo.

### El constructor "regalado" y la trampa

- Si **no escribís ningún constructor**, Java te regala uno vacío: `public Persona() { }`.
- Apenas escribís **uno propio**, **el regalo desaparece**.

```java
public class Persona {
    private String nombre;
    public Persona(String nombre) { this.nombre = nombre; }
}

new Persona();          // ❌ ERROR: ya no existe el constructor vacío
new Persona("Laura");   // ✅
```

No es un capricho: dijiste "una persona necesita nombre para existir", y el compilador te lo hace cumplir. **El constructor es un contrato.**

### Sobrecarga de constructores y `this(...)`

Podés tener varios constructores con **distintos parámetros**. Para no repetir la validación, elegí uno "principal" (**canónico**) y que los otros **le deleguen** con `this(...)`:

```java
public class Producto {
    private String nombre;
    private double precio;

    public Producto() {
        this("Sin nombre", 0);     // delega en el canónico
    }

    public Producto(String nombre) {
        this(nombre, 0);           // delega en el canónico
    }

    // CANÓNICO: acá vive toda la validación, UNA sola vez
    public Producto(String nombre, double precio) {
        if (nombre == null || nombre.isBlank()) nombre = "Sin nombre";
        if (precio < 0) precio = 0;
        this.nombre = nombre;
        this.precio = precio;
    }
}
```

Reglas de `this(...)`:
1. Tiene que ser la **primera línea** del constructor.
2. No puede haber **ciclos** (A llama a B y B llama a A).

### ⚠️ Error clásico

```java
public void Producto(String nombre) { ... }   // ❌ tiene "void"
```

Eso **no es un constructor**: es un método común que casualmente se llama `Producto`. Nunca se ejecuta al hacer `new`, y Java no te avisa.

### 🧠 Preguntas escondidas

<details>
<summary>1. ¿Cuáles son las dos reglas para reconocer un constructor?</summary>

Se llama igual que la clase y no tiene tipo de retorno (ni `void`).
</details>

<details>
<summary>2. Escribí un constructor <code>Persona(String nombre, int edad)</code>. ¿Funciona después <code>new Persona()</code>?</summary>

No. Al escribir un constructor propio, Java deja de regalar el constructor vacío. Si lo querés, tenés que escribirlo vos.
</details>

<details>
<summary>3. ¿Para qué sirve <code>this(...)</code> y dónde tiene que ir?</summary>

Para que un constructor llame a otro constructor de la misma clase (y así no repetir la validación). Tiene que ser la **primera sentencia** del constructor.
</details>

---

## 8. Encapsulamiento

### La idea

> **El objeto es dueño de sus datos y es el único responsable de mantenerlos correctos.**

Sin encapsulamiento:

```java
public class Cuenta {
    public double saldo;   // público: cualquiera lo toca
}

cuenta.saldo = -500000;    // nadie lo impide 😱
```

Con encapsulamiento:

```java
public class Cuenta {
    private double saldo;  // privado: solo la propia clase lo toca

    public boolean depositar(double monto) {
        if (monto <= 0) return false;   // regla del negocio
        saldo += monto;
        return true;
    }

    public boolean retirar(double monto) {
        if (monto <= 0 || monto > saldo) return false;
        saldo -= monto;
        return true;
    }

    public double getSaldo() {   // se puede LEER, pero no escribir directo
        return saldo;
    }
}
```

Ahora **la única forma** de cambiar el saldo es pasando por `depositar` o `retirar`, que **aplican las reglas**. Si algo sale mal, sabés exactamente dónde mirar.

### Los 4 modificadores de acceso

Pensalos como círculos de confianza, del más cerrado al más abierto:

| Modificador | Misma clase | Mismo paquete | Subclase (otro paquete) | Todo el mundo |
|---|:---:|:---:|:---:|:---:|
| `private` | ✅ | ❌ | ❌ | ❌ |
| *(nada)* "package-private" | ✅ | ✅ | ❌ | ❌ |
| `protected` | ✅ | ✅ | ✅ | ❌ |
| `public` | ✅ | ✅ | ✅ | ✅ |

**Regla práctica:** atributos **siempre `private`**. Métodos `public` solo si forman parte de lo que la clase ofrece al mundo.

### Getters y setters

- **getter** = método para **leer** un atributo: `getSaldo()`.
- **setter** = método para **cambiar** un atributo: `setPrecio(double p)`.

Pero ojo: un setter que no valida nada **es lo mismo que un atributo público** con más pasos:

```java
public void setPrecio(double precio) { this.precio = precio; }   // no protege nada
```

Un buen setter **valida** y avisa si rechazó el valor:

```java
public boolean setPrecio(double precio) {
    if (precio < 0) return false;   // rechazado, el precio NO cambia
    this.precio = precio;
    return true;
}
```

Y a veces **no tiene que existir** un setter: en vez de `setSaldo(...)`, es mejor `depositar(...)` y `retirar(...)`, porque **dicen lo que pasa** en el negocio.

### `final`: lo que no cambia, no se rompe

```java
private final String dni;   // se asigna una vez en el constructor y nunca más
```

Un objeto cuyos atributos son todos `final` y no tiene setters es **inmutable**: nace y ya no cambia. Es el objeto más seguro posible (`String` es así).

### La fuga de referencia (trampa avanzada)

```java
private String[] alumnos = new String[30];

public String[] getAlumnos() {
    return alumnos;   // ⚠️ entrega LA FLECHA al array interno
}

// Desde afuera:
curso.getAlumnos()[0] = "Intruso";   // ¡modificó el interior del objeto!
```

El `private` protege la **variable**, no el **objeto** al que apunta. Solución: devolver una **copia** (`Arrays.copyOf(alumnos, cantidad)`) o no exponer el array y ofrecer métodos como `inscribir(...)`.

### 🧠 Preguntas escondidas

<details>
<summary>1. ¿Qué modificador conviene usar por defecto en los atributos?</summary>

`private`.
</details>

<details>
<summary>2. ¿Por qué <code>cuenta.retirar(5000)</code> es mejor que <code>cuenta.setSaldo(cuenta.getSaldo() - 5000)</code>?</summary>

Porque expresa la intención del negocio y aplica la regla (no retirar más de lo que hay). Con `setSaldo` cualquiera podría dejar el saldo negativo.
</details>

<details>
<summary>3. Un atributo es <code>private</code> pero su getter devuelve el array interno. ¿Está protegido?</summary>

No. Quien recibe el array puede modificar su contenido. Hay que devolver una copia (copia defensiva).
</details>

<details>
<summary>4. ¿Qué diferencia hay entre <code>private</code> y <code>protected</code>?</summary>

`private`: solo la propia clase. `protected`: la propia clase, las del mismo paquete **y las subclases** (aunque estén en otro paquete).
</details>

---

## 9. Los 4 pilares de la POO

Toda la POO se apoya en cuatro ideas. Ya viste dos; acá van todas juntas:

| Pilar | En una frase | Ejemplo |
|---|---|---|
| **1. Abstracción** | Quedarte **solo con lo importante** para tu programa | Para un sistema de flota, un `Vehiculo` tiene patente y velocidad; no te importa el color del tapizado |
| **2. Encapsulamiento** | **Proteger** los datos y dejar tocarlos solo por métodos controlados | `saldo` privado, solo cambia con `depositar`/`retirar` |
| **3. Herencia** | Una clase **hereda** todo lo de otra y agrega/cambia lo suyo | `Perro` *es un* `Animal` |
| **4. Polimorfismo** | Un mismo mensaje, **distintas respuestas** según el objeto real | `animal.hacerSonido()` → "Guau" o "Miau" |

### Abstracción con ejemplo

```java
// Para un sistema de gestión de flota, esto es lo ESENCIAL de un vehículo:
public class Vehiculo {
    private String patente;
    private String marca;
    private double velocidadActual;

    public void acelerar(double incremento) {
        this.velocidadActual += incremento;
    }
}
```

No pusimos "cantidad de tornillos" ni "marca de los neumáticos": no le importan a este sistema. **Abstraer es elegir qué dejar afuera.**

### 🧠 Preguntas escondidas

<details>
<summary>1. Nombrá los 4 pilares de memoria.</summary>

Abstracción, Encapsulamiento, Herencia, Polimorfismo. (Truco: **"A-E-H-P"**.)
</details>

<details>
<summary>2. Para una app de veterinaria, ¿modelarías "color favorito del dueño" en la clase Mascota? ¿Qué pilar entra en juego?</summary>

Probablemente no: no es esencial para el sistema. Es **abstracción**: elegir solo lo relevante.
</details>

---

## 10. HERENCIA en profundidad

Esta es la parte central del documento. Vamos muy despacio.

### 10.1 El problema

Tenés que modelar `Auto`, `Moto` y `Camion`. Los tres tienen `marca`, y los tres saben `arrancar()` y `frenar()`. Sin herencia, copiás y pegás esos atributos y métodos en las tres clases. El día que cambia una regla, tenés que acordarte de cambiarla **en tres lugares**. Te vas a olvidar de uno. Siempre pasa.

### 10.2 La solución: `extends`

Ponés lo **común** en una clase "padre" y las clases "hijas" lo **heredan**:

```java
// CLASE PADRE (superclase, clase base)
public class Vehiculo {
    protected String marca;

    public Vehiculo(String marca) {
        this.marca = marca;
    }

    public void arrancar() {
        System.out.println("El vehículo arranca.");
    }

    public void frenar() {
        System.out.println("El vehículo frena.");
    }
}
```

```java
// CLASE HIJA (subclase, clase derivada)
public class Auto extends Vehiculo {      // "Auto extiende/hereda de Vehiculo"

    public Auto(String marca) {
        super(marca);   // le pide al padre que inicialice la marca
    }

    public void abrirBaul() {   // algo PROPIO del auto
        System.out.println("Baúl abierto.");
    }
}
```

```java
public class MainAuto {
    public static void main(String[] args) {
        Auto a = new Auto("Toyota");
        a.arrancar();    // heredado de Vehiculo → "El vehículo arranca."
        a.frenar();      // heredado de Vehiculo → "El vehículo frena."
        a.abrirBaul();   // propio de Auto       → "Baúl abierto."
    }
}
```

`Auto` **no escribió** `marca`, ni `arrancar()`, ni `frenar()`... pero **los tiene**. Los heredó.

```
              ┌──────────────────────┐
              │      Vehiculo        │   ← lo COMÚN
              │ marca                │
              │ arrancar(), frenar() │
              └──────────▲───────────┘
          ┌──────────────┼──────────────┐
   ┌──────┴─────┐  ┌─────┴──────┐  ┌────┴───────┐
   │    Auto    │  │    Moto    │  │   Camion   │  ← lo PROPIO
   │ abrirBaul()│  │ caballito()│  │ cargar(kg) │
   └────────────┘  └────────────┘  └────────────┘
   (la flecha apunta al padre)
```

Vocabulario (todos significan lo mismo en cada columna):

| Padre | Hija |
|---|---|
| superclase | subclase |
| clase base | clase derivada |
| clase padre | clase hija |

### 10.3 La prueba del "ES UN"

Antes de escribir `extends`, decí en voz alta: **"¿Un X *es un* Y?"**

- Un `Auto` **es un** `Vehiculo` → ✅ herencia correcta.
- Un `Perro` **es un** `Animal` → ✅.
- Un `Gerente` **es un** `Empleado` → ✅.
- Un `Auto` **es un** `Motor` → ❌ ¡No! Un auto **TIENE UN** motor. Eso es **composición** (sección 14), no herencia.

> Si la frase suena rara, la herencia está mal.

### 10.4 Qué se hereda y qué no

| Cosa del padre | ¿La hija la tiene? | ¿La hija la puede usar directo por nombre? |
|---|---|---|
| Atributos/métodos `public` | ✅ | ✅ |
| Atributos/métodos `protected` | ✅ | ✅ |
| Atributos/métodos `private` | ✅ (existen dentro del objeto) | ❌ (tiene que usar getters/métodos del padre) |
| **Constructores** | ❌ **no se heredan** | Se llaman con `super(...)` |

Ejemplo con `private`:

```java
public class Animal {
    private String nombre;                     // privado
    public Animal(String nombre) { this.nombre = nombre; }
    public String getNombre() { return nombre; }
}

public class Gato extends Animal {
    public Gato(String nombre) { super(nombre); }

    public void presentarse() {
        // System.out.println(nombre);         // ❌ ERROR: nombre es private en Animal
        System.out.println("Soy " + getNombre());   // ✅ usa el getter heredado
    }
}
```

> 💡 Por eso a veces el padre declara atributos `protected`: para que las hijas los usen directo. Es cómodo, pero abre un poco el encapsulamiento. Usar `private` + getters es lo más seguro.

### 10.5 Java tiene herencia **simple**

Una clase puede extender **una sola** clase:

```java
public class Pato extends Ave, Nadador { }   // ❌ NO existe en Java
```

Para combinar "capacidades" de varios lados se usan **interfaces** (sección 13).

### 10.6 `super(...)`: la cadena de constructores

Cuando hacés `new Auto("Toyota")`, **no se ejecuta un solo constructor: se ejecuta toda la cadena**, desde el ancestro más lejano hasta la clase concreta.

```
 new Auto("Toyota")

 1) Las llamadas SUBEN:   Auto(...) ──super──▶ Vehiculo(...) ──super──▶ Object()
 2) Los cuerpos se ejecutan BAJANDO:
        Object()     → primero
        Vehiculo()   → this.marca = "Toyota"
        Auto()       → último, con la parte heredada YA lista
```

¿Por qué? Porque la hija necesita que **la parte heredada esté lista** antes de trabajar.

Tres reglas que el compilador hace cumplir:

1. **`super(...)` tiene que ser la primera línea** del constructor de la hija.
2. **Si no escribís `super(...)`, Java pone `super()` (sin argumentos) automáticamente.**
3. **Si el padre NO tiene constructor sin argumentos, esa inserción automática falla** → error de compilación.

El error más frecuente de todo el tema:

```java
public class Vehiculo {
    protected String marca;
    public Vehiculo(String marca) { this.marca = marca; }
    // Ya no existe Vehiculo() vacío (regla de la sección 7)
}

public class Auto extends Vehiculo {
    public Auto() {
        // ❌ ERROR: Java intenta poner super() y Vehiculo() no existe
    }
}
```

Arreglo:

```java
public class Auto extends Vehiculo {
    public Auto() {
        super("Sin marca");   // ✅ llamás explícitamente a un constructor que SÍ existe
    }
}
```

Ejemplo para **ver** el orden con tus propios ojos (copialo y ejecutalo):

```java
class Abuelo {
    Abuelo() { System.out.println("1. Constructor de Abuelo"); }
}
class Padre extends Abuelo {
    Padre() { super(); System.out.println("2. Constructor de Padre"); }
}
class Hijo extends Padre {
    Hijo() { super(); System.out.println("3. Constructor de Hijo"); }
}
public class MainCadena {
    public static void main(String[] args) {
        new Hijo();
    }
}
// Salida:
// 1. Constructor de Abuelo
// 2. Constructor de Padre
// 3. Constructor de Hijo
```

### 10.7 Sobrescribir métodos: `@Override`

**Sobrescribir** (en inglés *override*) es que la hija **redefina** un método que ya tiene el padre, con **la misma firma** (mismo nombre y mismos parámetros, en el mismo orden).

```java
public class Auto extends Vehiculo {
    public Auto(String marca) { super(marca); }

    @Override
    public void arrancar() {   // misma firma que en Vehiculo
        System.out.println("Auto " + marca + " arrancando con botón.");
    }
}
```

Ahora `new Auto("Toyota").arrancar()` imprime **"Auto Toyota arrancando con botón."** (la versión de la hija le gana a la del padre).

#### ¿Por qué escribir siempre `@Override`?

`@Override` le pide al compilador: *"verificá que de verdad estoy sobrescribiendo algo"*. Mirá este error:

```java
public class Auto extends Vehiculo {
    // Me equivoqué y le puse un parámetro
    public void arrancar(int velocidad) { ... }
}
```

**Sin** `@Override`: compila perfecto, pero es un método **nuevo**, no reemplaza al `arrancar()` del padre. Tu programa no hace lo que esperás y **no hay ningún error que te avise**.
**Con** `@Override`: error de compilación inmediato. ¡Bien! El bug silencioso se volvió un error visible.

#### Reglas al sobrescribir

| Elemento | Regla |
|---|---|
| Nombre y parámetros | **Idénticos** (si no, es otro método) |
| Tipo de retorno | Igual (o un subtipo) |
| Visibilidad | Igual o **más abierta** (un `public` no puede volverse `private`) |
| Métodos `private`, `static`, `final` | **No** se pueden sobrescribir |

### 10.8 `super.metodo()`: extender en vez de reemplazar

A veces no querés **reemplazar** lo que hace el padre, sino **agregarle** algo:

```java
@Override
public void arrancar() {
    super.arrancar();   // 1) hace lo que hace cualquier vehículo
    System.out.println("...y además activa el arranque sin llave.");   // 2) lo propio
}
```

Ejemplo muy típico con sueldos:

```java
public class Empleado {
    private final double sueldoBase;
    public Empleado(double sueldoBase) { this.sueldoBase = sueldoBase; }
    public double calcularSalario() { return sueldoBase; }
}

public class Gerente extends Empleado {
    private final double bono;
    public Gerente(double sueldoBase, double bono) {
        super(sueldoBase);
        this.bono = bono;
    }

    @Override
    public double calcularSalario() {
        return super.calcularSalario() + bono;   // reutiliza la cuenta del padre
    }
}
```

`Gerente` **no repite** cómo se calcula el sueldo base: lo pide al padre y le suma el bono.

> Resumen de las dos caras de `super`:
> - `super(...)` → llama al **constructor** del padre (primera línea del constructor).
> - `super.metodo()` → llama a la **versión del padre** de un método.

### 10.9 Todo hereda de `Object`

Aunque no escribas `extends`, **toda clase en Java hereda de `Object`**. De ahí vienen métodos como `toString()`, `equals()` y `hashCode()`.

```java
Auto a = new Auto("Toyota");
System.out.println(a);   // Sin toString propio → algo como "Auto@1b6d3586" (inútil)
```

Sobrescribilo:

```java
@Override
public String toString() {
    return "Auto{marca='" + marca + "'}";
}
// Ahora System.out.println(a) → Auto{marca='Toyota'}
```

`System.out.println(objeto)` llama a `toString()` **solo**, automáticamente.

### 10.10 `final` para prohibir herencia

```java
public final class Coordenada { ... }        // nadie puede extender esta clase

public class Cuenta {
    public final void acreditar(double m) { ... }   // este método no se puede sobrescribir
}
```

### 🧠 Preguntas escondidas (herencia)

<details>
<summary>1. ¿Qué palabra clave se usa para heredar?</summary>

`extends`.
</details>

<details>
<summary>2. "Una <code>Computadora</code> extends <code>Teclado</code>". ¿Está bien? ¿Por qué?</summary>

No. Una computadora no **es un** teclado: **tiene un** teclado. Va composición (un atributo `Teclado` dentro de `Computadora`).
</details>

<details>
<summary>3. ¿Se heredan los constructores?</summary>

**No.** La hija tiene que escribir los suyos y llamar al del padre con `super(...)`.
</details>

<details>
<summary>4. El padre solo tiene <code>Padre(String x)</code>. La hija escribe un constructor sin <code>super(...)</code>. ¿Qué pasa?</summary>

Error de compilación: Java intenta insertar `super()` automáticamente y el padre no tiene constructor vacío.
</details>

<details>
<summary>5. Con la cadena Abuelo → Padre → Hijo, al hacer <code>new Hijo()</code>, ¿qué cuerpo de constructor se ejecuta primero?</summary>

El de `Abuelo` (en realidad primero `Object`). Las llamadas suben y los cuerpos se ejecutan de arriba hacia abajo.
</details>

<details>
<summary>6. ¿Para qué sirve <code>@Override</code> si "no cambia nada al ejecutar"?</summary>

Para que el compilador verifique que realmente estás sobrescribiendo. Si te equivocás de nombre o de parámetros, te da error en lugar de crear un método nuevo en silencio.
</details>

<details>
<summary>7. ¿Puede una hija usar directamente un atributo <code>private</code> del padre?</summary>

No por su nombre. El atributo existe en el objeto, pero la hija tiene que acceder mediante métodos públicos/protegidos del padre (por ejemplo un getter).
</details>

<details>
<summary>8. ¿Diferencia entre <code>super(...)</code> y <code>super.metodo()</code>?</summary>

`super(...)` llama al constructor del padre (primera línea del constructor). `super.metodo()` llama a la versión del padre de un método, desde cualquier método de la hija.
</details>

<details>
<summary>9. ¿De qué clase hereda una clase que no escribe <code>extends</code>?</summary>

De `Object`.
</details>

---

## 11. Polimorfismo

Polimorfismo = "muchas formas". Es **la razón** por la que la herencia vale la pena.

### 11.1 Una variable del padre puede apuntar a un objeto hijo

```java
Vehiculo v = new Auto("Toyota");   // ✅ un Auto ES UN Vehiculo
v.arrancar();   // → "Auto Toyota arrancando con botón."  (¡la versión de Auto!)
```

La variable dice `Vehiculo`, pero se ejecutó el código de `Auto`. Esto es **polimorfismo**, y el mecanismo se llama **despacho dinámico**.

La regla de oro (aprendétela de memoria):

> 🔑 **El tipo de la VARIABLE decide qué métodos podés LLAMAR** (lo revisa el compilador).
> 🔑 **El tipo del OBJETO decide qué código se EJECUTA** (lo decide la JVM al correr).

```java
Vehiculo v = new Auto("Toyota");
v.arrancar();     // ✅ Vehiculo tiene arrancar() → compila. Corre la versión de Auto.
// v.abrirBaul(); // ❌ Vehiculo NO declara abrirBaul() → no compila, aunque el objeto sea un Auto
```

### 11.2 ¿Para qué sirve?

Para escribir código que **no sabe ni le importa** con qué subclase trabaja:

```java
public class Taller {
    public void revisar(Vehiculo[] flota) {
        for (Vehiculo v : flota) {
            v.arrancar();   // cada uno ejecuta SU versión
            v.frenar();
        }
    }
}

Vehiculo[] flota = { new Auto("Toyota"), new Moto("Honda"), new Camion("Scania") };
new Taller().revisar(flota);
```

Mañana agregás `Bicicleta extends Vehiculo` y **`Taller` funciona sin tocar una sola línea**. Ese es el premio.

Sin polimorfismo tendrías esto, que crece para siempre:

```java
if (v instanceof Auto) { ... }
else if (v instanceof Moto) { ... }
else if (v instanceof Camion) { ... }   // y uno más por cada clase nueva 😩
```

### 11.3 Ejemplo completo y ejecutable con animales

```java
class Animal {
    protected String nombre;
    public Animal(String nombre) { this.nombre = nombre; }
    public void hacerSonido() { System.out.println(nombre + " hace un sonido."); }
}

class Perro extends Animal {
    public Perro(String nombre) { super(nombre); }
    @Override
    public void hacerSonido() { System.out.println(nombre + " dice: ¡Guau!"); }
}

class Gato extends Animal {
    public Gato(String nombre) { super(nombre); }
    @Override
    public void hacerSonido() { System.out.println(nombre + " dice: ¡Miau!"); }
}

public class MainZoo {
    public static void main(String[] args) {
        Animal[] animales = { new Perro("Firulais"), new Gato("Michi"), new Animal("Bicho") };
        for (Animal a : animales) {
            a.hacerSonido();   // mismo mensaje, distinta respuesta
        }
    }
}
// Firulais dice: ¡Guau!
// Michi dice: ¡Miau!
// Bicho hace un sonido.
```

### 11.4 Casteo e `instanceof`

Si necesitás algo **propio** de la hija (como `abrirBaul()`) y tenés una variable del padre, tenés que **castear** (convertir la referencia), comprobando antes que realmente sea de ese tipo:

```java
Vehiculo v = new Auto("Toyota");

if (v instanceof Auto auto) {   // ¿el objeto es un Auto? Si sí, dámelo como Auto
    auto.abrirBaul();           // ✅
}
```

- **Upcasting** (hija → padre): automático y seguro. `Vehiculo v = new Auto(...)`.
- **Downcasting** (padre → hija): manual y peligroso. Si el objeto no es de ese tipo → `ClassCastException`. Por eso se protege con `instanceof`.

> Si te encontrás casteando todo el tiempo, es una señal: probablemente ese método debería estar declarado en el padre.

### 🧠 Preguntas escondidas (polimorfismo)

<details>
<summary>1. <code>Animal a = new Perro("Rex"); a.hacerSonido();</code> — ¿qué versión se ejecuta?</summary>

La de `Perro`, porque el **objeto real** es un `Perro`.
</details>

<details>
<summary>2. ¿Por qué <code>Vehiculo v = new Auto("X"); v.abrirBaul();</code> no compila?</summary>

Porque el compilador mira el tipo de la **variable** (`Vehiculo`), y `Vehiculo` no declara `abrirBaul()`.
</details>

<details>
<summary>3. ¿Se puede hacer <code>Auto a = new Vehiculo("X");</code>?</summary>

No. Un vehículo cualquiera no necesariamente es un auto. Solo se puede al revés (padre apuntando a hija).
</details>

<details>
<summary>4. ¿Qué excepción aparece si casteás a un tipo equivocado?</summary>

`ClassCastException`.
</details>

<details>
<summary>5. ¿Cuál es la gran ventaja práctica del polimorfismo?</summary>

Escribir código que funciona con subclases que todavía no existen, sin modificarlo cuando se agregan nuevas.
</details>

---

## 12. Sobrecarga vs. sobrescritura

Se parecen los nombres, **no los conceptos**. Esto lo toman mucho en exámenes.

| | **Sobrecarga** (*overloading*) | **Sobrescritura** (*overriding*) |
|---|---|---|
| ¿Dónde? | En la **misma clase** | Entre **padre e hija** |
| Firma | **Mismo nombre, parámetros DISTINTOS** | **Mismo nombre, MISMOS parámetros** |
| ¿Quién decide cuál se ejecuta? | El **compilador**, mirando los tipos de los argumentos | La **JVM**, mirando el objeto real, al ejecutar |
| ¿Necesita herencia? | No | Sí |
| Anotación | — | `@Override` |

Sobrecarga:

```java
public class Consola {
    public void imprimir(String texto) { System.out.println(texto); }
    public void imprimir(int numero)   { System.out.println("Número: " + numero); }
    public void imprimir(String texto, int veces) {
        for (int i = 0; i < veces; i++) System.out.println(texto);
    }
}

Consola c = new Consola();
c.imprimir("Hola");      // usa la versión (String)
c.imprimir(42);          // usa la versión (int)
c.imprimir("Eco", 3);    // usa la versión (String, int)
```

> ⚠️ El **tipo de retorno no cuenta** para la sobrecarga. `int calcular()` y `double calcular()` juntos no compilan: si escribís `calcular();`, el compilador no sabe cuál querés.

### 🧠 Preguntas escondidas

<details>
<summary>1. <code>sumar(int a, int b)</code> y <code>sumar(double a, double b)</code> en la misma clase: ¿sobrecarga o sobrescritura?</summary>

**Sobrecarga** (misma clase, parámetros distintos).
</details>

<details>
<summary>2. <code>Gato</code> redefine <code>hacerSonido()</code> de <code>Animal</code>: ¿sobrecarga o sobrescritura?</summary>

**Sobrescritura** (subclase, misma firma).
</details>

<details>
<summary>3. ¿Cuál de las dos se resuelve en tiempo de compilación?</summary>

La **sobrecarga**. La sobrescritura se resuelve en tiempo de ejecución.
</details>

---

## 13. Clases abstractas e interfaces

### 13.1 El problema

Con lo que vimos, nada impide escribir `new Vehiculo("Ford")`. Pero un "vehículo genérico" no existe en la realidad: es un **concepto**. Además, `Vehiculo.arrancar()` tuvo que inventar un texto ("El vehículo arranca.") que ninguna hija usa.

### 13.2 Clase abstracta: un molde incompleto

```java
public abstract class Figura {
    protected final String nombre;

    protected Figura(String nombre) {   // sí, las abstractas TIENEN constructor
        this.nombre = nombre;
    }

    // Métodos abstractos: SIN cuerpo. Cada hija ESTÁ OBLIGADA a escribirlos.
    public abstract double calcularArea();
    public abstract double calcularPerimetro();

    // Método concreto: ya resuelto, se hereda tal cual.
    public void describir() {
        System.out.printf("%s → área %.2f, perímetro %.2f%n",
                nombre, calcularArea(), calcularPerimetro());
    }
}

public class Circulo extends Figura {
    private final double radio;
    public Circulo(double radio) { super("Círculo"); this.radio = radio; }
    @Override public double calcularArea()      { return Math.PI * radio * radio; }
    @Override public double calcularPerimetro() { return 2 * Math.PI * radio; }
}

public class Rectangulo extends Figura {
    private final double base, altura;
    public Rectangulo(double base, double altura) { super("Rectángulo"); this.base = base; this.altura = altura; }
    @Override public double calcularArea()      { return base * altura; }
    @Override public double calcularPerimetro() { return 2 * (base + altura); }
}
```

```java
// Figura f = new Figura("x");   // ❌ ERROR: Figura es abstracta, no se puede instanciar
Figura[] figuras = { new Circulo(3), new Rectangulo(4, 5) };
for (Figura f : figuras) f.describir();   // polimorfismo
```

Claves:
- `abstract class` → **no se puede hacer `new`**.
- Un método `abstract` **no tiene cuerpo** y **obliga** a las hijas a implementarlo.
- Si una hija no implementa todos los abstractos, ella también tiene que ser `abstract`.
- `describir()` llama a métodos que **todavía no existen**: el padre escribe el algoritmo general y las hijas completan los pasos.

### 13.3 Interfaz: un contrato puro

Una interfaz dice **QUÉ** se tiene que saber hacer, **no CÓMO**:

```java
public interface Pagable {
    boolean pagar(double monto);   // public abstract por defecto
    boolean estaDisponible();
}

public class TarjetaCredito implements Pagable {   // "firma el contrato"
    private double limite;
    public TarjetaCredito(double limite) { this.limite = limite; }

    @Override public boolean pagar(double monto) {
        if (monto > limite) return false;
        limite -= monto;
        return true;
    }
    @Override public boolean estaDisponible() { return limite > 0; }
}
```

- Se usa `implements` (no `extends`).
- **Una clase puede implementar MUCHAS interfaces** (esa es la salida de Java a la herencia múltiple):

```java
public class Pato extends Ave implements Nadable, Volable { ... }
```

- Desde Java 8 puede tener métodos `default` (con cuerpo) y `static`.
- Sus "atributos" son siempre **constantes** (`public static final`): una interfaz **no guarda estado**.

### 13.4 ¿Cuál elijo?

| | Clase abstracta | Interfaz |
|---|---|---|
| Relación | **"es un"** (identidad) | **"es capaz de"** (capacidad) |
| ¿Cuántas puedo usar? | Una (`extends`) | Todas las que quiera (`implements`) |
| ¿Guarda estado (atributos)? | Sí | No (solo constantes) |
| ¿Constructores? | Sí | No |

> **Regla práctica:** empezá por **interfaz**; usá clase abstracta solo cuando haya **estado o código realmente compartido**.

### 🧠 Preguntas escondidas

<details>
<summary>1. ¿Se puede hacer <code>new</code> de una clase abstracta?</summary>

No. Solo de sus subclases concretas.
</details>

<details>
<summary>2. ¿Tiene constructor una clase abstracta? ¿Para qué, si no se puede instanciar?</summary>

Sí. Lo llaman las hijas con `super(...)` para inicializar la parte común.
</details>

<details>
<summary>3. ¿Cuántas clases puede extender una clase y cuántas interfaces puede implementar?</summary>

Una sola clase; todas las interfaces que quiera.
</details>

<details>
<summary>4. Una hija de <code>Figura</code> no implementa <code>calcularArea()</code>. ¿Qué pasa?</summary>

No compila, salvo que esa hija también se declare `abstract`.
</details>

---

## 14. Cuándo NO heredar: composición

La herencia es la relación **más fuerte** entre dos clases: la hija queda atada al padre para siempre. Por eso la regla de la industria es:

> **Preferí composición antes que herencia.**

```java
// ❌ Herencia forzada: ¿un Auto ES UN Motor? No.
public class Auto extends Motor { ... }

// ✅ Composición: un Auto TIENE UN Motor.
public class Auto {
    private final Motor motor;

    public Auto(Motor motor) { this.motor = motor; }

    public void arrancar() {
        motor.encender();   // le delega el trabajo al motor
    }
}
```

Tres formas de "contener" otros objetos (de más débil a más fuerte). La pregunta que decide es: **si destruyo el todo, ¿la parte sigue existiendo?**

| Relación | Ejemplo | ¿La parte sobrevive? |
|---|---|---|
| **Asociación** | Profesor ↔ Curso | Sí, cada uno vive por su cuenta; solo se conocen |
| **Agregación** | Equipo → Jugadores | Sí, los jugadores existían antes y siguen si el equipo se disuelve |
| **Composición** | Casa → Habitaciones | **No**: la casa crea sus habitaciones y mueren con ella |

### 🧠 Preguntas escondidas

<details>
<summary>1. ¿"es un" o "tiene un"? Biblioteca – Libro.</summary>

**Tiene un** (muchos): una biblioteca tiene libros. Es agregación (los libros existen sin la biblioteca).
</details>

<details>
<summary>2. ¿"es un" o "tiene un"? LibroDigital – Libro.</summary>

**Es un**: un libro digital es un libro → herencia.
</details>

---

## 15. Arrays de objetos + herencia

Un array de objetos **no guarda objetos, guarda referencias**:

```java
Persona[] personas = new Persona[3];   // ⚠️ crea 3 casillas en null, NO 3 personas
personas[0] = new Persona("Laura", 28);   // recién acá existe una persona
// personas[1].getNombre();   // 💥 NullPointerException: la casilla 1 sigue en null
```

Son **dos pasos**: crear el array y crear cada objeto.

Lo poderoso: un array del **padre** puede guardar **hijas de cualquier tipo**:

```java
Empleado[] nomina = {
    new Empleado("Ana", 800000),
    new Gerente("Luis", 1500000, 400000),
    new Vendedor("Sofía", 700000, 2500000)
};

for (Empleado e : nomina) {
    System.out.println(e + " cobra " + e.calcularSalario());   // cada uno calcula a su manera
}
```

Un solo bucle, **sin `instanceof` ni casteos**. Eso es polimorfismo en acción.

Recordá también:
- Sobrescribí `toString()` en clases que guardes en arrays (si no, imprimís `Persona@1b6d3586`).
- Al buscar, comprobá `p != null` **antes** de usar `p`.
- `a[2] = a[0]` **no copia** el objeto: deja dos flechas al mismo objeto.

---

## 16. Errores típicos de principiante

| Error | Qué pasa | Cómo se arregla |
|---|---|---|
| `public void Producto(...)` | No es constructor, es un método común. El objeto no se inicializa | Sacar el `void` |
| `nombre = nombre;` | El atributo queda en `null` | `this.nombre = nombre;` |
| Hija sin `super(...)` y padre sin constructor vacío | Error de compilación | Llamar `super(argumentos)` en la 1ª línea |
| Sobrescribir cambiando los parámetros | Se crea un método nuevo en silencio | Usar siempre `@Override` |
| Castear sin `instanceof` | `ClassCastException` | `if (v instanceof Auto a) {...}` |
| Heredar sin que haya "es un" | Jerarquías absurdas | Composición |
| Confundir sobrecarga y sobrescritura | Se espera polimorfismo y no ocurre | Sobrecarga = misma clase, firmas distintas; sobrescritura = hija, misma firma |
| Atributos `public` | Cualquiera los rompe | `private` + métodos que validen |
| `new Persona[3]` y usar `personas[0]` sin llenarlo | `NullPointerException` | Crear cada objeto con `new` |
| Comparar objetos con `==` | Compara direcciones, no contenido | `equals()` |

---

## 17. Glosario rápido

| Término | Significado simple |
|---|---|
| **Clase** | Molde que define atributos y métodos |
| **Objeto / instancia** | Una "cosa" concreta creada con `new` |
| **Atributo** | Dato que tiene un objeto |
| **Método** | Acción que sabe hacer un objeto |
| **Constructor** | Bloque que se ejecuta al crear el objeto; mismo nombre que la clase, sin retorno |
| **`this`** | "Yo mismo": el objeto actual |
| **`super`** | "Mi padre": la superclase |
| **Encapsulamiento** | Proteger los datos (`private`) y exponer métodos controlados |
| **Herencia** | Una clase recibe lo de otra con `extends` ("es un") |
| **Superclase / subclase** | Padre / hija |
| **Sobrescritura (`@Override`)** | La hija redefine un método del padre con la misma firma |
| **Sobrecarga** | Varios métodos con el mismo nombre y distintos parámetros en una clase |
| **Polimorfismo** | Mismo mensaje, distinta respuesta según el objeto real |
| **Clase abstracta** | Molde incompleto; no se instancia |
| **Interfaz** | Contrato de métodos que una clase promete cumplir (`implements`) |
| **Composición** | Una clase "tiene" otra como atributo |
| **Referencia** | Flecha/dirección hacia un objeto |
| **`null`** | Referencia que no apunta a nada |

---

## 18. Ejercicios para hacer vos

> **Cómo trabajarlos:** intentá **solo** primero. Si te trabás más de 15 minutos, mirá la **pista**. Recién al final mirá la **solución** y comparala con la tuya. No importa que no quede idéntica; importa que funcione y que entiendas por qué.
>
> Para compilar y ejecutar desde la terminal (en la carpeta donde guardaste los archivos):
> ```
> javac -encoding UTF-8 *.java
> java NombreDeLaClaseConMain
> ```
>
> 💡 En Windows, el `-encoding UTF-8` evita errores de compilación por los acentos y las ñ de los textos. Si en la consola ves `Ã©` o `�` en lugar de `é`, es solo un tema de cómo la terminal muestra los caracteres: ejecutá `chcp 65001` antes de `java`.

---

### 🟢 Ejercicio 1 — Encapsulamiento y constructores: `Termo`

Creá una clase `Termo` (sí, el del mate 🧉) que:

1. Tenga atributos **privados**: `marca` (String, no puede cambiar nunca → `final`), `capacidadMl` (int, `final`) y `contenidoMl` (int).
2. Tenga un **constructor canónico** `Termo(String marca, int capacidadMl)`:
   - si la marca es `null` o está vacía, usa `"Genérico"`;
   - si la capacidad es menor o igual a 0, usa `1000`;
   - el termo nace **vacío**.
3. Tenga un **constructor de conveniencia** `Termo(String marca)` que use 1000 ml, **delegando con `this(...)`**.
4. Método `boolean cargar(int ml)`: suma agua sin pasarse de la capacidad. Devuelve `false` si `ml <= 0`.
5. Método `boolean cebar(int ml)`: saca agua. Devuelve `false` si `ml <= 0` o si no hay suficiente.
6. Getters de los tres atributos (sin setters).
7. `toString()` que devuelva algo como `Termo Stanley [350/1000 ml]`.
8. Un `main` que pruebe casos válidos e inválidos.

<details>
<summary>💡 Pista</summary>

- Para "no pasarse", usá `Math.min(capacidadMl, contenidoMl + ml)`.
- El constructor de 1 parámetro solo tiene una línea: `this(marca, 1000);`.
- Como `marca` es `final`, tenés que asignarla **una sola vez** en el constructor canónico: corregí el parámetro antes y después asignalo.
</details>

<details>
<summary>✅ Solución sugerida</summary>

```java
public class Termo {
    private final String marca;
    private final int capacidadMl;
    private int contenidoMl;   // arranca en 0 por defecto → nace vacío

    public Termo(String marca) {
        this(marca, 1000);   // delega en el canónico
    }

    public Termo(String marca, int capacidadMl) {
        if (marca == null || marca.isBlank()) {
            System.out.println("Marca inválida, se usó \"Genérico\".");
            marca = "Genérico";
        }
        if (capacidadMl <= 0) {
            System.out.println("Capacidad inválida, se usó 1000 ml.");
            capacidadMl = 1000;
        }
        this.marca = marca;
        this.capacidadMl = capacidadMl;
    }

    public boolean cargar(int ml) {
        if (ml <= 0) {
            return false;
        }
        contenidoMl = Math.min(capacidadMl, contenidoMl + ml);
        return true;
    }

    public boolean cebar(int ml) {
        if (ml <= 0 || ml > contenidoMl) {
            return false;
        }
        contenidoMl -= ml;
        return true;
    }

    public String getMarca() { return marca; }
    public int getCapacidadMl() { return capacidadMl; }
    public int getContenidoMl() { return contenidoMl; }

    @Override
    public String toString() {
        return "Termo " + marca + " [" + contenidoMl + "/" + capacidadMl + " ml]";
    }

    public static void main(String[] args) {
        Termo t = new Termo("Stanley");
        System.out.println(t);                                   // Termo Stanley [0/1000 ml]
        System.out.println("¿Cargó 1500? " + t.cargar(1500));    // true, pero queda en 1000
        System.out.println(t);                                   // Termo Stanley [1000/1000 ml]
        System.out.println("¿Cebó 50? " + t.cebar(50));          // true
        System.out.println("¿Cebó 5000? " + t.cebar(5000));      // false, no alcanza
        System.out.println("¿Cargó -3? " + t.cargar(-3));        // false
        System.out.println(t);                                   // Termo Stanley [950/1000 ml]

        Termo raro = new Termo("", -10);                         // avisa dos veces
        System.out.println(raro);                                // Termo Genérico [0/1000 ml]
    }
}
```

**Qué tenés que mirar:** ningún camino deja el termo con más agua que su capacidad ni con contenido negativo. Eso es encapsulamiento de verdad: la regla vive **adentro** del objeto.
</details>

---

### 🟡 Ejercicio 2 — Herencia, `super` y `@Override`: Biblioteca

1. Clase padre `Libro` con atributos privados `titulo` y `autor` (finales), constructor que valide que no sean vacíos (si lo son, usa `"Desconocido"`), getters, un método `double calcularCostoPrestamo(int dias)` que devuelva `dias * 100`, y `toString()` → `"Título" de Autor`.
2. Clase `LibroFisico extends Libro` con un atributo `boolean tapaDura`. Su costo es **el del padre + 500** si es tapa dura (usá `super.calcularCostoPrestamo(dias)`).
3. Clase `LibroDigital extends Libro` con `double tamanioMb`. Su costo es **la mitad** del del padre (los digitales son más baratos).
4. Sobrescribí `toString()` en las hijas reutilizando el del padre: `super.toString() + " [Físico, tapa dura]"`, etc.
5. En un `main`, armá un `Libro[]` con los tres tipos, recorrelo **una sola vez** y mostrá el costo de prestar cada uno por 7 días, y el total. **Sin `instanceof` y sin casteos.**

<details>
<summary>💡 Pista</summary>

- La primera línea de los constructores de las hijas es `super(titulo, autor);`.
- En `LibroDigital`: `return super.calcularCostoPrestamo(dias) / 2;`.
- Para el operador ternario en `toString`: `(tapaDura ? "tapa dura" : "tapa blanda")`.
</details>

<details>
<summary>✅ Solución sugerida</summary>

```java
// Libro.java
public class Libro {
    private final String titulo;
    private final String autor;

    public Libro(String titulo, String autor) {
        if (titulo == null || titulo.isBlank()) titulo = "Desconocido";
        if (autor == null || autor.isBlank()) autor = "Desconocido";
        this.titulo = titulo;
        this.autor = autor;
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }

    public double calcularCostoPrestamo(int dias) {
        return dias * 100;
    }

    @Override
    public String toString() {
        return "\"" + titulo + "\" de " + autor;
    }
}
```

```java
// LibroFisico.java
public class LibroFisico extends Libro {
    private final boolean tapaDura;

    public LibroFisico(String titulo, String autor, boolean tapaDura) {
        super(titulo, autor);           // primera línea, obligatoria
        this.tapaDura = tapaDura;
    }

    @Override
    public double calcularCostoPrestamo(int dias) {
        double base = super.calcularCostoPrestamo(dias);   // reutiliza al padre
        return tapaDura ? base + 500 : base;
    }

    @Override
    public String toString() {
        return super.toString() + " [Físico, " + (tapaDura ? "tapa dura" : "tapa blanda") + "]";
    }
}
```

```java
// LibroDigital.java
public class LibroDigital extends Libro {
    private final double tamanioMb;

    public LibroDigital(String titulo, String autor, double tamanioMb) {
        super(titulo, autor);
        this.tamanioMb = tamanioMb < 0 ? 0 : tamanioMb;
    }

    @Override
    public double calcularCostoPrestamo(int dias) {
        return super.calcularCostoPrestamo(dias) / 2;
    }

    @Override
    public String toString() {
        return super.toString() + " [Digital, " + tamanioMb + " MB]";
    }
}
```

```java
// MainBiblioteca.java
public class MainBiblioteca {
    public static void main(String[] args) {
        Libro[] catalogo = {
            new Libro("Rayuela", "Cortázar"),
            new LibroFisico("Ficciones", "Borges", true),
            new LibroDigital("El Aleph", "Borges", 2.5)
        };

        double total = 0;
        for (Libro l : catalogo) {                      // un solo bucle
            double costo = l.calcularCostoPrestamo(7);  // cada uno calcula a su manera
            total += costo;
            System.out.println(l + " → $" + costo);
        }
        System.out.println("TOTAL → $" + total);
    }
}
// "Rayuela" de Cortázar → $700.0
// "Ficciones" de Borges [Físico, tapa dura] → $1200.0
// "El Aleph" de Borges [Digital, 2.5 MB] → $350.0
// TOTAL → $2250.0
```

**Qué tenés que mirar:** el bucle nunca pregunta "¿qué tipo de libro sos?". Si mañana agregás `Audiolibro extends Libro`, el `main` sigue funcionando igual.
</details>

---

### 🔴 Ejercicio 3 — Clase abstracta + interfaz + polimorfismo: Veterinaria

1. Creá la interfaz `Vacunable` con el método `void vacunar()` y `boolean estaVacunado()`.
2. Creá la clase **abstracta** `Mascota` con:
   - atributos privados `nombre` (final) y `edad`;
   - constructor que valide (nombre vacío → `"Sin nombre"`, edad negativa → `0`);
   - método **abstracto** `String hacerSonido()`;
   - método **abstracto** `double calcularCostoConsulta()`;
   - método concreto `void presentarse()` que imprima: `Soy <nombre>, tengo <edad> años y hago <sonido>`.
3. `Perro extends Mascota implements Vacunable`: consulta $5000; sonido `"¡Guau!"`.
4. `Gato extends Mascota implements Vacunable`: consulta $4000; sonido `"¡Miau!"`.
5. `Pez extends Mascota` (**no** es vacunable): consulta $1500; sonido `"..."`.
6. En el `main`:
   - Armá un `Mascota[]` con un perro, un gato y un pez. Recorrelo, que cada uno se presente y sumá el costo total de consultas.
   - Después, vacuná **solo** a las que sean `Vacunable`, usando `instanceof` con pattern matching, y mostrá el resultado.
7. **Pregunta para pensar:** ¿podés hacer `new Mascota(...)`? ¿Por qué?

<details>
<summary>💡 Pista</summary>

- `presentarse()` puede llamar a `hacerSonido()` aunque sea abstracto: en ejecución se va a usar la versión de la hija (eso es polimorfismo).
- El perro y el gato necesitan un atributo `private boolean vacunado;` para cumplir la interfaz.
- `if (m instanceof Vacunable v) { v.vacunar(); }`
</details>

<details>
<summary>✅ Solución sugerida</summary>

```java
// Vacunable.java
public interface Vacunable {
    void vacunar();
    boolean estaVacunado();
}
```

```java
// Mascota.java
public abstract class Mascota {
    private final String nombre;
    private int edad;

    protected Mascota(String nombre, int edad) {
        if (nombre == null || nombre.isBlank()) nombre = "Sin nombre";
        if (edad < 0) edad = 0;
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }

    public abstract String hacerSonido();
    public abstract double calcularCostoConsulta();

    public void presentarse() {
        System.out.println("Soy " + nombre + ", tengo " + edad + " años y hago " + hacerSonido());
    }
}
```

```java
// Perro.java
public class Perro extends Mascota implements Vacunable {
    private boolean vacunado;

    public Perro(String nombre, int edad) { super(nombre, edad); }

    @Override public String hacerSonido() { return "¡Guau!"; }
    @Override public double calcularCostoConsulta() { return 5000; }

    @Override public void vacunar() { vacunado = true; }
    @Override public boolean estaVacunado() { return vacunado; }
}
```

```java
// Gato.java
public class Gato extends Mascota implements Vacunable {
    private boolean vacunado;

    public Gato(String nombre, int edad) { super(nombre, edad); }

    @Override public String hacerSonido() { return "¡Miau!"; }
    @Override public double calcularCostoConsulta() { return 4000; }

    @Override public void vacunar() { vacunado = true; }
    @Override public boolean estaVacunado() { return vacunado; }
}
```

```java
// Pez.java
public class Pez extends Mascota {
    public Pez(String nombre, int edad) { super(nombre, edad); }

    @Override public String hacerSonido() { return "..."; }
    @Override public double calcularCostoConsulta() { return 1500; }
}
```

```java
// MainVeterinaria.java
public class MainVeterinaria {
    public static void main(String[] args) {
        // Mascota m = new Mascota("X", 1);   // ❌ no compila: Mascota es abstracta

        Mascota[] pacientes = { new Perro("Firulais", 5), new Gato("Michi", 3), new Pez("Nemo", 1) };

        double total = 0;
        for (Mascota m : pacientes) {
            m.presentarse();                    // polimorfismo
            total += m.calcularCostoConsulta();
        }
        System.out.println("Costo total de consultas: $" + total);

        System.out.println("--- Vacunación ---");
        for (Mascota m : pacientes) {
            if (m instanceof Vacunable v) {
                v.vacunar();
                System.out.println(m.getNombre() + " vacunado: " + v.estaVacunado());
            } else {
                System.out.println(m.getNombre() + " no se vacuna.");
            }
        }
    }
}
// Soy Firulais, tengo 5 años y hago ¡Guau!
// Soy Michi, tengo 3 años y hago ¡Miau!
// Soy Nemo, tengo 1 años y hago ...
// Costo total de consultas: $10500.0
// --- Vacunación ---
// Firulais vacunado: true
// Michi vacunado: true
// Nemo no se vacuna.
```

**Respuesta a la pregunta 7:** no se puede, porque `Mascota` es `abstract`: es un concepto incompleto (¿qué sonido hace "una mascota"?). Solo se instancian sus hijas concretas.

**Qué tenés que mirar:** `Mascota` aporta lo **común** (nombre, edad, `presentarse`) → clase abstracta. `Vacunable` es una **capacidad** que solo algunos tienen → interfaz. Esa es exactamente la diferencia de la sección 13.4.
</details>

---

¡Listo! Si todo esto te cerró, ya entendés el corazón de la POO en Java. Seguí con el documento `02-resumen-curso-completo.md` para el resto de los temas del curso.
