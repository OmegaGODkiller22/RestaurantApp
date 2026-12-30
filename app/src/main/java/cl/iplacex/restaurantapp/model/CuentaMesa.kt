package cl.iplacex.restaurantapp.model

class CuentaMesa(
    val mesa: Int,
    var aceptaPropina: Boolean = true
) {
    private val _items: MutableList<ItemMesa> = mutableListOf()
    val items: List<ItemMesa>
        get() = _items

    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
        val existente = _items.find { it.itemMenu.nombre == itemMenu.nombre }
        if (existente != null) {
            existente.cantidad = cantidad
        } else {
            _items.add(ItemMesa(itemMenu, cantidad))
        }
    }

    fun agregarItem(itemMesa: ItemMesa) {
        agregarItem(itemMesa.itemMenu, itemMesa.cantidad)
    }

    fun calcularTotalSinPropina(): Int =
        _items.sumOf { it.calcularSubtotal() }

    fun calcularPropina(porcentaje: Double = 0.10): Int =
        if (aceptaPropina) (calcularTotalSinPropina() * porcentaje).toInt() else 0

    fun calcularTotalConPropina(porcentaje: Double = 0.10): Int =
        calcularTotalSinPropina() + calcularPropina(porcentaje)
}

