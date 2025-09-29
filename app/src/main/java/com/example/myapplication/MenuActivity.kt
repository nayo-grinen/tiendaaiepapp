package com.example.myapplication.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MenuActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val name = intent.getStringExtra("displayName") ?: "Usuario"

        setContent {
            MyApplicationTheme {
                MenuScreen(name,
                    onDistance = { startActivity(Intent(this, DistanceActivity::class.java)) },
                    onTemp = { startActivity(Intent(this, TemperatureActivity::class.java)) }
                )
            }
        }
    }
}

@Composable
fun MenuScreen(userName: String, onDistance: () -> Unit, onTemp: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Hola, $userName", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(32.dp))
        Button(onClick = onDistance, modifier = Modifier.fillMaxWidth()) {
            Text("Calcular distancia (Haversine)")
        }
        Spacer(Modifier.height(16.dp))
        Button(onClick = onTemp, modifier = Modifier.fillMaxWidth()) {
            Text("Controlar temperatura")
        }
    }
}
