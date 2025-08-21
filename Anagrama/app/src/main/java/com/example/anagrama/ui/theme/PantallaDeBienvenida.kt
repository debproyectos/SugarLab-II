package com.example.anagrama.ui.theme

import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.ui.graphics.Color

@Composable
fun PantallaBienvenida(onEntrarClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xFFA65BBB)), // Fondo lila
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Título principal
        Text(
            text = "¿AnagramA ó AmarganA?",
            style = MaterialTheme.typography.headlineLarge.copy(color = Color.White), // ESTE ES EL TITULO DE LA PANTALLA Y SU COLOR. TAMBIEN LA FUENTE DEL MISMO.
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // Botón personalizado
        Button(
            onClick = onEntrarClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFC98A1F), // Naranja
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(12.dp), // Esquinas redondeadas
            modifier = Modifier
                .width(200.dp)
                .height(50.dp)
        ) {
            Text("Comenzar", style = MaterialTheme.typography.labelLarge)
        }
    }
}