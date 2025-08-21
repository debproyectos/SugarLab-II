package com.example.a02_calculadora

import LogicaCalculadora
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a02_calculadora.ui.theme._02CalculadoraTheme
import androidx.compose.ui.text.TextStyle
import java.io.InputStreamReader

@Composable
fun CalculatorUI() {
    val logica = LogicaCalculadora(LocalContext.current)
    var input by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf<Double?>(null) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val context = LocalContext.current

    val filePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        uri?.let {
            context.contentResolver.openInputStream(it)?.use { inputStream ->
                val lines = InputStreamReader(inputStream).readLines()
                val res = logica.calcularDesdeLineas(lines)
                if (res != null) {
                    resultado = res
                    errorMessage = null
                } else {
                    errorMessage = "No se han podido resolver las operaciones."
                    resultado = null
                }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = "Challenge 21!",
            style = MaterialTheme.typography.headlineLarge
        )

//        OutlinedTextField(
//            value = input,
//            onValueChange = { input = it },
//            label = { Text("Operación") },
//            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
//            modifier = Modifier.fillMaxWidth()
//        )

        // Reemplaza el OutlinedTextField actual por este:
//        var textFieldValue by remember { mutableStateOf(TextFieldValue(input)) }
//
//        OutlinedTextField(
//            value = textFieldValue,
//            onValueChange = { newValue ->
//                textFieldValue = newValue
//                input = newValue.text
//            },
//            label = { Text("Operación") },
//            modifier = Modifier.fillMaxWidth()
//        )


        // CON FILTRO DE CARACTERES:

        OutlinedTextField(
            value = input,
            onValueChange = { newText ->
                // Filtra caracteres no permitidos
                val filteredText = newText.filter { char ->
                    char.isDigit() ||
                            char == '.' ||
                            char == ',' ||
                            char == '+' ||
                            char == '-' ||
                            char == '*' ||
                            char == '/' ||
                            char == ' '
                }
                input = filteredText
            },
            label = { Text("Operación") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )


        resultado?.let {
            Text(
                text = "Resultado: $it",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.Green
            )
        }

        errorMessage?.let {
            Text(
                text = it,
                style = MaterialTheme.typography.headlineMedium,
                color = Color.Red
            )
        }

        val grid = listOf(
            listOf("7", "8", "9", "/"),
            listOf("4", "5", "6", "*"),
            listOf("1", "2", "3", "-"),
            listOf("0", ".", "C", "+")
        )

        GridButtons(grid) { valor ->
            when (valor) {
                "C" -> {
                    input = ""
                    resultado = null
                    errorMessage = null
                }
                "=" -> {
                    val operaciones = input.split(" ")
                        .filter { it.isNotBlank() }
                        .map { if (it == ",") "." else it }
                    if (logica.escribirOperaciones(operaciones)) {
                        resultado = logica.calcularResultado()
                        errorMessage = null
                    } else {
                        errorMessage = "No se han podido resolver las operaciones."
                        resultado = null
                    }
                }
                else -> {
                    input += if (valor in listOf("+", "-", "*", "/")) " $valor " else valor
                }
            }
        }

//        GridButtons(grid) { valor ->
//            when (valor) {
//                "C" -> {
//                    input = ""
//                    textFieldValue = TextFieldValue("")
//                    resultado = null
//                    errorMessage = null
//                }
//                else -> {
//                    input += valor
//                    textFieldValue = TextFieldValue(
//                        text = input,
//                        selection = TextRange(input.length) // Mueve el cursor al final
//                    )
//                }
//            }
//        }

        Button(
            onClick = {
                val operaciones = input.split(" ")
                    .filter { it.isNotBlank() }
                    .map { if (it == ",") "." else it }
                if (logica.escribirOperaciones(operaciones)) {
                    resultado = logica.calcularResultado()
                    errorMessage = null
                } else {
                    errorMessage = "No se han podido resolver las operaciones."
                    resultado = null
                }
            },

//            onClick = {
//                // Normaliza comas ANTES de split
//                val inputNormalizado = input.replace(",", ".")
//                val operaciones = inputNormalizado.split(" ")
//                    .filter { it.isNotBlank() }
//
//                if (logica.escribirOperaciones(operaciones)) {
//                    resultado = logica.calcularResultado()
//                    errorMessage = null
//                } else {
//                    errorMessage = "Formato inválido. Usa: '5.3 + 2'."
//                }
//            },

            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF228B22)),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp)
        ) {
            Text(
                text = "=",
                style = TextStyle(fontSize = 35.sp)
            )
        }

        Button(
            onClick = {
                filePickerLauncher.launch(arrayOf("text/plain"))
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Blue),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp)
        ) {
            Text(
                text = "Cargar y Calcular",
                style = TextStyle(fontSize = 20.sp)
            )
        }
    }
}

@Composable
fun GridButtons(
    grid: List<List<String>>,
    onButtonClick: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        for (rowItems in grid) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                for (item in rowItems) {
                    Button(
                        onClick = { onButtonClick(item) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = when {
                                item == "C" -> Color.Red
                                item in listOf("+", "-", "*", "/") -> Color(0xFF4682B4) // Darker light blue
                                else -> Color.DarkGray
                            }
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .padding(4.dp)
                    ) {
                        Text(item, style = TextStyle(fontSize = 35.sp))
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CalculatorUIPreview() {
    _02CalculadoraTheme {
        CalculatorUI()
    }
}