package com.example.conjuntos

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LogicaDeConjuntosScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Lógica de Conjuntos",
                        color = Color.White,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Retroceder", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
            )
        },
        content = { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black)
                    .padding(paddingValues)
                    .padding(16.dp),
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                var array1Text by remember { mutableStateOf("") }
                var array2Text by remember { mutableStateOf("") }
                var isComunes by remember { mutableStateOf(true) }
                var result by remember { mutableStateOf<Array<String>?>(null) }

                Text("Array 1 (separado por comas):", color = Color.White, fontSize = 18.sp)
                TextField(
                    value = array1Text,
                    onValueChange = { array1Text = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    colors = TextFieldDefaults.colors(unfocusedTextColor = Color.Black, focusedTextColor = Color.Black),
                    textStyle = LocalTextStyle.current.copy(fontWeight = FontWeight.Bold)
                )

                Spacer(Modifier.height(16.dp));

                Text("Array 2 (separado por comas):", color = Color.White, fontSize = 18.sp)
                TextField(
                    value = array2Text,
                    onValueChange = { array2Text = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp),
                    colors = TextFieldDefaults.colors(unfocusedTextColor = Color.Black, focusedTextColor = Color.Black),
                    textStyle = LocalTextStyle.current.copy(fontWeight = FontWeight.Bold)
                )

                Spacer(Modifier.height(16.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Buscar comunes: ", color = Color.White)
                    Switch(checked = isComunes, onCheckedChange = { isComunes = it })
                }

                Spacer(Modifier.height(16.dp))

                Button(onClick = {
                    val array1 = array1Text.split(",").map { it.trim() }.toTypedArray()
                    val array2 = array2Text.split(",").map { it.trim() }.toTypedArray()
                    result = procesarArrays(array1, array2, isComunes)
                }) {
                    Text("Calcular")
                }

                Spacer(Modifier.height(32.dp))

                result?.let { res ->
//                    val title = if (res.isNotEmpty()) "Coincidencias!"
//                    else "Diferencias...."
//                    val titleColor = Color(0xFF228B22)

                    val (title, titleColor) = if (res.isNotEmpty()) {
                        "Éstas coincidencias!" to Color(0xFF4CAF50) // Verde
                    } else {
                        "Ninguna diferencia..." to Color(0xFFF44336) // Rojo
                    }

                    Text(title, color = titleColor, fontSize = 24.sp, fontWeight = FontWeight.Bold)

                    Spacer(Modifier.height(8.dp))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFFFB080), shape = RoundedCornerShape(8.dp))
                            .padding(16.dp)
                    ) {
                        Text(res.joinToString(", "), color = Color.Black, fontSize = 18.sp)
                    }
                }

                Spacer(Modifier.weight(1f))

                Button(onClick = {
                    array1Text = ""
                    array2Text = ""
                    isComunes = true
                    result = null
                }, modifier = Modifier.padding(bottom = 32.dp)) {
                    Text("Limpiar")
                }
            }
        }
    )
}

fun procesarArrays(array1: Array<String>, array2: Array<String>, isComunes: Boolean): Array<String> {
    val list = mutableListOf<String>()
    if (isComunes) {
        for (elem in array1) {
            var found = false
            for (elem2 in array2) {
                if (elem == elem2) {
                    found = true
                    break
                }
            }
            if (found && !list.contains(elem)) list.add(elem)
        }
    } else {
        for (elem in array1) {
            var found = false
            for (elem2 in array2) {
                if (elem == elem2) {
                    found = true
                    break
                }
            }
            if (!found && !list.contains(elem)) list.add(elem)
        }
        for (elem in array2) {
            var found = false
            for (elem2 in array1) {
                if (elem == elem2) {
                    found = true
                    break
                }
            }
            if (!found && !list.contains(elem)) list.add(elem)
        }
    }
    return list.toTypedArray()
}

@Preview
@Composable
fun PreviewLogicaDeConjuntos() {
    LogicaDeConjuntosScreen(navController = rememberNavController())
}