package com.example.a02_batallapokemon

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.round
import kotlin.random.Random

private const val TOTAL_PUNTOS = 100

private enum class BattleMode { ATACAR, DEFENDER }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PokemonDamageCalculatorScreen(onBackClick: () -> Unit = {}) {
    // Elecciones del jugador
    var selectedType by remember { mutableStateOf(PokemonType.AGUA) }
    var battleMode by remember { mutableStateOf(BattleMode.ATACAR) }

    // Stats del jugador: acoplamiento ataque/defensa (suma constante)
    var attackValue by remember { mutableStateOf(50f) }   // 1..99
    var defenseValue by remember { mutableStateOf(50f) }  // 1..99

    // Dropdowns
    var expandedType by remember { mutableStateOf(false) }
    var expandedMode by remember { mutableStateOf(false) }

    // Elecciones de la máquina (ocultas hasta calcular)
    var maquinaType by remember { mutableStateOf<PokemonType?>(null) }
    var maquinaAtaque by remember { mutableStateOf<Int?>(null) }
    var maquinaDefensa by remember { mutableStateOf<Int?>(null) }

    // Resultados
    var danioJugador by remember { mutableStateOf<Double?>(null) }
    var danioMaquina by remember { mutableStateOf<Double?>(null) }
    var ganador by remember { mutableStateOf<String?>(null) }

    // Mantener la relación ataque+defensa = TOTAL_PUNTOS, evitando 0 en el complemento
    fun setAttackCoupled(newAttack: Float) {
        val a = newAttack.coerceIn(1f, 99f)
        attackValue = a
        defenseValue = (TOTAL_PUNTOS - a).toFloat() // 1..99 garantizado
    }
    fun setDefenseCoupled(newDefense: Float) {
        val d = newDefense.coerceIn(1f, 99f)
        defenseValue = d
        attackValue = (TOTAL_PUNTOS - d).toFloat() // 1..99 garantizado
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Volver",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color(0xFF730F0F),
                    navigationIconContentColor = Color.White
                )
            )
        },
        bottomBar = {
            Surface(color = Color(0xFF730F0F)) {
                Button(
                    onClick = {
                        selectedType = PokemonType.AGUA
                        battleMode = BattleMode.ATACAR
                        attackValue = 50f
                        defenseValue = 50f
                        expandedType = false
                        expandedMode = false
                        maquinaType = null
                        maquinaAtaque = null
                        maquinaDefensa = null
                        danioJugador = null
                        danioMaquina = null
                        ganador = null
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFC107))
                ) {
                    Text("Reiniciar partida", color = Color(0xFF222222))
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .background(Color(0xFF730F0F))
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(24.dp))

            Text(
                text = "Calculadora de Daño Pokémon",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(20.dp))

            // Selector de Modo (Atacar / Defender)
            Box {
                OutlinedButton(
                    onClick = { expandedMode = true },
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                ) {
                    Text(
                        when (battleMode) {
                            BattleMode.ATACAR -> "Modo: Atacar"
                            BattleMode.DEFENDER -> "Modo: Defender"
                        }
                    )
                }
                DropdownMenu(
                    expanded = expandedMode,
                    onDismissRequest = { expandedMode = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("Atacar") },
                        onClick = {
                            battleMode = BattleMode.ATACAR
                            expandedMode = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("Defender") },
                        onClick = {
                            battleMode = BattleMode.DEFENDER
                            expandedMode = false
                        }
                    )
                }
            }

            Spacer(Modifier.height(12.dp))

            // Selector de Tipo (Pokémon del jugador)
            Box {
                OutlinedButton(
                    onClick = { expandedType = true },
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(typeIconRes(selectedType)),
                            contentDescription = null,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(selectedType.name)
                    }
                }
                DropdownMenu(
                    expanded = expandedType,
                    onDismissRequest = { expandedType = false }
                ) {
                    PokemonType.entries.forEach { type ->
                        DropdownMenuItem(
                            text = {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Image(
                                        painter = painterResource(typeIconRes(type)),
                                        contentDescription = null,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(type.name)
                                }
                            },
                            onClick = {
                                selectedType = type
                                expandedType = false
                            }
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Un solo slider visible según el modo. El otro stat se ajusta automáticamente.
            if (battleMode == BattleMode.ATACAR) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(R.drawable.ataque),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Slider(
                        value = attackValue,
                        onValueChange = { setAttackCoupled(it) },
                        valueRange = 1f..99f,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = attackValue.toInt().toString(),
                        color = Color.White,
                        modifier = Modifier.width(40.dp)
                    )
                }
                // Indicador del acoplamiento
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Spacer(Modifier.width(32.dp))
                    Text(
                        text = "Defensa auto: ${defenseValue.toInt()}",
                        color = Color.White,
                        fontSize = 12.sp
                    )
                }
            } else {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(R.drawable.defensa),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Slider(
                        value = defenseValue,
                        onValueChange = { setDefenseCoupled(it) },
                        valueRange = 1f..99f,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = defenseValue.toInt().toString(),
                        color = Color.White,
                        modifier = Modifier.width(40.dp)
                    )
                }
                // Indicador del acoplamiento
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Spacer(Modifier.width(32.dp))
                    Text(
                        text = "Ataque auto: ${attackValue.toInt()}",
                        color = Color.White,
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = {
                    // Máquina: elige tipo oculto
                    val tipoM = PokemonType.entries[Random.nextInt(PokemonType.entries.size)]

                    // Máquina: asigna stats acoplados según el rol contrario
                    val (atkM, defM) = if (battleMode == BattleMode.ATACAR) {
                        // Máquina prioriza defensa aleatoria (1..99), ataque complementario
                        val d = Random.nextInt(1, 100) // 1..99
                        val a = TOTAL_PUNTOS - d
                        a to d
                    } else {
                        // Máquina prioriza ataque aleatorio (1..99), defensa complementaria
                        val a = Random.nextInt(1, 100) // 1..99
                        val d = TOTAL_PUNTOS - a
                        a to d
                    }

                    val atkJ = attackValue.toInt()
                    val defJ = defenseValue.toInt()

                    val dJ = DamageCalculator.calculateDamage(
                        attackerType = selectedType,
                        defenderType = tipoM,
                        attack = atkJ,
                        defense = defM
                    )
                    val dM = DamageCalculator.calculateDamage(
                        attackerType = tipoM,
                        defenderType = selectedType,
                        attack = atkM,
                        defense = defJ
                    )

                    maquinaType = tipoM
                    maquinaAtaque = atkM
                    maquinaDefensa = defM
                    danioJugador = dJ
                    danioMaquina = dM
                    ganador = when {
                        dJ > dM -> "Jugador"
                        dM > dJ -> "Máquina"
                        else -> "Empate"
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2196F3))
            ) {
                Text("Calcular Daño", color = Color.White)
            }

            if (ganador != null) {
                Spacer(Modifier.height(12.dp))

                if (battleMode == BattleMode.ATACAR) {
                    StatsCard(
                        titulo = "Atacante: Jugador",
                        tipo = selectedType,
                        ataque = attackValue.toInt(),
                        defensa = defenseValue.toInt(),
                        etiquetaDanio = "Daño producido",
                        danio = danioJugador ?: 0.0
                    )
                    Spacer(Modifier.height(8.dp))
                    StatsCard(
                        titulo = "Defensa: Máquina",
                        tipo = maquinaType ?: PokemonType.AGUA,
                        ataque = maquinaAtaque ?: 0,
                        defensa = maquinaDefensa ?: 0,
                        etiquetaDanio = "Daño recibido",
                        danio = danioJugador ?: 0.0
                    )
                } else {
                    StatsCard(
                        titulo = "Defensa: Jugador",
                        tipo = selectedType,
                        ataque = attackValue.toInt(),
                        defensa = defenseValue.toInt(),
                        etiquetaDanio = "Daño recibido",
                        danio = danioMaquina ?: 0.0
                    )
                    Spacer(Modifier.height(8.dp))
                    StatsCard(
                        titulo = "Atacante: Máquina",
                        tipo = maquinaType ?: PokemonType.AGUA,
                        ataque = maquinaAtaque ?: 0,
                        defensa = maquinaDefensa ?: 0,
                        etiquetaDanio = "Daño producido",
                        danio = danioMaquina ?: 0.0
                    )
                }

                Spacer(Modifier.height(12.dp))
                Text(
                    text = if (ganador == "Empate") "GANADOR: Empate" else "GANADOR: $ganador!",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun StatsCard(
    titulo: String,
    tipo: PokemonType,
    ataque: Int,
    defensa: Int,
    etiquetaDanio: String,
    danio: Double
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0x22FFFFFF)),
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = titulo,
                color = Color.White,
                fontWeight = FontWeight.SemiBold,
                fontSize = 18.sp
            )

            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(typeIconRes(tipo)),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(text = "Tipo: ${tipo.name}", color = Color.White)
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(R.drawable.ataque),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(text = "Ataque: $ataque", color = Color.White)
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(R.drawable.defensa),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(text = "Defensa: $defensa", color = Color.White)
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Spacer(Modifier.width(32.dp))
                Text(text = "$etiquetaDanio: ${formatDamage(danio)}", color = Color.White)
            }
        }
    }
}

private fun typeIconRes(type: PokemonType): Int =
    when (type) {
        PokemonType.AGUA -> R.drawable.agua
        PokemonType.FUEGO -> R.drawable.fuego
        PokemonType.PLANTA -> R.drawable.planta
        PokemonType.ELECTRICO -> R.drawable.electrico
    }

private fun formatDamage(value: Double): String {
    val rounded = round(value * 10) / 10.0
    return if (rounded % 1.0 == 0.0) "%.0f".format(rounded) else "%.1f".format(rounded)
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PokemonDamageCalculatorScreenPreview() {
    PokemonDamageCalculatorScreen()
}
