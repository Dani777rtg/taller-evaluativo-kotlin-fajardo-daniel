# Taller Evaluativo Kotlin — Mini-retro

**Daniel Fajardo Basallo · 35757**

Las cuatro actividades compilan y dan la salida esperada (ver `../salidas/`). Para correrlas:
`./gradlew run -Pactividad=actividad1.A1_basicosKt` (cambiando 1/2/3/4 y el nombre del archivo).

## Dificultades

Lo que más me hizo pensar fue no usar `!!` en la Actividad 2. La tentación es escribir `cupon!!.uppercase()`, pero con `cupon?.uppercase() == "ENVIOGRATIS"` la comparación da `false` cuando el cupón es null y el programa sigue solo. También me pasó que `"%.2f".format(imc)` puede salir con coma en vez de punto según el idioma del sistema; lo dejé con `Locale.US` para que siempre salga `22.14`. Y en la Actividad 3 tuve que decidir qué va como `var`: solo `stock`, porque es lo único que cambia.

## Aplicación en Android real

Usaría una `sealed class` para el estado de una pantalla que trae datos de internet: `Cargando`, `Exito(datos)` y `Error(mensaje)`. El ViewModel expone ese estado y la pantalla hace un `when` que, al ser exhaustivo, me obliga a pintar los tres casos. Así no se me olvida mostrar el error o el loading.

## Tres aprendizajes clave

1. El null safety convierte crashes en errores de compilación, y `!!` es apagar esa protección.
2. `data class` + `copy()` permiten cambiar datos sin mutar el original, que es la base del estado en Compose.
3. Una función de orden superior separa el "cómo recorrer" del "qué condición usar", y así una sola función sirve para muchos filtros.
