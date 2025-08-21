package com.example.piedrapapeltijera

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.piedrapapeltijera.ui.theme.PiedraPapelTijeraTheme
import kotlin.random.Random

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LogicaDeJuego(navController: NavController) {
    // Estados del juego
    val opciones = listOf("PI", "PA", "TI")
    var jugadas by remember { mutableStateOf<List<Pair<String?, String?>>>(listOf(null to null, null to null, null to null)) }
    var rondaActual by remember { mutableStateOf(0) }
    var puntajeHumano by remember { mutableStateOf(0) }
    var puntajeMaquina by remember { mutableStateOf(0) }
    var juegoTerminado by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF7D9698))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Botón para volver a la pantalla de bienvenida
        Button(
            onClick = { navController.navigate("bienvenida") },
            modifier = Modifier.align(Alignment.Start)
        ) {
            Text("Volver")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Piedra, Papel o Tijera",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF00796B)
        )

        Spacer(modifier = Modifier.height(30.dp))

        // Tres columnas para las rondas
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            for (i in 0..2) {
                ColumnaRonda(
                    numeroRonda = i + 1,
                    habilitada = i == rondaActual && !juegoTerminado,
                    jugadaHumano = jugadas[i].first,
                    jugadaMaquina = jugadas[i].second,
                    onJugadaSeleccionada = { seleccion ->
                        val maquina = opciones[Random.nextInt(3)]
                        val nuevoResultado = jugadas.toMutableList()
                        nuevoResultado[i] = seleccion to maquina
                        jugadas = nuevoResultado

                        // Calcular resultado
                        when {
                            seleccion == maquina -> { /* Empate, no suma puntos */ }
                            (seleccion == "PI" && maquina == "TI") ||
                                    (seleccion == "PA" && maquina == "PI") ||
                                    (seleccion == "TI" && maquina == "PA") -> puntajeHumano++
                            else -> puntajeMaquina++
                        }

                        // Pasar a la siguiente ronda o terminar juego
                        if (rondaActual < 2) {
                            rondaActual++
                        } else {
                            juegoTerminado = true
                        }
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        // Mostrar puntajes
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Text("Jugador: $puntajeHumano", color = Color.Green, fontSize = 20.sp)
            Text("Máquina: $puntajeMaquina", color = Color.Red, fontSize = 20.sp)
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Mostrar resultado final
        if (juegoTerminado) {
            Text(
                text = when {
                    puntajeHumano > puntajeMaquina -> "¡Ganaste!"
                    puntajeHumano < puntajeMaquina -> "¡Perdiste!"
                    else -> "¡Empate!"
                },
                fontSize = 36.sp,
                fontWeight = FontWeight.Bold,
                color = when {
                    puntajeHumano > puntajeMaquina -> Color.Green
                    puntajeHumano < puntajeMaquina -> Color.Red
                    else -> Color.DarkGray
                }
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Botón de reinicio
        Button(
            onClick = {
                jugadas = listOf(null to null, null to null, null to null)
                rondaActual = 0
                puntajeHumano = 0
                puntajeMaquina = 0
                juegoTerminado = false
            },
            enabled = juegoTerminado
        ) {
            Text("Reiniciar Juego")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ColumnaRonda(
    numeroRonda: Int,
    habilitada: Boolean,
    jugadaHumano: String?,
    jugadaMaquina: String?,
    onJugadaSeleccionada: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    var seleccion by remember { mutableStateOf("") }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(100.dp)
    ) {
        Text("Ronda $numeroRonda", fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(10.dp))

        // Dropdown para selección del jugador
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = it && habilitada },
            modifier = Modifier.width(90.dp)
        ) {
            TextField(
                value = jugadaHumano?.let { obtenerNombreCompleto(it) } ?: "?",
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier.menuAnchor(),
                enabled = habilitada
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                listOf("PI", "PA", "TI").forEach { opcion ->
                    DropdownMenuItem(
                        text = { Text(obtenerNombreCompleto(opcion)) },
                        onClick = {
                            seleccion = opcion
                            expanded = false
                            onJugadaSeleccionada(opcion)
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Mostrar imagen de la máquina
        if (jugadaMaquina != null) {
            Image(
                painter = painterResource(
                    when (jugadaMaquina) {
                        "PI" -> R.drawable.piedra
                        "PA" -> R.drawable.papel
                        else -> R.drawable.tijera
                    }
                ),
                contentDescription = jugadaMaquina,
                modifier = Modifier.size(80.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Mostrar resultado de la ronda
            if (jugadaHumano != null) {
                when {
                    jugadaHumano == jugadaMaquina -> Text("=", fontSize = 24.sp)
                    (jugadaHumano == "PI" && jugadaMaquina == "TI") ||
                            (jugadaHumano == "PA" && jugadaMaquina == "PI") ||
                            (jugadaHumano == "TI" && jugadaMaquina == "PA") ->
                        Text("+1", color = Color.Green, fontSize = 24.sp)
                    else -> Text("X", color = Color.Red, fontSize = 24.sp)
                }
            }
        } else {
            Box(modifier = Modifier.size(80.dp))
        }
    }
}

fun obtenerNombreCompleto(abreviatura: String): String {
    return when (abreviatura) {
        "PI" -> "Piedra"
        "PA" -> "Papel"
        "TI" -> "Tijera"
        else -> ""
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LogicaDeJuegoPreview() {
    PiedraPapelTijeraTheme {
        // Simulamos un NavController vacío para la preview
        val navController = rememberNavController()
        LogicaDeJuego(navController = navController)
    }
}