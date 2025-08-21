package com.example.dondeestaelrobot

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.dondeestaelrobot.ui.theme.DondeEstaElRobotTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DondeEstaElRobotTheme {
                RobotApp()
            }
        }
    }
}

@Composable
fun RobotApp() {
    val navController = rememberNavController()
    val robotMovement = remember { RobotMovement() }

    NavHost(
        navController = navController,
        startDestination = "bienvenida",
        modifier = Modifier.fillMaxSize()
    ) {
        composable("bienvenida") {
            BienvenidaScreen(
                onNavigateToRobot = { navController.navigate("coordenadas") }
            )
        }
        composable("coordenadas") {
            CoordenadasScreen(
                navController = navController,
                onMoveRobot = { x, y ->
                    robotMovement.move(listOf(y, x)) // Primero Y, luego X
                }
            )
        }
    }
}