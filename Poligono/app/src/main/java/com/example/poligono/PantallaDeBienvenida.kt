package com.example.poligono.ui.theme

import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign

@Composable
fun PantallaDeBienvenida(onEntrarClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xFF2E2E2E)), // color del fondo
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Título principal
        Text(
            text = "Cálculo del área\nde un Polígono",// Texto de pantalla
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.headlineLarge.copy(color = Color.White), // ESTE ES EL TITULO DE LA PANTALLA Y SU COLOR. TAMBIEN LA FUENTE DEL MISMO.
            modifier = Modifier.padding(bottom = 120.dp) // ESPACIADO entre titulo y boton
        )

        // Botón personalizado
        Button(
            onClick = onEntrarClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF4CAF50), // Color del boton
                contentColor = Color.White
            ),
            shape = RoundedCornerShape(12.dp), // Esquinas redondeadas
            modifier = Modifier
                .width(200.dp)
                .height(50.dp)
        ) {
            Text("Calcular", style = MaterialTheme.typography.labelLarge)
        }
    }
}