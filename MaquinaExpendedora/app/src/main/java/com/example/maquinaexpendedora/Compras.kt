package com.example.maquinaexpendedora

import android.media.MediaPlayer
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.delay

// Modelo de datos para los productos
data class Producto(
    val id: Int,
    val nombre: String,
    val precio: Int,
    val imagen: Int,
    var cantidad: Int
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Compras(navController: NavController) {
    val context = LocalContext.current
    var mediaPlayer: MediaPlayer? by remember { mutableStateOf(null) }

    // Solo reproducir música si no estamos en modo preview
    if (!LocalInspectionMode.current) {
        DisposableEffect(Unit) {
            mediaPlayer = MediaPlayer.create(context, R.raw.musica1).apply {
                isLooping = true
                start()
            }

            onDispose {
                mediaPlayer?.release()
            }
        }
    }

    // Estado para el crédito actual
    var credito by remember { mutableIntStateOf(0) }

    // Estado para el mensaje de resultado
    var mensajeResultado by remember { mutableStateOf("") }

    // Estado para el carrito de compras
    var productosSeleccionados by remember { mutableStateOf(mapOf<Producto, Int>()) }

    // Estado para limpiar el mensaje después de 3 segundos
    LaunchedEffect(mensajeResultado) {
        if (mensajeResultado.isNotEmpty()) {
            delay(3000)
            mensajeResultado = ""
        }
    }

    // Lista de productos disponibles
    val productos = remember {
        mutableListOf(
            Producto(1, "Agua", 100, R.drawable.agua, 5),
            Producto(2, "Refresco", 200, R.drawable.refresco, 3),
            Producto(3, "Snack", 150, R.drawable.snack, 7),
            Producto(4, "Chocolate", 120, R.drawable.chocolate, 4),
            Producto(5, "Café", 180, R.drawable.cafe, 6)
        )
    }

    // Monedas disponibles
    val monedas = listOf(5, 10, 50, 100, 200)

    // Imágenes de monedas
    val imagenesMonedas = mapOf(
        5 to R.drawable.coin5,
        10 to R.drawable.coin10,
        50 to R.drawable.coin50,
        100 to R.drawable.coin100_2,
        200 to R.drawable.coin200
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Comprando ando...", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Volver",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFE000FF)
                )
            )
        },
        containerColor = Color.Transparent
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Fondo
            Image(
                painter = painterResource(id = R.drawable.maquina2),
                contentDescription = "Fondo",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            // Contenido principal
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                // Sección de crédito
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(92.dp)
                        .padding(8.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xCCFFFFFF)
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "CRÉDITO ACTUAL",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF2E86AB),
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                //.padding(0.5.dp)
                        )
                        Text(
                            text = "$credito céntimos",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                // Sección para agregar monedas
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 32.dp, vertical = 8.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xAA000000)
                    )
                ) {
                    Text(
                        text = "INSERTAR MONEDAS",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF00F5FF),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp, horizontal = 8.dp),
                        textAlign = TextAlign.Center,
                        letterSpacing = 2.sp
                    )
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    monedas.forEach { moneda ->
                        Card(
                            modifier = Modifier
                                .width(60.dp)
                                .padding(4.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xAA000000)
                            )
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(8.dp)
                            ) {
                                IconButton(
                                    onClick = { credito += moneda },
                                    modifier = Modifier.size(60.dp)
                                ) {
                                    Image(
                                        painter = painterResource(id = imagenesMonedas[moneda] ?: R.drawable.defaultcoin),
                                        contentDescription = "Moneda de $moneda céntimos",
                                        modifier = Modifier
                                            .size(50.dp)
                                            .clip(CircleShape)
                                    )
                                }
                                Text(
                                    text = "$moneda ¢",
                                    color = Color(0xFFFFFF33),
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                // Sección de productos
                Text(
                    text = "ELEGIR PRODUCTOS",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    letterSpacing = 2.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 1.dp)
                )

                // Lista de productos disponibles
                LazyColumn(
                    modifier = Modifier
                        .weight(0.8f)
                        .padding(8.dp)
                ) {
                    items(productos) { producto ->
                        ProductoItem(
                            producto = producto,
                            credito = credito,
                            onComprarClick = {
                                if (credito >= producto.precio && producto.cantidad > 0) {
                                    // Agregar al carrito
                                    val nuevaCantidad = (productosSeleccionados[producto] ?: 0) + 1
                                    productosSeleccionados = productosSeleccionados + (producto to nuevaCantidad)

                                    mensajeResultado = "✔ ${producto.nombre} agregado"
                                } else {
                                    mensajeResultado = "❌ Crédito insuficiente o producto agotado"
                                }
                            }
                        )
                    }
                }

                // Sección de productos seleccionados
                if (productosSeleccionados.isNotEmpty()) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp, vertical = 8.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xCCFFFFFF)
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = "TU SELECCIÓN",
                                color = Color(0xFF2E86AB),
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(bottom = 8.dp)
                            )

                            // Lista de productos seleccionados
                            productosSeleccionados.forEach { (producto, cantidad) ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "${producto.nombre} x $cantidad",
                                        color = Color.Black,
                                        fontSize = 16.sp
                                    )
                                    Text(
                                        text = "${producto.precio * cantidad} ¢",
                                        color = Color(0xFF09830A),
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }

                            // Línea divisoria
                            Spacer(modifier = Modifier.height(8.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(1.dp)
                                    .background(Color(0x802E86AB))
                            )

                            // Total parcial
                            val totalSeleccionado = productosSeleccionados.entries.sumOf { (producto, cantidad) ->
                                producto.precio * cantidad
                            }
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "TOTAL PARCIAL:",
                                    color = Color.Black,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "$totalSeleccionado ¢",
                                    color = Color(0xFF09830A),
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                // Botón de compra y resultado
                Button(
                    onClick = {
                        if (productosSeleccionados.isNotEmpty()) {
                            // Calcular total de la compra
                            val totalCompra = productosSeleccionados.entries.sumOf { (producto, cantidad) ->
                                producto.precio * cantidad
                            }

                            if (credito >= totalCompra) {
                                // Procesar compra: actualizar inventario
                                productosSeleccionados.forEach { (producto, cantidad) ->
                                    producto.cantidad -= cantidad
                                }

                                // Calcular vuelto
                                val vuelto = credito - totalCompra

                                // Resetear estados
                                productosSeleccionados = emptyMap()

                                // Mostrar mensaje de éxito
                                mensajeResultado = "✅ Compra realizada! Vuelto: $vuelto ¢"

                                // Resetear crédito (opcional, depende de tu lógica)
                                credito = vuelto
                            } else {
                                mensajeResultado = "❌ Crédito insuficiente. Faltan ${totalCompra - credito} ¢"
                            }
                        } else {
                            mensajeResultado = "ℹ️ Selecciona al menos un producto"
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF00FFFF)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 32.dp, vertical = 8.dp)
                        .height(50.dp)
                ) {
                    Text("REALIZAR COMPRA", color = Color.Black, fontSize = 18.sp)
                }

                // Mensaje de resultado
                if (mensajeResultado.isNotEmpty()) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (mensajeResultado.startsWith("❌")) Color(0x55210C0C)
                            else if (mensajeResultado.startsWith("✅")) Color(0xB2151F15)
                            else Color(0xFFFFFFFF) // color cambiado, antes 0000FF55
                        )
                    ) {
                        Text(
                            text = mensajeResultado,
                            color = if (mensajeResultado.startsWith("❌")) Color.Red
                            else if (mensajeResultado.startsWith("✅")) Color(0xB200FF00)
                            else Color.Blue,
                            fontSize = 16.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ProductoItem(
    producto: Producto,
    credito: Int,
    onComprarClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xCCFFFFFF)
        )
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = producto.imagen),
                contentDescription = producto.nombre,
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(8.dp))
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 16.dp)
            ) {
                Text(
                    text = producto.nombre,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Text(
                    text = "${producto.precio} céntimos C/U",
                    fontSize = 16.sp,
                    color = Color.DarkGray
                )
                Text(
                    text = "Disponibles: ${producto.cantidad}",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (producto.cantidad > 0) Color(0xFF09830A) else Color.Red
                )
            }

            Button(
                onClick = onComprarClick,
                enabled = credito >= producto.precio && producto.cantidad > 0,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2E86AB)
                ),
                modifier = Modifier
                    .height(36.dp)
                    .width(80.dp)
            ) {
                Text("+", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

// Preview (sin música)
@Preview(showBackground = true, device = "id:pixel_5")
@Composable
fun ComprasPreview() {
    val navController = rememberNavController()
    Compras(navController = navController)
}