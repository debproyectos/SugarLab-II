package com.example.carreradeobstaculos

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.carreradeobstaculos.ui.theme.CarreraDeObstaculosTheme
import kotlin.random.Random
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LogicaCarreraScreen(navController: NavHostController) {
    // 1. Estados del juego
    var currentObstacle by remember { mutableStateOf("_") }
    var score by remember { mutableStateOf(0) }
    var isGameOver by remember { mutableStateOf(false) }
    var timeLeft by remember { mutableStateOf(5000L) } // 5 segundos
    var message by remember { mutableStateOf("") }
    var messageColor by remember { mutableStateOf(Color.Transparent) }
    var shouldChangeImage by remember { mutableStateOf(false) }

    // 2. Recursos de imágenes
    val runImages = listOf(R.drawable.corre, R.drawable.corre2)
    val jumpImages = listOf(R.drawable.salta, R.drawable.salta2)
    var currentImageIndex by remember { mutableStateOf(0) }

    // 3. Lógica principal del juego
//    LaunchedEffect(Unit) {
//        while (true) {
//            // Reinicia variables para nueva ronda
//            currentObstacle = if (Random.nextBoolean()) "_" else "|"
//            currentImageIndex = Random.nextInt(2)
//            timeLeft = 5000L
//            message = ""
//            messageColor = Color.Transparent
//            shouldChangeImage = false
//
//            // Temporizador
//            while (timeLeft > 0 && !isGameOver && !shouldChangeImage) {
//                delay(100L)
//                timeLeft -= 100
//            }
//
//            // Verifica si perdió por tiempo
//            if (timeLeft <= 0 && !isGameOver && !shouldChangeImage) {
//                message = "¡Se te acabó el tiempo, PERDISTE!"
//                messageColor = Color.Red
//                isGameOver = true
//            }
//        }
//    }


    LaunchedEffect(isGameOver) {  // Se retriggera al cambiar isGameOver
        if (isGameOver) return@LaunchedEffect  // Pausa si el juego terminó

        while (!isGameOver) {  // Solo activo mientras el juego no termine
            currentObstacle = if (Random.nextBoolean()) "_" else "|"
            currentImageIndex = Random.nextInt(2)
            timeLeft = 5000L
            //message = ""
            messageColor = Color.Transparent
            shouldChangeImage = false

            while (timeLeft > 0 && !isGameOver && !shouldChangeImage) {
                delay(100L)
                timeLeft -= 100
            }

            if (timeLeft <= 0 && !isGameOver && !shouldChangeImage) {
                message = "¡Se te acabó el tiempo, PERDISTE!"
                messageColor = Color.Red
                isGameOver = true
            }
        }
    }

    // 4. Manejo de acciones
    fun handleAction(isRunButton: Boolean) {
        if (isGameOver) return

        val isCorrect = (isRunButton && currentObstacle == "_") ||
                (!isRunButton && currentObstacle == "|")

        if (isCorrect) {
            score += 10
            //message = "¡BIEN! Sumaste $score puntos!"
            messageColor = Color(0xFF4CAF50) // Verde
            shouldChangeImage = true // Forzar cambio de imagen
        } else {
            message = "¡Ese no era el botón, PERDISTE!"
            messageColor = Color.Red
            isGameOver = true
        }
    }

    // 5. Función para reiniciar
//    fun resetGame() {
//        score = 0
//        isGameOver = false
//        message = ""
//        timeLeft = 5000L
//        shouldChangeImage = false
//    }

    fun resetGame() {
        score = 0
        isGameOver = false
        message = ""
        timeLeft = 5000L
        shouldChangeImage = true  // Forzar nuevo obstáculo
        currentObstacle = if (Random.nextBoolean()) "_" else "|"  // Nuevo obstáculo inmediato
    }

    // 6. Interfaz de usuario
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF81C784)) // Verde claro similar al de bienvenida
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Barra superior
            TopAppBar(
                title = {
                    Text(
                        "Carrera de Obstáculos",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Volver",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF3E2723),
                    titleContentColor = Color.White
                )
            )

            // Contenido principal
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Obstáculo (imagen aleatoria)
                Image(
                    painter = painterResource(
                        if (currentObstacle == "_") runImages[currentImageIndex]
                        else jumpImages[currentImageIndex]
                    ),
                    contentDescription = if (currentObstacle == "_") "Correr" else "Saltar",
                    modifier = Modifier.size(280.dp),
                    contentScale = ContentScale.Fit
                )

                // Temporizador
                Text(
                    text = "Tiempo: ${(timeLeft/1000f).toInt()}.${(timeLeft%1000/100)}s",
                    fontSize = 26.sp,
                    color = Color(0xFF3E2723)
                )

                // Mensaje de feedback
                if (message.isNotEmpty()) {
                    Text(
                        text = message,
                        color = messageColor,
                        fontSize = 24.sp,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }

                // Puntuación
                Text(
                    text = "Puntuación: $score",
                    fontSize = 28.sp,
                    color = Color(0xFF3E2723),
                    fontWeight = FontWeight.Bold
                )

                // Botones de acción
                Row(
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = { handleAction(true) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFD32F2F)), // Rojo más oscuro
                        enabled = !isGameOver,
                        modifier = Modifier.width(120.dp)
                    ) {
                        Text("CORRER", fontSize = 18.sp)
                    }

                    Button(
                        onClick = { handleAction(false) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF689F38)), // Verde más oscuro
                        enabled = !isGameOver,
                        modifier = Modifier.width(120.dp)
                    ) {
                        Text("SALTAR", fontSize = 18.sp)
                    }
                }

                // Botón de reinicio
                Button(
                    onClick = { resetGame() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF0288D1)), // Azul más oscuro
                    modifier = Modifier.width(200.dp)
                ) {
                    Text("REINICIAR JUEGO", fontSize = 18.sp)
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewLogicaCarreraScreen() {
    CarreraDeObstaculosTheme {
        LogicaCarreraScreen(rememberNavController())
    }
}