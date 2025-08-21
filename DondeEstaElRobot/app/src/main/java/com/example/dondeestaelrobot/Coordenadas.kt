package com.example.dondeestaelrobot

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.dondeestaelrobot.ui.theme.DondeEstaElRobotTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CoordenadasScreen(
    navController: NavController,
    onMoveRobot: (x: Int, y: Int) -> Unit
) {
    val robot = remember { RobotMovement() } // Instancia de RobotMovement
    var xValue by remember { mutableStateOf("") }
    var yValue by remember { mutableStateOf("") }
    var customText by remember { mutableStateOf("XXXX") }
    var movedX by remember { mutableStateOf(0) }
    var movedY by remember { mutableStateOf(0) }
    var rotation by remember { mutableStateOf(0f) } // Estado para la rotación visual

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Control de Robot") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Texto personalizable
            Text(
                text = "Ingresa los valores en las cajas de texto para que el robot se mueva",
                fontSize = 20.sp,
                modifier = Modifier
                    .padding(bottom = 16.dp)
                    .fillMaxWidth(),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Campos de texto para coordenadas
            OutlinedTextField(
                value = xValue,
                onValueChange = { xValue = it },
                label = { Text("Coordenada X") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = yValue,
                onValueChange = { yValue = it },
                label = { Text("Coordenada Y") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Imagen de la tabla de coordenadas con el pentágono
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .padding(16.dp)
            ) {
                CoordinateGridWithRobot(
                    x = movedX,
                    y = movedY,
                    rotation = rotation,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            // Botones de acción
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(onClick = {
                    val targetX = xValue.toIntOrNull() ?: 0
                    val targetY = yValue.toIntOrNull() ?: 0
                    // Calcular el desplazamiento relativo desde la posición actual
                    val dx = targetX - movedX
                    val dy = targetY - movedY
                    // Simular un paso relativo para activar la rotación
                    robot.move(listOf(dx)) // Usa solo dx como paso inicial
                    movedX = targetX // Mueve a la posición absoluta
                    movedY = targetY
                    rotation = (robot.getCurrentDirectionIndex() * 90f) // Actualiza rotación
                    onMoveRobot(movedX, movedY)
                }) {
                    Text("Mover")
                }

                Button(
                    onClick = {
                        xValue = ""
                        yValue = ""
                        robot.reset()
                        movedX = 0
                        movedY = 0
                        rotation = 0f
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.LightGray,
                        contentColor = Color.Black
                    )
                ) {
                    Text("Limpiar")
                }
            }
        }
    }
}

@Composable
fun CoordinateGridWithRobot(
    x: Int,
    y: Int,
    rotation: Float,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(modifier = modifier.background(Color.White)) {
        val cellWidth = constraints.maxWidth / 10f
        val cellHeight = constraints.maxHeight / 10f
        val centerX = constraints.maxWidth / 2f
        val centerY = constraints.maxHeight / 2f
        val pentagonSize = constraints.maxWidth / 60f

        // Imagen de la tabla de coordenadas
        Image(
            painter = painterResource(id = R.drawable.tabla2),
            contentDescription = "Tabla de coordenadas",
            contentScale = ContentScale.FillBounds,
            modifier = Modifier
                .fillMaxSize()
                .height(300.dp)
        )

        // Imagen del pentágono (robot) con rotación
        val robotX = centerX + (x * cellWidth) - (pentagonSize / 1f)
        val robotY = centerY - (y * cellHeight) + (pentagonSize / -1f)
        Image(
            painter = painterResource(id = R.drawable.pentagono),
            contentDescription = "Robot",
            modifier = Modifier
                .size(pentagonSize.dp)
                .offset {
                    IntOffset(
                        x = (robotX - pentagonSize / 2f).toInt(),
                        y = (robotY - pentagonSize / 2f).toInt()
                    )
                }
                .rotate(rotation)
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CoordenadasScreenPreview() {
    val navController = rememberNavController()
    DondeEstaElRobotTheme {
        CoordenadasScreen(
            navController = navController,
            onMoveRobot = { x, y -> println("Moviendo a ($x, $y)") }
        )
    }
}