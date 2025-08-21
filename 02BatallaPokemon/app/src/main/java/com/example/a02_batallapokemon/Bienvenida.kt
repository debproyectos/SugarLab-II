
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a02_batallapokemon.R

@Composable
fun PantallaBienvenida(
    onBotonLucharClick: () -> Unit = {} // Cambiado a función normal y valor por defecto
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF3B4CCA)),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Logo de la app",
            modifier = Modifier.padding(bottom = 150.dp).size(400.dp)
        )

//        Button(
//            onClick = onBotonLucharClick,
//            modifier = Modifier
//                .offset(y = (-80).dp)
//                .padding(top = 1.dp)
//                .width(200.dp), // Ancho fijo (opcional)
//
//
//            colors = ButtonDefaults.buttonColors(
//                containerColor = Color(0xFFFFDE00) // Amarillo al botón (FFDE00)
//            )
//
//
//        ) {
//            Text(
//                text = "¡A luchar!",
//                color = Color(0xFF940D0D), // Color del texto (negro para contraste)
//                fontSize = 32.sp, // Tamaño aumentado
//                fontWeight = FontWeight.Bold  // Texto en negrita
//            )
//        }

        Button(
            onClick = onBotonLucharClick,
            modifier = Modifier
                .width(220.dp)
                .offset(y = (-80).dp)
                .padding(top = 1.dp)
                .border(
                    width = 6.dp,  // Grosor del borde
                    color = Color.White,  // Color blanco
                    shape = RoundedCornerShape(12.dp)  // Esquinas redondeadas (ajusta el valor)
                ),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFFDE00)  // Fondo amarillo
            )
        ) {
            Text(
                text = "A luchar!",
                color = Color(0xFF940D0D),
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )
        }


    }
}

// Preview corregida
@Preview(showSystemUi = true, showBackground = true)
@Composable
fun PreviewPantallaBienvenida() {
    PantallaBienvenida() // Ahora funciona porque tiene valor por defecto
}