package cl.iplacex.restaurantapp.model

class ItemMesa(
    val itemMenu: ItemMenu,
    var cantidad: Int
) {
    fun calcularSubtotal(): Int {
        val cantidadValida = if (cantidad < 0) 0 else cantidad
        return itemMenu.precio * cantidadValida
    }
}
