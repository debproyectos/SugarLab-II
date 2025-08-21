// 1. Definimos las clases de datos para cada polígono
data class Triangulo(val base: Double, val altura: Double)
data class Cuadrado(val lado: Double)
data class Rectangulo(val base: Double, val altura: Double)



// 2. Función única para calcular el área (usa 'when' para determinar el tipo)

fun calcularAreaPoligono(poligono: Any): Double {
    return when (poligono) {
        is Triangulo -> (poligono.base * poligono.altura) / 2
        is Cuadrado -> poligono.lado * poligono.lado
        is Rectangulo -> poligono.base * poligono.altura
        else -> throw IllegalArgumentException("Polígono no soportado")
    }
}