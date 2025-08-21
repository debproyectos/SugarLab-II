package com.example.anagrama

import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun PantallaDeAnalisis() {
    Column( //COLUM organiza los textos verticalmente
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Instrucción
        Text(
            text = "Introduzca las dos palabras a continuación para analizarlas",
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Campos de texto - VAR son variables asignadas.
        var palabra1 by remember { mutableStateOf("") } //REMEMBER guarda el estado del texto
        var palabra2 by remember { mutableStateOf("") }
        var resulta2 by remember { mutableStateOf("") }

        //TextField campo 1 (caja p/colocar palabra)
        TextField(
            value = palabra1,
            onValueChange = { palabra1 = it },
            label = { Text("Palabra 1") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        //TextField campo 2 (caja p/colocar palabra)
        TextField(
            value = palabra2,
            onValueChange = { palabra2 = it },
            label = { Text("Palabra 2") },
            modifier = Modifier.fillMaxWidth()
        )


        // Botón
        Button(
            onClick = {
                resulta2 = if (sonAnagramas(palabra1, palabra2))
                    "✔ Son anagramas =D"
                else
                    "✖ No son anagramas =("
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        ) {
            Text("A comparar!")
        }

        // Muestra en un Text el Resultado
        Text(
            text = resulta2,
            modifier = Modifier.padding(top = 16.dp),
            color = if (resulta2.contains("✔")) Color.Green else Color.Red
        )


    }
}