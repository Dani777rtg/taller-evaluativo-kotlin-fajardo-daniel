package actividad4

// Actividad 4 — Filtro flexible: función de orden superior que recibe una lambda

data class Producto(val nombre: String, val precio: Int, val disponible: Boolean)

val catalogo = listOf(
    Producto("Teclado", 120_000, true),
    Producto("Mouse", 45_000, true),
    Producto("Monitor", 850_000, false),
    Producto("Cable USB", 15_000, true),
    Producto("Webcam", 95_000, false)
)

// El criterio llega de afuera: la función no tiene ningún if de negocio adentro
fun filtrarProductos(
    productos: List<Producto>,
    criterio: (Producto) -> Boolean
): List<Producto> = productos.filter(criterio)

// HOF propia, genérica y como extension function
fun <T> List<T>.contarSi(criterio: (T) -> Boolean): Int = count(criterio)

fun main() {
    println("Tamaño del catálogo: ${catalogo.size}")

    val disponibles = filtrarProductos(catalogo) { it.disponible }
    val economicos = filtrarProductos(catalogo) { it.precio < 100_000 }
    val caros = filtrarProductos(catalogo) { it.precio >= 100_000 }

    println("Disponibles: ${disponibles.map { it.nombre }}")
    println("Económicos: ${economicos.map { it.nombre }}")
    println("Caros: ${caros.map { it.nombre }}")

    val ofertas = filtrarProductos(catalogo) { it.disponible && it.precio < 100_000 }
    println("Ofertas: ${ofertas.map { it.nombre }}")

    println("Disponibles: ${catalogo.contarSi { it.disponible }}")
    println("Baratos: ${catalogo.contarSi { it.precio < 50_000 }}")
}
