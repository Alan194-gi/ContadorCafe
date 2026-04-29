package com.example.contadorcafe
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.contadorcafe.ui.theme.ContadorCafeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ContadorCafeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ContadorCafeScreen()
                }
            }
        }
    }
}

@Composable
fun ContadorCafeScreen() {

    var contador by remember { mutableStateOf(0) }

    ContadorContent(
        contador = contador,
        onAñadirTaza = { contador++ },
        onReiniciar = { contador = 0 }
    )
}

@Composable
fun ContadorContent(
    contador: Int,
    onAñadirTaza: () -> Unit,
    onReiniciar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "☕ Contador de Café",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF6D4C41)
        )

        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = "$contador",
            fontSize = 72.sp,
            fontWeight = FontWeight.Bold,
            color = if (contador > 10) Color.Red else Color(0xFF5D4037)
        )

        Text(
            text = if (contador == 1) "taza" else "tazas",
            fontSize = 24.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(40.dp))

        if (contador == 10) {
            Text(
                text = "¡Demasiada cafeína!",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFF9800)
            )
            Spacer(modifier = Modifier.height(20.dp))
        }
        if (contador > 10) {
            Text(
                text = "ADVERTENCIA: ¡NIVEL CRÍTICO DE CAFEÍNA!",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Red
            )
            Spacer(modifier = Modifier.height(20.dp))
        }

        Button(
            onClick = onAñadirTaza,
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF795548)
            )
        ) {
            Text(
                text = "Añadir taza (+1)",
                fontSize = 20.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))


        OutlinedButton(
            onClick = onReiniciar,
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = Color(0xFF795548)
            )
        ) {
            Text(
                text = "Reiniciar",
                fontSize = 20.sp
            )
        }
    }
}