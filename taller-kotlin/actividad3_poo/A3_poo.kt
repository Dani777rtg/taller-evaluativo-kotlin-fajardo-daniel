package actividad3

// Actividad 3 — Inventario mini: data class, validación de estado y copy()

data class Producto(
    val nombre: String,
    val precio: Int,
    var stock: Int // var porque vender() y reponer() lo cambian
)

fun Producto.vender(cantidad: Int): Boolean {
    if (cantidad <= 0) return false
    if (cantidad > stock) return false
    stock -= cantidad
    return true
}

fun Producto.reponer(cantidad: Int): Boolean {
    if (cantidad <= 0) return false
    stock += cantidad
    return true
}

val Producto.valorInventario: Int get() = precio * stock

fun main() {
    // Paso 3.5 — copy() no toca el original
    val original = Producto("Teclado", 120_000, 15)
    val enOferta = original.copy(precio = 95_000)
    println(original)
    println(enOferta)

    // Paso 3.6 — Jornada del inventario
    val inventario = mutableListOf(
        Producto("Teclado", 120_000, 15),
        Producto("Mouse", 45_000, 30),
        Producto("Monitor", 850_000, 4)
    )

    println("Vender 3 teclados: ${inventario[0].vender(3)}")
    println("Vender 50 mouse: ${inventario[1].vender(50)}") // debe fallar
    println("Reponer 2 monitores: ${inventario[2].reponer(2)}")
    println("Reponer -1 monitores: ${inventario[2].reponer(-1)}") // debe fallar

    inventario.forEach {
        println("${it.nombre}: stock=${it.stock}, valor=${it.valorInventario}")
    }

    val total = inventario.sumOf { it.valorInventario }
    println("Valor total del inventario: $total")
}
