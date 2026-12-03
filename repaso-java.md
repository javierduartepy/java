# Repaso Java: trampas típicas de examen

## 0. Cómo leer el resultado

| Ves | Significa |
|---|---|
| `error: ...` / `compilation failed` | **No compila** |
| `Exception in thread "main" java.lang.X` | Compila, pero **lanza X al ejecutarse** |
| JShell: `algo ==> valor` | JShell te lo muestra solo; **el programa no lo imprime** |
| Texto sin `==>` | Lo que **imprime** el programa |

---

## 1. Strings

- **Inmutables**: `toUpperCase`, `trim`, `replace`, `concat`, `substring` **devuelven uno nuevo**; el original no cambia.
  ```java
  String s = "hola";
  s.toUpperCase();          // se pierde
  System.out.println(s);    // hola
  ```
- `StringBuilder` **sí** es mutable: `sb.append("x")` modifica `sb`.
- `==` compara **referencias**; `equals` compara **contenido**.
  ```java
  String a = "hola", b = "hola";
  a == b                    // true  (mismo literal, pool)
  new String("hola") == a   // false (objeto nuevo)
  new String("hola").equals(a) // true
  ```
- Concatenación de izquierda a derecha:
  ```java
  "1" + 2 + 3   // "123"
  1 + 2 + "3"   // "33"
  ```
- `substring(1, 3)`: el final **no se incluye**. `"hola".substring(1,3)` → `"ol"`.
- Largo: arreglo `arr.length`, String `s.length()`, lista `lista.size()`.

## 2. Operadores

- `x++` usa el valor y **después** suma; `++x` suma y **después** usa.
  ```java
  int x = 5;
  int y = x++ + ++x;   // 5 + 7 = 12, x termina en 7
  ```
- División entera: `5 / 2` → `2`. Con decimal: `5 / 2.0` → `2.5`.
- `-5 % 2` → `-1` (el signo es el del primero).
- `int / 0` → `ArithmeticException`. `double / 0` → `Infinity` (sin error).
- `'a' + 1` → `98` (char se suma como número).
- `byte b = 10; b = b + 1;` → **no compila** (`b + 1` es int). `b += 1;` **sí** compila.
- `long l = 10; int i = l;` → **no compila** (falta cast).

## 3. Wrappers

- `Integer a = 127, b = 127; a == b` → `true` (cache de -128 a 127).
- `Integer a = 128, b = 128; a == b` → `false`. Con `equals` → `true`.
- `Integer n = null; int m = n;` → `NullPointerException`.

## 4. Variables y flujo

- Variable **local** sin inicializar y usada → **no compila**.
- Atributos y arreglos tienen valor por defecto: `0`, `false`, `null`.
- Código después de `return` / `break` → **no compila** (unreachable).
- `switch` **sin `break`** sigue ejecutando los `case` de abajo (fall-through).

## 5. Herencia y polimorfismo

```java
Padre p = new Hija();
```
- Método **sobrescrito** → se ejecuta el de **Hija** (objeto real).
- **Atributo** con el mismo nombre → se usa el de **Padre** (tipo de la variable).
- Método **static** → el de **Padre** (no hay polimorfismo con static).
- Método que **solo existe en Hija** → `p.soloHija()` **no compila**.
- Método `private` → no se sobrescribe.
- **Sobrecarga** (mismo nombre, otros parámetros): se elige al compilar, según el **tipo declarado**.
- Cast incorrecto: `Perro p = (Perro) new Animal();` → `ClassCastException`.
- Cast entre clases no relacionadas → **no compila**.
- `new ClaseAbstracta()` o `new Interfaz()` → **no compila**.
- Atributos de una interfaz son `public static final`.

## 6. Constructores

- Primero se ejecuta el constructor del **padre** y después el del hijo.
- Si no escribís `super(...)`, Java pone `super()` solo.
- Si el padre **no tiene constructor vacío** y el hijo no llama a `super(algo)` → **no compila**.
- `this(...)` o `super(...)` tiene que ser la **primera línea**.

## 7. Excepciones

- **Checked** (`Exception`, `IOException`, `SQLException`...): hay que hacer `try/catch` o `throws`; si no → **no compila**.
- **Unchecked** (`RuntimeException` y sus hijas: `NullPointerException`, `ArithmeticException`, `ArrayIndexOutOfBoundsException`, `ClassCastException`, `NumberFormatException`...): no obligan a nada.
- `catch` del padre antes que el del hijo → **no compila**:
  ```java
  catch (Exception e) {...}
  catch (IOException e) {...}   // inalcanzable
  ```
- `finally` **siempre** se ejecuta, aunque haya `return` en el `try`.
- Si `finally` tiene `return`, ese valor **pisa** al del `try`.
- `Integer.parseInt("abc")` → `NumberFormatException`.

## 8. Arreglos

- `int[] a = new int[3];` → posiciones `0, 1, 2`. `a[3]` → `ArrayIndexOutOfBoundsException`.
- `String[] s = new String[2]; s[0].length()` → `NullPointerException` (vale `null`).
- `main` sin argumentos: `args.length == 0`, entonces `args[0]` lanza excepción.

## 9. Colecciones

- `List.of(...)` es **inmutable**: `add`/`remove` → `UnsupportedOperationException`.
- `Arrays.asList(...)`: `set` funciona, `add`/`remove` → `UnsupportedOperationException`.
- En `List<Integer>`, `lista.remove(1)` borra el **índice 1**, no el número 1. Para borrar el número: `lista.remove(Integer.valueOf(1))`.
- Modificar una lista **mientras** la recorrés con `for-each` → `ConcurrentModificationException`. Usá `Iterator.remove()`.
- `HashSet` no guarda repetidos ni garantiza orden; `TreeSet` ordena; `LinkedHashSet` mantiene el orden de inserción.
- Para que `HashSet`/`HashMap` detecten repetidos en tus clases, hay que sobrescribir **`equals` y `hashCode`**.
- `map.get(claveInexistente)` → `null`.

## 10. static

- Desde `main` (static) **no** podés usar atributos/métodos no static sin un objeto → **no compila**.
- Un atributo `static` es **compartido** por todos los objetos.

## 11. Hilos

- `hilo.start()` crea un hilo nuevo; `hilo.run()` lo ejecuta en el **mismo** hilo (no hay concurrencia).
- Llamar `start()` dos veces → `IllegalThreadStateException`.
- Con varios hilos, el orden de lo que se imprime **puede cambiar** entre ejecuciones.
