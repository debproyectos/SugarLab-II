package com.example.a02_batallapokemon

import PantallaBienvenida
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

enum class PokemonType {
    AGUA, FUEGO, PLANTA, ELECTRICO
}

object DamageCalculator {
    fun calculateDamage(
        attackerType: PokemonType,
        defenderType: PokemonType,
        attack: Int,
        defense: Int
    ): Double {
        if (attack !in 1..100 || defense !in 1..100) {
            throw IllegalArgumentException("El ataque y la defensa deben estar entre 1 y 100")
        }

        val effectiveness = when (attackerType) {
            PokemonType.AGUA -> when (defenderType) {
                PokemonType.FUEGO -> 2.0
                PokemonType.PLANTA -> 0.5
                else -> 1.0
            }
            PokemonType.FUEGO -> when (defenderType) {
                PokemonType.PLANTA -> 2.0
                PokemonType.AGUA -> 0.5
                else -> 1.0
            }
            PokemonType.PLANTA -> when (defenderType) {
                PokemonType.AGUA -> 2.0
                PokemonType.FUEGO -> 0.5
                else -> 1.0
            }
            PokemonType.ELECTRICO -> when (defenderType) {
                PokemonType.AGUA -> 2.0
                PokemonType.PLANTA -> 0.5
                else -> 1.0
            }
        }

        return 50.0 * (attack.toDouble() / defense.toDouble()) * effectiveness
    }
}
