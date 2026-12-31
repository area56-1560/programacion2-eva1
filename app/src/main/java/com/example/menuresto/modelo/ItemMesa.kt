package com.example.menuresto.modelo

class ItemMesa(
    val itemMenu: ItemMenu,
    var cantidad: Int
) {
    fun calcularSubtotal(): Int {
        val precioLimpio = itemMenu.precio.filter { it.isDigit() }.toIntOrNull() ?: 0
        return precioLimpio * cantidad
    }
}
