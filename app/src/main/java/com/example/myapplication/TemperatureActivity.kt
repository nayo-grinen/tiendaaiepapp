package com.example.myapplication.ui

import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.app.NotificationCompat
import com.example.myapplication.ui.theme.MyApplicationTheme

class TemperatureActivity : ComponentActivity() {
    private val channelId = "cold_chain"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        createChannel()

        setContent {
            MyApplicationTheme {
                var temp by remember { mutableStateOf("") }
                var status by remember { mutableStateOf("Estado: —") }

                TemperatureScreen(
                    temp = temp,
                    status = status,
                    onTempChange = { temp = it },
                    onCheck = {
                        val value = temp.toDoubleOrNull()
                        if (value == null) {
                            status = "Ingresa un número válido"
                        } else {
                            val threshold = -18.0
                            if (value > threshold) {
                                status = "ALERTA: $value°C > $threshold°C"
                                notifyAlarm(value, threshold)
                            } else {
                                status = "OK: $value°C dentro del umbral"
                            }
                        }
                    }
                )
            }
        }
    }

    private fun createChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val ch = NotificationChannel(channelId, "Cadena de frío", NotificationManager.IMPORTANCE_HIGH)
            val mgr = getSystemService(NotificationManager::class.java)
            mgr.createNotificationChannel(ch)
        }
    }

    private fun notifyAlarm(temp: Double, threshold: Double) {
        val mgr = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        val notif = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(android.R.drawable.stat_notify_error)
            .setContentTitle("Alerta de temperatura")
            .setContentText("Congelador $temp°C > umbral $threshold°C")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .build()
        mgr.notify(1, notif)
    }
}

@Composable
fun TemperatureScreen(temp: String, status: String, onTempChange: (String) -> Unit, onCheck: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center) {
        OutlinedTextField(value = temp, onValueChange = onTempChange, label = { Text("Temperatura °C") })
        Spacer(Modifier.height(16.dp))
        Button(onClick = onCheck, modifier = Modifier.fillMaxWidth()) {
            Text("Comprobar temperatura")
        }
        Spacer(Modifier.height(16.dp))
        Text(status)
    }
}
