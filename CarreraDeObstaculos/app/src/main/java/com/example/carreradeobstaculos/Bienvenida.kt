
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
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.carreradeobstaculos.ui.theme.CarreraDeObstaculosTheme
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import com.example.carreradeobstaculos.R


//@Preview(showBackground = true)
@Composable
fun BienvenidaScreen(onStartClicked: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(Color(0xFFA5D6A7), Color(0xFF80DEEA)) // Verde clarito + celeste
                )
            ),
        contentAlignment = Alignment.Center
    ) {

        Image(
            painter = painterResource(R.drawable.sol), // Reemplaza "nombre_sol"
            contentDescription = "Sol decorativo",
            modifier = Modifier.size(150.dp) // Ajusta el tamaño
                .offset( x = (100).dp, y = (-220).dp)  // Desplazamiento (x, y)
        )

        Column(  // <-- Usa Column para organizar Text + Button verticalmente
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp)
        ) {
            // Contenedor Box para controlar la rotación
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .padding(vertical = 56.dp)
                    .rotate(-40f)
            ) {
                Text(
                    text = "¡¡Turbo Brinco a lo Loco!!",
                    textAlign = TextAlign.Center,
                    fontSize = 64.sp,
                    fontFamily = FontFamily(Font(R.font.calibri)),
                    fontWeight = FontWeight.Bold,
                    style = TextStyle(  // Falta esto para el shadow
                    shadow = Shadow(
                        color = Color.White,  // Color de la sombra
                        offset = Offset(4f, 4f),  // Desplazamiento (x, y)
                        blurRadius = 8f  // Difuminado
                    )),
                    lineHeight = 72.sp,
                    color = Color(0xFF3E2723),
                    modifier = Modifier.width(600.dp) // Ancho amplio para contener el texto rotado
                )
            }

        // Botón "Vamos!"
        Button(
            onClick = onStartClicked,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFFA726)
            ),
            modifier = Modifier.padding(top = 80.dp)
        ) {
            Text(
                "Vamos!", //AL AGRANDAR LA LETRA SE AGRANDA EL TAMAÑO DEL BOTON
                fontSize = 36.sp,)
        }

    }
}}


@Preview(showBackground = true)
@Composable
fun BienvenidaScreenPreview() {
    CarreraDeObstaculosTheme {
        BienvenidaScreen(
            onStartClicked = {}  // Lambda vacía para la preview
        )
    }
}