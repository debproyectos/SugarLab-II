
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import com.example.piedrapapeltijera.R
import com.example.piedrapapeltijera.ui.theme.PiedraPapelTijeraTheme


//@Preview(showBackground = true)
@Composable
fun BienvenidaScreen(onStartClicked: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xff6b94a4)), // Cierre correcto del modifier
        contentAlignment = Alignment.Center
    ) {

        Image(
            painter = painterResource(R.drawable.juego), // Reemplaza "nombre_sol"
            contentDescription = "piedra",
            modifier = Modifier.size(300.dp) // Ajusta el tamaño
                .offset( y = (50).dp)  // Desplazamiento (x, y)
        )

        Column(  // <-- Usa Column para organizar Text + Button verticalmente
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp)
        ) {
            // Contenedor Box para controlar la rotación
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .padding(vertical = 0.dp)
                    .offset(y = (-140).dp)
                    //.rotate(-40f)


            ) {
                Text(
                    text = "...Piedra, papel o...\n¡¿¿TIJERA??!",
                    textAlign = TextAlign.Center,
                    fontSize = 36.sp,
                    //fontFamily = FontFamily(Font(R.font.calibri)),
                    fontWeight = FontWeight.Bold,
                    style = TextStyle(  // Falta esto para el shadow
                        shadow = Shadow(
                            color = Color.White,  // Color de la sombra
                            offset = Offset(x = 0f, y = 0f),  // Desplazamiento (x, y)
                            blurRadius = 8f  // Difuminado
                        )),
                    //lineHeight = 72.sp,
                    color = Color(0xFF3E2723),
                    modifier = Modifier.width(600.dp) // Ancho amplio para contener el texto rotado
                )
            }

            // Botón "Vamos!"
            Button(
                onClick = onStartClicked,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFA726)),
                modifier = Modifier
                    .padding(top = 20.dp)  // Espacio solo arriba del botón
                    .offset(y = 180.dp)    // Ajuste fino de posición
            ) {
                Text("Jugar!", fontSize = 36.sp)
            }

        }
    }
}


@Preview(showBackground = true)
@Composable
fun BienvenidaScreenPreview() {
    PiedraPapelTijeraTheme {
        BienvenidaScreen(
            onStartClicked = {}  // Lambda vacía para la preview
        )
    }
}