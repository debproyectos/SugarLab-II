package com.example.poligono.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.filled.ArrowBack  // Para Icons.Default.ArrowBack
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.text.style.*
import androidx.compose.ui.graphics.*

@Composable
fun PantallaDeSeleccion(
    onTrianguloClick: () -> Unit,
    onCuadradoClick: () -> Unit,
    onRectanguloClick: () -> Unit,
    onBackClick: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize().background(Color(0xFF2E2E2E))) {
        // Botón de retroceso (arriba-izquierda)
        IconButton(
            onClick = onBackClick,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(top = 31.dp, start = 16.dp)
                .background(Color.Red, CircleShape)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "Volver",
                tint = Color.White
            )
        }

        // Column con padding superior para no tapar el IconButton
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 80.dp) // ESPACIO PARA EL ICONO BUTTTON EN EL TOP
                .background(Color(0xFF2E2E2E))
                .padding(56.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                lineHeight = 40.sp, // INTERLINEADO DEL TEXTO
                text = "Seleccione a continuación\nel tipo de polígono a calcular",
                color = Color(0xFFFFFFFF),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                fontStyle = FontStyle.Italic,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 120.dp)
            )

            Button(
                onClick = onTrianguloClick,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50), contentColor = Color.White),
                modifier = Modifier
                    .width(180.dp)
                    .padding(bottom = 40.dp)
            ) {
                Text("Triángulo",
                    style = LocalTextStyle.current.copy(
                        shadow = Shadow( // EFECTO SMBREADO AL TEXTO
                            color = Color.Black,
                            offset = Offset(0f, 0f), //DESPLAZAMIENTO DEL EFECTO SOMBREADO COMO EJE x E y
                            blurRadius = 22f
                        )
                    ))
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                //horizontalArrangement = Arrangement.SpaceEvenly
                horizontalArrangement = Arrangement.spacedBy(11.dp), // Espacio de 20.dp entre botones
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onCuadradoClick,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF9800), contentColor = Color.White),
                    modifier = Modifier.width(150.dp)
                ) {
                    Text("Cuadrado",
                        style = LocalTextStyle.current.copy(
                            shadow = Shadow( // EFECTO SMBREADO AL TEXTO
                                color = Color.Black,
                                offset = Offset(0f, 0f),
                                blurRadius = 22f
                            )
                        ))
                }

                Button(
                    onClick = onRectanguloClick,
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3), contentColor = Color.White),
                    modifier = Modifier.width(150.dp)
                ) {
                    Text("Rectángulo",
                        style = LocalTextStyle.current.copy(
                            shadow = Shadow( // EFECTO SMBREADO AL TEXTO
                                color = Color.Black,
                                offset = Offset(0f, 0f),
                                blurRadius = 22f
                            )
                        ))
                }
            }
        }
    }
}