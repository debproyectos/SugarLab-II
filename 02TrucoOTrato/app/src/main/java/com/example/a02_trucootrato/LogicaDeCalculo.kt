// LogicaDeCalculo.kt
package com.example.a02_trucootrato

import kotlin.math.min

object LogicaDeCalculo {

    private val sustos = listOf("🎃", "👻", "💀", "🕷", "🕸", "🦇")
    private val dulces = listOf("🍬", "🍫", "🍭")

    fun calcularResultado(
        esTruco: Boolean,
        personas: List<Persona>
    ): List<String> = if (esTruco) generarSustos(personas) else generarDulces(personas)

    // SUSTOS (aleatorios)
    private fun generarSustos(personas: List<Persona>): List<String> {
        val resultado = mutableListOf<String>()

        // 1) un susto por cada 2 letras del nombre (por persona)
        personas.forEach { p ->
            val letras = p.nombre.count { !it.isWhitespace() }
            repeat(letras / 2) { resultado += sustos.random() }
        }

        // 2) dos sustos por cada edad par (por persona)
        personas.forEach { p ->
            if (p.edad % 2 == 0) repeat(2) { resultado += sustos.random() }
        }

        // 3) tres sustos por cada 100 cm de altura entre todas las personas
        val alturaTotal = personas.sumOf { it.alturaCm }
        repeat((alturaTotal / 100) * 3) { resultado += sustos.random() }

        return resultado
    }

    // DULCES (aleatorios)
    private fun generarDulces(personas: List<Persona>): List<String> {
        val resultado = mutableListOf<String>()

        personas.forEach { p ->
            // 1) un dulce por cada letra del nombre
            val letras = p.nombre.count { !it.isWhitespace() }
            repeat(letras) { resultado += dulces.random() }

            // 2) un dulce por cada 3 años cumplidos hasta un máximo de 10 años por persona
            val añosContables = min(p.edad, 10)
            val dulcesPorEdad = añosContables / 3
            repeat(dulcesPorEdad) { resultado += dulces.random() }

            // 3) dos dulces por cada 50 cm de altura hasta un máximo de 150 cm por persona
            val tramosAltura = min(p.alturaCm, 150) / 50
            repeat(tramosAltura * 2) { resultado += dulces.random() }
        }

        return resultado
    }
}
