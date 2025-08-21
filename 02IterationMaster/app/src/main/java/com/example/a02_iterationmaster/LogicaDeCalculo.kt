package com.example.a02_iterationmaster

import android.util.Log

class LogicaDeCalculo {
    companion object {
        private const val TAG = "LogicaDeCalculo"

        // Método 1: Usando bucle for
        fun contarConFor() {
            for (i in 1..100) {
                Log.d(TAG, "For: $i")
            }
        }

        // Método 2: Usando bucle while
        fun contarConWhile() {
            var i = 1
            while (i <= 100) {
                Log.d(TAG, "While: $i")
                i++
            }
        }

        // Método 3: Usando bucle do-while
        fun contarConDoWhile() {
            var i = 1
            do {
                Log.d(TAG, "Do-While: $i")
                i++
            } while (i <= 100)
        }

        // Método 4: Usando recursión
        fun contarConRecursion(i: Int = 1) {
            if (i > 100) return
            Log.d(TAG, "Recursión: $i")
            contarConRecursion(i + 1)
        }
    }
}