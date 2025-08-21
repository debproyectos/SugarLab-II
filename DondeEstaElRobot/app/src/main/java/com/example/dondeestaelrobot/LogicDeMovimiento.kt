package com.example.dondeestaelrobot

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/**
 * Lógica pura del robot.
 * - Recibe un array de pasos (enteros positivos/negativos).
 * - Calcula la posición final considerando rotaciones de 90° antihorario.
 * - No incluye UI, solo datos y operaciones.
 */
class RobotMovement {
    // Estado de la posición (observable para la UI posteriormente)
    var position by mutableStateOf(Pair(0, 0))
        private set

    // Direcciones posibles en orden: Y+, X-, Y-, X+
    private val directions = listOf(
        Pair(0, 1),   // Arriba (Y+)
        Pair(-1, 0),   // Izquierda (X-)
        Pair(0, -1),   // Abajo (Y-)
        Pair(1, 0)     // Derecha (X+)
    )
    private var currentDirectionIndex = 0  // Empieza mirando a Y+

    /**
     * Procesa los pasos y actualiza la posición.
     * @param steps Array de enteros (ej: [10, 5, -2]).
     */
    fun move(steps: List<Int>) {
        var (currentX, currentY) = position  // Parte de la posición actual
        var directionIndex = currentDirectionIndex

        steps.forEach { step ->
            val (dx, dy) = directions[directionIndex]
            currentX += dx * step
            currentY += dy * step
            // Gira 90° antihorario (avanza al siguiente índice circular)
            directionIndex = (directionIndex + 1) % 4
        }

        position = Pair(currentX, currentY)
        currentDirectionIndex = directionIndex  // Guarda la última dirección
    }

    /** Reinicia el robot a (0, 0) mirando a Y+ */
    fun reset() {
        position = Pair(0, 0)
        currentDirectionIndex = 0
    }

    /** Devuelve el índice de la dirección actual */
    fun getCurrentDirectionIndex(): Int {
        return currentDirectionIndex
    }
}