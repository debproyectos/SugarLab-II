package com.example.piedrapapeltijera

import BienvenidaScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.piedrapapeltijera.ui.theme.PiedraPapelTijeraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PiedraPapelTijeraTheme { // ACA DEBE LLEVAR SIEMPRE EL MISMO NOMBRE QUE EL PAQUETE
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = "bienvenida"
                ) {
                    composable("bienvenida") {
                        BienvenidaScreen(onStartClicked = {
                            navController.navigate("logica_juego")
                        }
                        )
                    }
                    composable("logica_juego") {
                        LogicaDeJuego(navController = navController)
                    }
                }
            }
        }
    }
}

//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Text(
//        text = "Hello $name!",
//        modifier = modifier
//    )
//}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PiedraPapelTijeraTheme {
        //Greeting("Android")
    }
}