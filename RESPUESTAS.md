# Cuestionario de comprensión — Taller Evaluativo Kotlin (Unit 1 y Unit 2)

**Estudiante:** Daniel Fajardo Basallo · **Código:** 35757

> El enunciado operativo (Taller_Clase03.md) remite a un .docx con las 15 preguntas que no está en la carpeta compartida del curso. Respondo 15 preguntas siguiendo las áreas y temas que indica la tabla del enunciado (3 por sección).

## Básicos

**1. ¿Qué diferencia hay entre `val` y `var`?**
`val` es una referencia de solo lectura: se asigna una vez y no se puede reasignar. `var` sí se puede reasignar. Uso `val` por defecto y `var` solo cuando el valor cambia, como `stock` en la Actividad 3.

**2. ¿Cómo infiere Kotlin los tipos? Da ejemplos.**
Mira el valor con el que inicializo la variable: `10` es `Int`, `10L` es `Long`, `1.68` es `Double`, `"Ana"` es `String`. El tipo queda fijo; no puedo luego asignarle un texto a un `Int`.

**3. ¿Qué son las plantillas de cadena?**
Meter valores dentro de un texto con `$variable` o `${expresion}`.
```kotlin
"$nombre tiene $edad años y un IMC de ${"%.2f".format(imc)}"
```

## Condicionales

**4. ¿Qué significa que `if` sea una expresión?**
Que devuelve un valor y se puede asignar directo, sin variable temporal:
```kotlin
fun costoEnvioBase(subtotal: Int): Int = if (subtotal >= 150_000) 0 else 12_000
```

**5. ¿Cuándo usar `when` en vez de varios `if`?**
Cuando hay varios casos sobre lo mismo, como los rangos del IMC. Queda más claro y, usado como expresión, el compilador obliga a cubrir todos los casos.

**6. ¿Qué pasa si un `when` usado como expresión no cubre todos los casos?**
No compila: `'when' expression must be exhaustive`. Hay que agregar `else` o cubrir todas las opciones (con un `enum` o `sealed class` se puede sin `else`).

## Nulabilidad

**7. ¿Qué hace `?.`?**
Llamada segura: si el valor es null, no ejecuta y devuelve null. En la Actividad 2, `cupon?.uppercase()` no se cae si no hay cupón.

**8. ¿Qué hacen `?:` y `let`?**
`?:` (Elvis) da un valor por defecto si lo de la izquierda es null. `let` ejecuta un bloque solo si el valor no es null:
```kotlin
cupon?.let { println("Cupón aplicado: $it") }
```

**9. ¿Por qué no usar `!!`?**
Porque si el valor es null lanza `NullPointerException` y la app se cierra. Quita la protección que da el compilador. En el taller no hay ningún `!!`.

## POO

**10. ¿Qué genera automáticamente una `data class`?**
`equals()`, `hashCode()`, `toString()`, `copy()` y las funciones `componentN()` para desestructurar. Por eso `println(original)` imprime `Producto(nombre=Teclado, precio=120000, stock=15)` sin escribir nada.

**11. ¿Para qué sirve `copy()`?**
Para crear un objeto nuevo cambiando solo algunos campos, sin tocar el original. `original.copy(precio = 95_000)` deja el original en 120.000. Es clave para manejar estado inmutable en Android (por ejemplo un `UiState`).

**12. ¿Qué es una `sealed class` y para qué sirve?**
Una clase con un conjunto cerrado de subtipos conocidos en compilación. Sirve para modelar estados que son excluyentes:
```kotlin
sealed class UiState {
    object Cargando : UiState()
    data class Exito(val productos: List<Producto>) : UiState()
    data class Error(val mensaje: String) : UiState()
}
```
Un `when` sobre ella no necesita `else` si cubre los tres casos.

## Lambdas

**13. ¿Qué es `it` en una lambda?**
El nombre implícito del parámetro cuando la lambda recibe uno solo: en `{ it.disponible }`, `it` es cada `Producto`.

**14. ¿Qué es una función de orden superior (HOF)?**
Una función que recibe otra función como parámetro o la devuelve. `filtrarProductos` recibe `criterio: (Producto) -> Boolean`, así que la misma función sirve para disponibles, económicos o caros sin cambiar su código.

**15. ¿Qué es una extension function?**
Una función que se le "agrega" a un tipo existente sin heredar ni modificarlo. En el taller: `fun Producto.vender(...)`, la propiedad `val Producto.valorInventario` y `fun <T> List<T>.contarSi(...)`, que funciona para listas de cualquier tipo.
