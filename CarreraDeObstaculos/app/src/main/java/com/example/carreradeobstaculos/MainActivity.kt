package com.example.carreradeobstaculos

import BienvenidaScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.*
import com.example.carreradeobstaculos.ui.theme.CarreraDeObstaculosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CarreraDeObstaculosTheme { // ACA DEBE LLEVAR SIEMPRE EL MISMO NOMBRE QUE EL PAQUETE
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = "bienvenida"
                ) {
                    composable("bienvenida") {
                        BienvenidaScreen(onStartClicked = {
                            navController.navigate("logica_carrera")
                        })
                    }
                    composable("logica_carrera") {
                        LogicaCarreraScreen(navController)
                    }

                    composable("logica_carrera") {
                        LogicaCarreraScreen(navController)  // Pasa el navController
                    }
                }
            }
        }
    }
}


