package com.example.a02_sexagenariochino

object LogicaCalculo {
    private const val CICLO_COMPLETO = 60
    private const val ANIO_BASE = 1924

    private val animales = listOf(
        "Rata", "Buey", "Tigre", "Conejo", "Dragón", "Serpiente",
        "Caballo", "Cabra", "Mono", "Gallo", "Perro", "Cerdo"
    )

    private val elementos = listOf(
        "Madera", "Madera", "Fuego", "Fuego", "Tierra", "Tierra",
        "Metal", "Metal", "Agua", "Agua"
    )

    fun calcularElementoYAnimal(anio: Int): Pair<String, String> {
        // Calcular posición en el ciclo de 60 años
        var posicion = (anio - ANIO_BASE) % CICLO_COMPLETO
        if (posicion < 0) posicion += CICLO_COMPLETO // Manejar años anteriores a 1924

        // Calcular elemento (ciclo de 10 años)
        val elemento = elementos[posicion % elementos.size]

        // Calcular animal (ciclo de 12 años)
        val animal = animales[posicion % animales.size]

        return Pair(elemento, animal)
    }
}

