package com.example.a02_sexagenariochino

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.material3.MaterialTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
//            TuAppTheme { // Ahora reconocerá el tema
//                AppNavigation()
//            }
            AppNavigation()
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "bienvenida"
    ) {
        composable("bienvenida") {
            Bienvenida(
                onConsultarClick = { navController.navigate("consulta") }
            )
        }

        composable("consulta") {
            PantallaConsulta(navController = navController)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppNavigationPreview() {
//    TuAppTheme { // Añade el tema también en el Preview
//        AppNavigation()
//    }
    AppNavigation()
}