package com.example.poligono

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.example.poligono.ui.theme.PoligonoTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.poligono.ui.theme.PantallaDeBienvenida
import com.example.poligono.ui.theme.PantallaDeIngresoDeDatos
import com.example.poligono.ui.theme.PantallaDeSeleccion


// MainActivity.kt
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PoligonoTheme {
                // 1. Agrega el controlador de navegación
                val navController = rememberNavController()

                // 2. Configura la navegación básica
                NavHost(
                    navController = navController,
                    startDestination = "bienvenida"
                ) {
                    composable("bienvenida") {
                        PantallaDeBienvenida(
                            onEntrarClick = { navController.navigate("seleccion") }
                        )
                    }
                    composable("seleccion") {
                        PantallaDeSeleccion(
                            onBackClick = { navController.popBackStack() },
                            onTrianguloClick = { navController.navigate("ingreso/Triángulo") },
                            onCuadradoClick = { navController.navigate("ingreso/Cuadrado") },
                            onRectanguloClick = { navController.navigate("ingreso/Rectángulo") }
                        )
                    }

                    composable("ingreso/{tipo}") { backStackEntry ->
                        PantallaDeIngresoDeDatos(
                            tipoPoligono = backStackEntry.arguments?.getString("tipo") ?: "", // <- Obtiene el tipo
                            onBackClick = { navController.popBackStack() },
                            onCalcularClick = { valores ->
                                // Lógica para calcular el área (ejemplo)
                                Log.d("Área", "Valores: $valores")
                            }
                        )
                    }
                }
            }
        }
    }
}




//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    PoligonoTheme {
//        Greeting("Android")
//    }
//}