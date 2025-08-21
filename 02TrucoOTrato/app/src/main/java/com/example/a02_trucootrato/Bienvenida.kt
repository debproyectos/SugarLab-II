package com.example.a02_trucootrato

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun BienvenidaScreen(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF110706)), // Color de fondo HEX #110706
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp)
        ) {
            // Texto "Truco o trato?" en itálica
            Text(
                text = "Truco  o  trato?",
                color = Color.White,
                //fontStyle = FontStyle.Italic,
                fontSize = 38.sp,
                //fontWeight = FontWeight.Bold
                fontFamily = FontFamily(Font(R.font.misfits))

            )

            Spacer(modifier = Modifier.height(80.dp)) // Espacio ajustable

            // Imagen (reemplaza R.drawable.halloween con tu recurso)
            Image(
                painter = painterResource(id = R.drawable.halloween),
                contentDescription = "Imagen de Halloween",
                modifier = Modifier.height(200.dp)
            )

            Spacer(modifier = Modifier.height(80.dp)) // Espacio ajustable

            // Botón "Averigualo..."
            Button(
                onClick = { navController.navigate("interaccion") }, // Reemplaza con tu ruta
                modifier = Modifier.height(60.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFA55221), // HEX #A55221
                    contentColor = Color.Black // Texto negro
                )
            ) {
                Text(
                    text = "Averigualo...",
                    fontSize = 24.sp,
                    //fontWeight = FontWeight.Bold
                    fontFamily = FontFamily(Font(R.font.misfits))
                )
            }
        }
    }
}

// Preview
@Preview(showBackground = true)
@Composable
fun BienvenidaScreenPreview() {
    BienvenidaScreen(navController = rememberNavController())
}