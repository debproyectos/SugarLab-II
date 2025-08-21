import android.content.Context
import java.io.File

class LogicaCalculadora(private val context: Context) {
    private val fileName = "Challenge21.txt"

    // 01 - Crea el archivo si no existe

    fun crearArchivo(): File {
        val file = File(context.filesDir, fileName)
        if (!file.exists()) {
            file.createNewFile()
        }
        return file
    }

    // 02 - Formato valido de carga de "caracteres"

    fun esFormatoValido(operaciones: List<String>): Boolean {
        if (operaciones.isEmpty()) return false

        // Reemplaza comas por puntos en números decimales
        val operacionesNormalizadas = operaciones.map { it.replace(",", ".") }

        // El primer elemento debe ser un número
        if (operaciones[0].toDoubleOrNull() == null) return false

        // Verifica alternancia número -> operador -> número...
//        for (i in 1 until operaciones.size) {
//            val esOperador = operaciones[i] in listOf("+", "-", "*", "/")
//            val esNumero = operaciones[i].toDoubleOrNull() != null

        for (i in 1 until operacionesNormalizadas.size) {
            val esOperador = operacionesNormalizadas[i] in listOf("+", "-", "*", "/")
            val esNumero = operacionesNormalizadas[i].toDoubleOrNull() != null

            when {
                // Si el índice es par, debe ser número (ej: pos 0, 2, 4...)
                i % 2 == 0 && !esNumero -> return false
                // Si el índice es impar, debe ser operador (ej: pos 1, 3, 5...)
                i % 2 != 0 && !esOperador -> return false
            }
        }
        return true
    }

    // 03 - Guarda informacione en el archivo

    fun escribirOperaciones(operaciones: List<String>): Boolean {
        return if (esFormatoValido(operaciones)) {
            val file = crearArchivo()
            file.writeText(operaciones.joinToString("\n"))
            true // Éxito
        } else {
            false // Formato inválido
        }
    }

    // 04 - Calcula el resultado del archivo

    fun calcularResultado(): Double? {
        val file = File(context.filesDir, fileName)
        if (!file.exists()) return null

        val lineas = file.readLines()
        if (lineas.isEmpty() || !esFormatoValido(lineas)) return null

        var resultado = lineas[0].toDouble()
        var operadorActual: String? = null

        for (i in 1 until lineas.size) {
            when {
                i % 2 != 0 -> operadorActual = lineas[i] // Guarda operador (+, -, *, /)
                else -> { // Aplica operación con el número
                    val numero = lineas[i].toDouble()
                    resultado = when (operadorActual) {
                        "+" -> resultado + numero
                        "-" -> resultado - numero
                        "*" -> resultado * numero
                        "/" -> resultado / numero
                        else -> return null // Operador inválido
                    }
                }
            }
        }
        return resultado
    }

    fun calcularDesdeLineas(lineas: List<String>): Double? {
        val operaciones = lineas.map { it.trim() }.filter { it.isNotBlank() }
        if (operaciones.isEmpty() || !esFormatoValido(operaciones)) return null

        var resultado = operaciones[0].toDouble()
        var operadorActual: String? = null

        for (i in 1 until operaciones.size) {
            when {
                i % 2 != 0 -> operadorActual = operaciones[i]
                else -> {
                    val numero = operaciones[i].toDouble()
                    resultado = when (operadorActual) {
                        "+" -> resultado + numero
                        "-" -> resultado - numero
                        "*" -> resultado * numero
                        "/" -> resultado / numero
                        else -> return null
                    }
                }
            }
        }
        return resultado
    }
}