//package com.example.a02_batallapokemon
//
//import PantallaBienvenida
//import android.os.Bundle
//import androidx.activity.ComponentActivity
//import androidx.activity.compose.setContent
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.tooling.preview.Preview
//
//
//
//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContent {
//            PantallaBienvenida(
//                onBotonLucharClick = {
//                    // Ejemplo: Abrir otra Activity (requiere contexto)
//                    // startActivity(Intent(this, OtraActivity::class.java))
//                }
//            )
//        }
//    }
//}


package com.example.a02_batallapokemon

import PantallaBienvenida
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            NavHost(
                navController = navController,
                startDestination = "bienvenida"
            ) {
                composable("bienvenida") {
                    PantallaBienvenida(
                        onBotonLucharClick = { navController.navigate("calculadora") }
                    )
                }
                composable("calculadora") {
                    PokemonDamageCalculatorScreen(
                        onBackClick = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}



@Preview
@Composable
fun DefaultPreview() {
    // Vista previa de tu UI
}