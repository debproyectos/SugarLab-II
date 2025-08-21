package com.example.anagrama

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.anagrama.ui.theme.AnagramaTheme
import com.example.anagrama.ui.theme.PantallaBienvenida

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AnagramaTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AnagramaApp()
                }
            }
        }
    }
}

@Composable
fun AnagramaApp() {
    // Aquí construiremos la UI paso a paso

    var mostrarBienvenida by remember { mutableStateOf(true) }

    if (mostrarBienvenida) {
        PantallaBienvenida(onEntrarClick = { mostrarBienvenida = false })
    } else {
        PantallaDeAnalisis() // <-- Aquí se llama la segunda pantalla
    }

}

@Preview
@Composable
fun PreviewAnagramaApp() {
    AnagramaTheme {
        AnagramaApp()
    }
}
