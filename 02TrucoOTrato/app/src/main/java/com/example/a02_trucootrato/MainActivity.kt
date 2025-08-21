package com.example.a02_trucootrato

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a02_trucootrato.ui.theme._02TrucoOTratoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _02TrucoOTratoTheme {
                AppNavigation()
            }
        }
    }
}

// Navegación principal
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "bienvenida"
    ) {
        composable("bienvenida") {
            BienvenidaScreen(navController = navController)
        }
        composable("interaccion") {
            PantallaInteraccion(navController = navController)
        }
    }
}

//// Preview (opcional)
//@Preview(showBackground = true)
//@Composable
//fun MainActivityPreview() {
//    _02TrucoOTratoTheme {
//        AppNavigation()
//    }
//}