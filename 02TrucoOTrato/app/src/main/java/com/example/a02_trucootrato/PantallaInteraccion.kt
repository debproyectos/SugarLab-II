package com.example.a02_trucootrato

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaInteraccion(navController: NavController? = null) {
    // Estados
    var nombre by remember { mutableStateOf("") }
    var edad by remember { mutableStateOf("") }
    var altura by remember { mutableStateOf("") }
    var esTruco by remember { mutableStateOf<Boolean?>(null) }
    val personas = remember { mutableStateListOf<Persona>() }
    var resultado by remember { mutableStateOf<List<String>>(emptyList()) }

    // Fuente y colores (originales)
    val misfits = FontFamily(Font(R.font.misfits))
    val fondoPrincipal = Color(0xFFB75F26)
    val colorResaltado = Color(0xFFF8C15E)
    val blancoLeve = Color(0xFFFCFCFC)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(fondoPrincipal)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Barra superior (original)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(fondoPrincipal)
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start
            ) {
                IconButton(
                    onClick = { navController?.popBackStack() },
                    modifier = Modifier.padding(end = 8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White
                    )
                }
                Text(
                    text = "Cuidado con las sombras",
                    fontFamily = misfits,
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 48.dp),
                    textAlign = TextAlign.Center,
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Contenido principal
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(2.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Texto introductorio (original)
                Text(
                    text = "Rellena los campos a continuación para obtener tu ",
                    color = colorResaltado,
                    fontSize = 24.sp,
                    fontFamily = misfits,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "regalo...",
                    color = blancoLeve,
                    fontSize = 24.sp,
                    fontFamily = misfits,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(16.dp))

                // Campos de texto (originales)
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre", fontFamily = misfits) },
                    placeholder = { Text("Ej: Ana Pérez", fontFamily = misfits) },
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = 16.dp) // Ajusta el valor (ej: 8.dp, 24.dp)
                )


                Spacer(modifier = Modifier.height(8.dp))

//                OutlinedTextField(
//                    value = edad,
//                    onValueChange = { edad = it.filter { c -> c.isDigit() } },
//                    label = { Text("Edad", fontFamily = misfits) },
//                    placeholder = { Text("Ej: 9", fontFamily = misfits) },
//                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
//                    modifier = Modifier.fillMaxWidth(),
//                )

                OutlinedTextField(
                    value = edad,
                    //onValueChange = { edad = it },
                    onValueChange = { edad = it.filter { c -> c.isDigit() } },
                    label = { Text("Edad", fontFamily = misfits) },
                    placeholder = { Text("Ej: 18", fontFamily = misfits) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp) // Ajusta el valor (ej: 8.dp, 24.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = altura,
                    onValueChange = { altura = it.filter { c -> c.isDigit() } },
                    label = { Text("Altura (cm)", fontFamily = misfits) },
                    placeholder = { Text("Ej: 135", fontFamily = misfits) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = 16.dp) // Ajusta el valor (ej: 8.dp, 24.dp)
                )



                Spacer(modifier = Modifier.height(20.dp))

                // Botones de acción: Agregar y Limpiar (NUEVO)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Button(
                        onClick = {
                            if (nombre.isNotBlank() && edad.isNotBlank() && altura.isNotBlank()) {
                                personas.add(
                                    Persona(
                                        nombre.trim(),
                                        edad.toInt(),
                                        altura.toInt()
                                    )
                                )
                                nombre = ""; edad = ""; altura = ""
                            }
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray)

                    ) {
                        Text("Agregar persona", fontFamily = misfits)
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    Button(
                        onClick = {
                            personas.clear()
                            resultado = emptyList()
                            nombre = ""; edad = ""; altura = ""
                            esTruco = null
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray)
                    ) {
                        Text("Limpiar todo", fontFamily = misfits)
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))

                // Lista de personas agregadas (NUEVO)
                if (personas.isNotEmpty()) {
                    Text(
                        text = "Personas (${personas.size}):",
                        color = colorResaltado,
                        fontFamily = misfits,
                        fontSize = 20.sp,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 160.dp)
                    ) {
                        items(personas) { persona ->
                            Text(
                                text = "${persona.nombre} • ${persona.edad} años • ${persona.alturaCm} cm",
                                color = blancoLeve,
                                fontFamily = misfits,
                                modifier = Modifier.padding(vertical = 4.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }

                // Botones Truco/Trato (originales)
                Text(
                    text = "Truco o trato?",
                    color = colorResaltado,
                    fontSize = 30.sp,
                    fontFamily = misfits
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(
                        onClick = {
                            esTruco = true
                            resultado = LogicaDeCalculo.calcularResultado(true, personas)
                        },
                        enabled = personas.isNotEmpty(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (esTruco == true) Color(0xFFA55221) else Color.DarkGray,
                            contentColor = Color.White
                        ),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Truco", fontFamily = misfits, fontSize = 24.sp)
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Button(
                        onClick = {
                            esTruco = false
                            resultado = LogicaDeCalculo.calcularResultado(false, personas)
                        },
                        enabled = personas.isNotEmpty(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (esTruco == false) Color(0xFFA55221) else Color.DarkGray,
                            contentColor = Color.White
                        ),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Trato", fontFamily = misfits, fontSize = 24.sp)
                    }
                }

                // Resultado (emojis y mensaje)
                if (resultado.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        text = resultado.joinToString(""),
                        fontSize = 30.sp,
                        color = blancoLeve,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = if (esTruco == true) "BUU!" else "TASTY!",
                        color = blancoLeve,
                        fontSize = 22.sp,
                        fontFamily = misfits,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaInteraccionPreview() {
    PantallaInteraccion(navController = rememberNavController())
}