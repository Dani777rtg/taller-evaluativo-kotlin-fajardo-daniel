package actividad2

// Actividad 2 — Tarifa de envío segura: condicionales + nulabilidad, sin !!

fun costoEnvioBase(subtotal: Int): Int =
    if (subtotal >= 150_000) 0 else 12_000

fun costoEnvioConCupon(subtotal: Int, cupon: String?): Int {
    val base = costoEnvioBase(subtotal)
    val esGratis = cupon?.uppercase() == "ENVIOGRATIS"
    return if (esGratis) 0 else base
}

fun descuentoPremium(subtotal: Int, esPremium: Boolean): Int =
    if (esPremium) (subtotal * 0.10).toInt() else 0

fun imprimirFactura(subtotal: Int, cupon: String?, esClientePremium: Boolean) {
    val envio = costoEnvioConCupon(subtotal, cupon)
    val descuento = descuentoPremium(subtotal, esClientePremium)
    val total = subtotal - descuento + envio

    cupon?.let { println("Cupón aplicado: $it") }
    println("Subtotal: $subtotal")
    println("Descuento: $descuento")
    println("Envío: $envio")
    println("TOTAL: $total")
}

fun main() {
    val subtotal = 180_000
    val cupon: String? = "ENVIOGRATIS"
    val esClientePremium = false

    imprimirFactura(subtotal, cupon, esClientePremium)

    println("--- Mismo pedido sin cupón (cupon = null) ---")
    imprimirFactura(subtotal, null, esClientePremium)

    println("--- Checkpoints ---")
    println("Envío base con 100.000: ${costoEnvioBase(100_000)}")
    println("Envío con cupón null y 100.000: ${costoEnvioConCupon(100_000, null)}")
    println("Descuento premium sobre 180.000: ${descuentoPremium(180_000, true)}")
}
