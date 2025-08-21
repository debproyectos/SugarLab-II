package com.example.fizzbuzz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fizzbuzz.ui.theme.FizzBuzzTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FizzBuzzTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF6200EE)
                ) {
                    FizzBuzzScreen()
                }
            }
        }
    }
}

@Composable
fun FizzBuzzScreen() {
    // Estado para guardar el filtro seleccionado
    var filter by remember { mutableStateOf("ALL") } // "ALL", "FIZZ", "BUZZ", "FIZZBUZZ"

    Column(
        modifier = Modifier
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Sugar Couch!",
            color = Color.White,
            fontSize = 50.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(
                    top = 40.dp,  // Espacio superior (aleja del borde de arriba)
                    bottom = 32.dp  // Espacio inferior (aleja de los botones)
                )
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp), // Menor espacio entre botones
            modifier = Modifier
                .padding(bottom = 32.dp)
                .fillMaxWidth() // Ocupa todo el ancho disponible
        ) {
            // Botón FIZZ (ancho fijo)
            Button(
                onClick = { filter = "FIZZ" },
                modifier = Modifier.weight(1f) // Distribuye espacio equitativamente
            ) { Text("FIZZ") }

            // Botón BUZZ
            Button(
                onClick = { filter = "BUZZ" },
                modifier = Modifier.weight(1f)
            ) { Text("BUZZ") }

            // Botón FIZZBUZZ
            Button(
                onClick = { filter = "FIZZBUZZ" },
                modifier = Modifier.weight(1f)
            ) { Text("FIZZBUZZ") }

            // Botón ALL
            Button(
                onClick = { filter = "ALL" },
                modifier = Modifier.weight(1f)
            ) { Text("ALL") }
        }
        FizzBuzzDisplay(filter = filter)
    }
}

@Composable
fun FizzBuzzDisplay(filter: String) {
    Column {
        for (i in 1..100) {
            val result = when {
                i % 15 == 0 -> "Nº multiplo de 3 y 5 = FIZZBUZZ"
                i % 3 == 0 -> "Nº multiplo de 3 = FIZZ"
                i % 5 == 0 -> "Nº multiplo de 5 = BUZZ"
                else -> i.toString()
            }

            // Mostrar solo los números que coincidan con el filtro
            if (filter == "ALL" ||
                (filter == "FIZZ" && result == "Nº multiplo de 3 = FIZZ") ||
                (filter == "BUZZ" && result == "Nº multiplo de 5 = BUZZ") ||
                (filter == "FIZZBUZZ" && result == "Nº multiplo de 3 y 5 = FIZZBUZZ")) {
                Text(
                    text = result,
                    color = Color.White,
                    modifier = Modifier.padding(4.dp)
                )
            }
        }
    }
}