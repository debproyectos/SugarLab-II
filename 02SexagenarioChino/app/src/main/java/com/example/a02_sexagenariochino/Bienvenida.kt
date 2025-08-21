package com.example.a02_sexagenariochino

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
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a02_sexagenariochino.R

@Composable
fun Bienvenida(onConsultarClick: () -> Unit) { // <- Nuevo parámetro
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF232967)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "El oráculo",
                color = Color.White,
                fontSize = 44.sp,
                fontWeight = FontWeight.Bold,
                fontStyle = FontStyle.Italic
            )

            Spacer(modifier = Modifier.height(56.dp))

            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo",
                modifier = Modifier.height(390.dp)
            )

            Spacer(modifier = Modifier.height(56.dp))

            Button(
                onClick = onConsultarClick, // <- Usamos el parámetro aquí
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFC5AB7A),
                    contentColor = Color(0xFF252C6F)
                )
            ) {
                Text(
                    text = "Consultar",
                    fontWeight = FontWeight.Bold,
                    fontSize = 30.sp

                )
            }
        }
    }
}

// Preview actualizado:
@Preview(showBackground = true)
@Composable
fun BienvenidaPreview() {
    Bienvenida(onConsultarClick = {})
}