package com.example.maquinaexpendedora

import androidx.core.graphics.component1
import androidx.core.graphics.component2

class MaquinaExpendedora {
    // Productos disponibles (id to Pair(nombre, precio))

    private val productos = mapOf<Int, Pair<String, Int>>(
        1 to Pair("Agua", 100),
        2 to Pair("Refresco", 200),
        3 to Pair("Snack", 150),
        4 to Pair("Chocolate", 120),
        5 to Pair("Café", 180)
    )

    // Monedas aceptadas (ordenadas de mayor a menor para facilitar el cálculo del cambio)
    private val monedasAceptadas = listOf(200, 100, 50, 10, 5)



    /**
     * Procesa la compra de un producto
     * @param monedasInsertadas Lista de monedas insertadas por el usuario
     * @param idProducto ID del producto seleccionado
     * @return Pair con el resultado (mensaje) y el cambio (lista de monedas)
     */



    fun comprarProducto(monedasInsertadas: List<Int>, idProducto: Int): Pair<String, List<Int>> {
        // Validar monedas
        val monedasInvalidas = monedasInsertadas.any { it !in monedasAceptadas }
        if (monedasInvalidas) {
            return "Error: Monedas no válidas" to monedasInsertadas
        }

        // Verificar si el producto existe
        val producto = productos[idProducto]
        if (producto == null) {
            return "Error: Producto no existe" to monedasInsertadas
        }

        val (nombreProducto, precio) = producto
        val totalInsertado = monedasInsertadas.sum()

        // Verificar si el dinero es suficiente
        if (totalInsertado < precio) {
            return "Error: Dinero insuficiente" to monedasInsertadas
        }

        // Calcular cambio
        val cambio = calcularCambio(totalInsertado - precio)

        // Retornar éxito
        return "Producto: $nombreProducto" to cambio
    }



    /**
     * Calcula el cambio con el menor número de monedas posibles
     * @param cantidad Cantidad a devolver
     * @return Lista de monedas para el cambio (vacía si no hay cambio)
     */



    private fun calcularCambio(cantidad: Int): List<Int> {
        if (cantidad <= 0) return emptyList()

        var resto = cantidad
        val cambio = mutableListOf<Int>()

        for (moneda in monedasAceptadas) {
            while (resto >= moneda) {
                cambio.add(moneda)
                resto -= moneda
            }
        }

        return cambio
    }
}