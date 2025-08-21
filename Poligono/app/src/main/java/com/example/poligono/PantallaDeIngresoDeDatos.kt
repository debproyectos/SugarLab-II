package com.example.poligono.ui.theme

import Cuadrado
import Rectangulo
import Triangulo
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import calcularAreaPoligono


@Composable
fun NumberTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier,
    allowDecimal: Boolean = true // Ahora permitirá decimales por defecto
) {
    var showDecimalError by remember { mutableStateOf(false) }

    if (showDecimalError) {
        AlertDialog(
            onDismissRequest = { showDecimalError = false },
            title = { Text("Formato incorrecto") },
            text = { Text("Use solo NÚMEROS y UN SOLO punto decimal (ej: 5.2)") },
            confirmButton = {
                Button(onClick = { showDecimalError = false }) {
                    Text("Entendido")
                }
            }
        )
    }

    TextField(
        value = value,
        onValueChange = { newValue ->
            val filteredValue = newValue.filter { it.isDigit() || it == '.' }
                .takeIf { it.count { char -> char == '.' } <= 1 } ?: value

            if (filteredValue != newValue) {
                showDecimalError = true
            }

            onValueChange(filteredValue)
        },
        label = { Text(label) },
        placeholder = { Text(placeholder) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        isError = showDecimalError,
        supportingText = {
            if (showDecimalError) {
                Text("Solo números y un punto decimal", color = Color.Red)
            }
        },
        modifier = modifier
    )
}



@Composable
fun PantallaDeIngresoDeDatos(
    tipoPoligono: String,
    onBackClick: () -> Unit,
    onCalcularClick: (valores: List<Double>) -> Unit
) {
    var valor1 by remember { mutableStateOf("") }
    var valor2 by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(false) }
    var resultado by remember { mutableStateOf<Double?>(null) }

    if (showError) {
        AlertDialog(
            onDismissRequest = { showError = false },
            title = { Text("Error de entrada", color = Color.Red) },
            text = { Text("Debe ingresar solo números (ej: 5 o 7.8).\nRevise los campos marcados.") },
            confirmButton = {
                Button(
                    onClick = { showError = false },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
                ) {
                    Text("Entendido", color = Color.White)
                }
            }
        )
    }

    Box(modifier = Modifier.fillMaxSize().background(Color(0xFF2E2E2E))) {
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

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Ingrese los números para su $tipoPoligono",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 90.dp, bottom = 80.dp)
            )

            when (tipoPoligono) {
                "Triángulo" -> {
                    NumberTextField(
                        value = valor1,
                        onValueChange = { valor1 = it },
                        label = "Base",
                        placeholder = "Ej: 5.0",
                        modifier = Modifier.fillMaxWidth()
                            .padding(bottom = 32.dp) // SEPARACION ENTRE TEXTFIELDS
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    NumberTextField(
                        value = valor2,
                        onValueChange = { valor2 = it },
                        label = "Altura",
                        placeholder = "Ej: 10.5",
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                "Cuadrado" -> {
                    NumberTextField(
                        value = valor1,
                        onValueChange = { valor1 = it },
                        label = "Lado",
                        placeholder = "Ej: 4.0",
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                "Rectángulo" -> {
                    NumberTextField(
                        value = valor1,
                        onValueChange = { valor1 = it },
                        label = "Base",
                        placeholder = "Ej: 6.0",
                        modifier = Modifier.fillMaxWidth()
                            .padding(bottom = 32.dp) // SEPARACION ENTRE TEXTFIELDS
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    NumberTextField(
                        value = valor2,
                        onValueChange = { valor2 = it },
                        label = "Altura",
                        placeholder = "Ej: 8.0",
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Button(
                onClick = {
                    val num1 = valor1.toDoubleOrNull()
                    val num2 = valor2.toDoubleOrNull()

                    val isValid = when (tipoPoligono) {
                        "Cuadrado" -> num1 != null
                        else -> num1 != null && num2 != null
                    }

                    if (isValid) {
                        val poligono = when (tipoPoligono) {
                            "Triángulo" -> Triangulo(num1!!, num2!!)
                            "Cuadrado" -> Cuadrado(num1!!)
                            "Rectángulo" -> Rectangulo(num1!!, num2!!)
                            else -> throw IllegalArgumentException("Polígono no soportado")
                        }
                        resultado = calcularAreaPoligono(poligono)
                    } else {
                        showError = true
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF4CAF50),
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .padding(top = 40.dp)
                    .width(200.dp)
                    .height(50.dp)
            ) {
                Text("Calcular!", fontSize = 18.sp)
            }

            resultado?.let {
                Text(
                    text = "Resultado: $it",
                    color = Color.White,
                    fontSize = 18.sp,
                    modifier = Modifier.padding(top = 16.dp)
                )
            }
        }
    }
}