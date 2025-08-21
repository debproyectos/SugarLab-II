package com.example.a02_sexagenariochino

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaConsulta(navController: NavController) {
    var anioNacimiento by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf<Pair<String, String>?>(null) }
    var error by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Conocé tu signo",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF232967),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFC5AB7A))
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Top
            ) {
                // Texto instructivo
                Text(
                    text = "Introduce tu año de nacimiento para conocer que animal eres en el horóscopo chino y su elemento correspondiente.",
                    fontSize = 18.sp,
                    color = Color(0xFF252C6F),
                    fontWeight = FontWeight.Bold,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    //modifier = Modifier.padding(bottom = 36.dp),
                    modifier = Modifier
                        .padding(top = 32.dp, bottom = 24.dp) // Aumenté el top
                )

                Spacer(modifier = Modifier.height(16.dp)) // Espacio adicional antes del campo

                // Campo de entrada
                TextField(
                    value = anioNacimiento,
                    onValueChange = {
                        if (it.all { char -> char.isDigit() }) {
                            anioNacimiento = it
                            error = false
                        } else {
                            error = true
                        }
                    },
                    label = { Text("Año de nacimiento") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    isError = error,
                    modifier = Modifier.fillMaxWidth()
                )

                if (error) {
                    Text(
                        text = "Por favor, ingresa solo números.",
                        color = Color.Red,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(44.dp))

                // Botón Buscar
                Button(
                    onClick = {
                        if (anioNacimiento.isNotEmpty() && anioNacimiento.toIntOrNull() != null) {
                            resultado = LogicaCalculo.calcularElementoYAnimal(anioNacimiento.toInt())
                        } else {
                            error = true
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF252C6F),
                        contentColor = Color(0xFFFEF2C4)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Buscar", fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Resultado
                resultado?.let { (elemento, animal) ->
                    val nombreImagen = when (animal) {
                        "Rata" -> R.drawable.rata
                        "Buey" -> R.drawable.bufalo
                        "Tigre" -> R.drawable.tigre
                        "Conejo" -> R.drawable.conejo
                        "Dragón" -> R.drawable.dragon
                        "Serpiente" -> R.drawable.serpiente
                        "Caballo" -> R.drawable.caballo
                        "Cabra" -> R.drawable.cabra
                        "Mono" -> R.drawable.mono
                        "Gallo" -> R.drawable.gallo
                        "Perro" -> R.drawable.perro
                        "Cerdo" -> R.drawable.cerdo
                        else -> R.drawable.logo
                    }

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Image(
                            painter = painterResource(id = nombreImagen),
                            contentDescription = animal,
                            modifier = Modifier.size(120.dp)
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "Eres $animal de $elemento por nacer en $anioNacimiento.",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF252C6F),
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    }
                }

                Spacer(modifier = Modifier.height(56.dp))

                Button(
                    onClick = {
                        anioNacimiento = ""
                        resultado = null
                        error = false
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF252C6F),
                        contentColor = Color(0xFFC5AB7A)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Limpiar campos", fontWeight = FontWeight.Bold)
                }

            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaConsultaPreview() {
    // Para preview necesitarías un NavController mock
     PantallaConsulta(navController = rememberNavController())
}