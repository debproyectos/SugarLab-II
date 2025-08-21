package com.example.a02_calculadora

import LogicaCalculadora
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.a02_calculadora.ui.theme._02CalculadoraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Crear la instancia de la lógica
        val logica = LogicaCalculadora(this)

        setContent {
            _02CalculadoraTheme {
                CalculatorUI()
            }
        }
    }
}

// --- Preview para MainActivity ---
@Preview(showBackground = true, device = "spec:width=360dp,height=640dp,dpi=480")
@Composable
fun MainActivityPreview() {
    _02CalculadoraTheme {
        CalculatorUI()
        // logica = LogicaCalculadora(LocalContext.current)
    }
}
