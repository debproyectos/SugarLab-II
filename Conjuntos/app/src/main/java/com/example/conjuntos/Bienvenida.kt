package com.example.conjuntos

// Todos los IMPORTS deben ir al inicio del archivo:
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController


// Función principal:
@Composable
fun BienvenidaScreen(navController: NavController) {


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
//        Text(
//            text = "Evaluando conjuntos",
//            fontSize = 48.dp,
//            fontWeight = FontWeight.Bold,
//            fontStyle = FontStyle.Italic,
//            modifier = Modifier.padding(bottom = 44.dp)
//                .offset( x = 84.dp, y = -100.dp)
//        )

        Text(
            text = "Evaluando conjuntos",  // Asegúrate de que sea String (no AnnotatedString u otro tipo)
            modifier = Modifier
                .padding(44.dp)  // Usa .dp (no cpp)
                .offset(x = 50.dp, y = (-80).dp),  // Offset con paréntesis para valores negativos
            fontSize = 42.sp,  // .sp para texto
            fontWeight = FontWeight.Bold,
            fontStyle = FontStyle.Italic,  // Corregido: "Italic" (no Itable)
            color = Color.Black  // Añade color explícito si es necesario
        )

        // Imagen (corregido):
        Image(
            painter = painterResource(id = R.drawable.conjunto),
            contentDescription = "Imagen de conjunto",
            modifier = Modifier
                .size(200.dp)
                .padding(bottom = 36.dp)
                .offset(x = 0.dp, y = -50.dp)
        )

        Button(
            onClick = { navController.navigate("logica")},
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Black,
                contentColor = Color.White
            ),
            modifier = Modifier
                .width(200.dp)
                .height(56.dp)
        ) {
            Text(
                "Ingresar",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold)
        }
    }
}

// Preview:
@Preview
@Composable
fun PreviewBienvenida() {
    BienvenidaScreen(navController = rememberNavController())
}