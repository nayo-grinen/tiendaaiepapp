package com.example.myapplication.ui

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.example.myapplication.util.GeoUtils
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.google.android.gms.location.LocationServices

class DistanceActivity : ComponentActivity() {
    private val REQ_LOCATION = 100

    private var depotLat = -33.4372
    private var depotLon = -70.6506

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MyApplicationTheme {
                var distance by remember { mutableStateOf("--") }

                DistanceScreen(
                    depotLat = depotLat.toString(),
                    depotLon = depotLon.toString(),
                    distance = distance,
                    onCalculate = { lat, lon ->
                        depotLat = lat.toDoubleOrNull() ?: depotLat
                        depotLon = lon.toDoubleOrNull() ?: depotLon
                        getDistance { km ->
                            distance = if (km != null) "%.2f km".format(km) else "No disponible"
                        }
                    }
                )
            }
        }
    }

    private fun getDistance(callback: (Double?) -> Unit) {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
            != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.ACCESS_FINE_LOCATION), REQ_LOCATION)
            callback(null)
            return
        }
        val fused = LocationServices.getFusedLocationProviderClient(this)
        fused.lastLocation.addOnSuccessListener { loc ->
            if (loc != null) {
                val km = GeoUtils.haversineKm(loc.latitude, loc.longitude, depotLat, depotLon)
                callback(km)
            } else {
                Toast.makeText(this, "Activa GPS", Toast.LENGTH_SHORT).show()
                callback(null)
            }
        }.addOnFailureListener { callback(null) }
    }
}

@Composable
fun DistanceScreen(depotLat: String, depotLon: String, distance: String, onCalculate: (String, String) -> Unit) {
    var lat by remember { mutableStateOf(depotLat) }
    var lon by remember { mutableStateOf(depotLon) }

    Column(modifier = Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center) {
        Text("Coordenadas Bodega (Plaza de Armas)")
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(value = lat, onValueChange = { lat = it }, label = { Text("Latitud") })
        OutlinedTextField(value = lon, onValueChange = { lon = it }, label = { Text("Longitud") })
        Spacer(Modifier.height(16.dp))
        Button(onClick = { onCalculate(lat, lon) }, modifier = Modifier.fillMaxWidth()) {
            Text("Calcular distancia")
        }
        Spacer(Modifier.height(16.dp))
        Text("Resultado: $distance")
    }
}
