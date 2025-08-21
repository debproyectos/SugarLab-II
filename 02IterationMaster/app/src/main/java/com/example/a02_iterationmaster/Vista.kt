package com.example.a02_iterationmaster

import android.R.attr.textSize
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun Vista(modifier: Modifier = Modifier) {
    val currentNumber = remember { mutableStateOf("") }
    val progress = remember { mutableFloatStateOf(0f) }
    val isCounting = remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()


    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xC3F67070)) // Fondo gris claro para todo el Box
    )
        {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Contador del 1 al 100",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF6F19D2),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Text(
            text = currentNumber.value,
            fontSize = 32.sp,
            color = Color(0xFF388E3C),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LinearProgressIndicator(
            progress = { progress.floatValue },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp),
            color = Color(0xFF0288D1),
            trackColor = Color(0xFF7C858C)
        )

        Spacer(modifier = Modifier.height(36.dp))

        Button(
            onClick = {
                if (!isCounting.value) {
                    isCounting.value = true
                    coroutineScope.launch {
                        currentNumber.value = ""
                        progress.floatValue = 0f
                        for (i in 1..100) {
                            currentNumber.value = "For: $i"
                            progress.floatValue = i / 100f
                            Log.d("LogicaDeCalculo", "For: $i")
                            delay(50)
                        }
                        isCounting.value = false
                    }
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0288D1)),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            enabled = !isCounting.value
        ) {
            Text(
                text = "Contar con For",
                color = Color.White,
                fontSize = 20.sp)
        }

        Spacer(modifier = Modifier.height(36.dp))

        Button(
            onClick = {
                if (!isCounting.value) {
                    isCounting.value = true
                    coroutineScope.launch {
                        currentNumber.value = ""
                        progress.floatValue = 0f
                        var i = 1
                        while (i <= 100) {
                            currentNumber.value = "While: $i"
                            progress.floatValue = i / 100f
                            Log.d("LogicaDeCalculo", "While: $i")
                            delay(50)
                            i++
                        }
                        isCounting.value = false
                    }
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0x9508E8CB)),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            enabled = !isCounting.value
        ) {
            Text(text = "Contar con While", color = Color.White, fontSize = 20.sp)
        }

        Spacer(modifier = Modifier.height(36.dp))

        Button(
            onClick = {
                if (!isCounting.value) {
                    isCounting.value = true
                    coroutineScope.launch {
                        currentNumber.value = ""
                        progress.floatValue = 0f
                        var i = 1
                        do {
                            currentNumber.value = "Do-While: $i"
                            progress.floatValue = i / 100f
                            Log.d("LogicaDeCalculo", "Do-While: $i")
                            delay(50)
                            i++
                        } while (i <= 100)
                        isCounting.value = false
                    }
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF02D18F)),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            enabled = !isCounting.value
        ) {
            Text(text = "Contar con Do-While", color = Color.White,fontSize = 20.sp)
        }

        Spacer(modifier = Modifier.height(36.dp))

        Button(
            onClick = {
                if (!isCounting.value) {
                    isCounting.value = true
                    coroutineScope.launch {
                        currentNumber.value = ""
                        progress.floatValue = 0f
                        suspend fun contarRecursivo(i: Int) {
                            if (i > 100) return
                            currentNumber.value = "Recursión: $i"
                            progress.floatValue = i / 100f
                            Log.d("LogicaDeCalculo", "Recursión: $i")
                            delay(50)
                            contarRecursivo(i + 1)
                        }
                        contarRecursivo(1)
                        isCounting.value = false
                    }
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB2D102)),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            enabled = !isCounting.value
        ) {
            Text(text = "Contar con Recursión", color = Color.White, fontSize = 20.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}
}

@Preview(showBackground = true)
@Composable
fun VistaPreview() {
    MaterialTheme {
        Vista()
    }
}