package com.example.dondeestaelrobot

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dondeestaelrobot.ui.theme.DondeEstaElRobotTheme

@Composable
fun BienvenidaScreen(
    onNavigateToRobot: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Espacio ajustable superior
            Spacer(modifier = Modifier.weight(0.2f))  // <-- Ajusta este valor para subir/bajar el texto


            Box {
                Text(
                    text = "La coordenada",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = Color.Black,
                    modifier = Modifier.offset(0.5.dp, 0.5.dp) // Desplazamiento
                )
                Text(
                    text = "La coordenada",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = Color(0xFFCFCFCF)
                )
            }

//            Text(
//                text = "La coordenada",
//                style = MaterialTheme.typography.headlineLarge.copy(
//                    fontWeight = FontWeight.Bold
//                ),
//                    color = Color(0xFFCFCFCF) // Violeta (formato 0xAARRGGBB)
//
//            )

//            Text(
//                text = "correcta",
//                style = MaterialTheme.typography.headlineLarge.copy(
//                    fontWeight = FontWeight.Bold
//                ),
//                color = Color(0xFFcfcfcf), // Violeta (formato 0xAARRGGBB)
//                modifier = Modifier.offset(1.dp, 1.dp) // Desplazamiento
//            )

            Box {
                Text(
                    text = "correcta",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = Color.Black,
                    modifier = Modifier.offset(0.5.dp, 0.5.dp) // Desplazamiento
                )
                Text(
                    text = "correcta",
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = Color(0xFFCFCFCF)
                )
            }

            Spacer(modifier = Modifier.height(32.dp))  // <-- Espacio fijo entre texto e imagen

            Image(
                painter = painterResource(id = R.drawable.robot2),
                contentDescription = "Imagen de bienvenida",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)  // <-- La imagen ocupará el espacio disponible
            )

            Spacer(modifier = Modifier.weight(0.1f))  // <-- Espacio ajustable antes del botón

            Button(
                onClick = onNavigateToRobot,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFcdcdcd),
                    contentColor = Color.Black
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 48.dp)
            ){
                Text(
                    text = "A caminar",
                    fontSize = 22.sp,  // ¡Usa .sp (scaled pixels) en lugar de .dp!
                )
            }

            Spacer(modifier = Modifier.weight(0.2f))  // <-- Espacio ajustable inferior
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=411dp,height=891dp"
)
@Composable
fun BienvenidaScreenPreview() {
    DondeEstaElRobotTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            BienvenidaScreen()
        }
    }
}