package com.ypillaca

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ypillaca.ui.theme.ContadorTheme
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ContadorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ComparadorEstados(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ComparadorEstados(modifier: Modifier = Modifier) {
    var isBlocked by rememberSaveable { mutableStateOf(false) }
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(32.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "\uD83D\uDD22",
                fontSize = 24.sp
            )
            Text(
                text = "Comparando estados",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }

        Button(
            onClick = { isBlocked = !isBlocked },
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF9C27B0)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = if (isBlocked) "Desbloquear" else "Bloquear",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }

        if (isBlocked) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "⛔",
                    fontSize = 20.sp
                )
                Text(
                    text = "Contador bloqueado",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Red
                )
            }
        }

        ContadorEfemero(isBlocked = isBlocked)

        ContadorPersistente(isBlocked = isBlocked)

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "🔄",
                fontSize = 24.sp
            )
            Text(
                text = "Rota la pantalla y observa qué contador se reinicia.",
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun ContadorEfemero(isBlocked: Boolean) {
    var contador by remember { mutableIntStateOf(0) }
    
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Ephemeral (remember): $contador",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = if (isBlocked) Color.Gray else Color.Unspecified
        )
        Button(
            onClick = { if (!isBlocked) contador++ },
            enabled = !isBlocked,
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isBlocked) Color.Gray else Color(0xFA8D5EBE)
            )
        ) {
            Text("+1")
        }
    }
}

@Composable
fun ContadorPersistente(isBlocked: Boolean) {
    var contador by rememberSaveable { mutableIntStateOf(0) }
    
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Persistente (rememberSaveable): $contador",
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = if (isBlocked) Color.Gray else Color.Unspecified
        )
        Button(
            onClick = { if (!isBlocked) contador++ },
            enabled = !isBlocked,
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isBlocked) Color.Gray else Color(0xFA8D5EBE)
            )
        ) {
            Text("+1")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ComparadorEstadosPreview() {
    ContadorTheme {
        ComparadorEstados()
    }
}
