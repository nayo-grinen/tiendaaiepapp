@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.myapplication

import android.Manifest
import android.annotation.SuppressLint
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.LocationSettingsRequest
import com.google.android.gms.location.Priority
import com.google.android.gms.location.SettingsClient
import com.google.android.gms.tasks.CancellationTokenSource
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ServerValue
import java.util.Locale

class GuardarUbicacionActivity : ComponentActivity() {

    private val auth by lazy { FirebaseAuth.getInstance() }
    private val db by lazy { FirebaseDatabase.getInstance().reference }
    private val fused by lazy { LocationServices.getFusedLocationProviderClient(this) }
    private val settingsClient: SettingsClient by lazy { LocationServices.getSettingsClient(this) }

    // Lanzador de permisos
    private val requestLocPermission = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { /* no-op */ }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val user = auth.currentUser
        val displayName = user?.displayName ?: "Usuario"
        val email = user?.email ?: ""

        setContent {
            MaterialTheme {
                var lat by remember { mutableStateOf<Double?>(null) }
                var lng by remember { mutableStateOf<Double?>(null) }
                var acc by remember { mutableStateOf<Float?>(null) }
                var loading by remember { mutableStateOf(false) }
                var info by remember { mutableStateOf<String?>(null) }
                var err by remember { mutableStateOf<String?>(null) }

                // Estado del dropdown
                var seleccion by remember { mutableStateOf("Alta precisión") }
                val priority = when (seleccion) {
                    "Alta precisión" -> Priority.PRIORITY_HIGH_ACCURACY
                    "Equilibrada"    -> Priority.PRIORITY_BALANCED_POWER_ACCURACY
                    else             -> Priority.PRIORITY_LOW_POWER
                }

                Scaffold(
                    topBar = {
                        CenterAlignedTopAppBar(
                            title = { Text("Guardar ubicación") },
                            navigationIcon = {
                                IconButton(onClick = { finish() }) {
                                    Icon(Icons.Filled.ArrowBack, contentDescription = "Volver")
                                }
                            }
                        )
                    }
                ) { inner ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(inner)
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "Hola, $displayName",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        if (email.isNotBlank()) {
                            Spacer(Modifier.height(4.dp))
                            Text(email, style = MaterialTheme.typography.bodyMedium)
                        }

                        Spacer(Modifier.height(16.dp))
                        Text("Precisión de ubicación", style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(8.dp))
                        PrecisionDropdown(
                            options = listOf("Alta precisión", "Equilibrada", "Ahorro batería"),
                            selected = seleccion,
                            onSelected = { seleccion = it }
                        )

                        Spacer(Modifier.height(16.dp))

                        Card(Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(16.dp)) {
                                Text("Lectura actual", style = MaterialTheme.typography.titleMedium)
                                Spacer(Modifier.height(8.dp))
                                Text("Lat: ${lat?.format(6) ?: "—"}")
                                Text("Lng: ${lng?.format(6) ?: "—"}")
                                Text("Precisión: ${acc?.let { "${it.toInt()} m" } ?: "—"}")
                                info?.let {
                                    Spacer(Modifier.height(8.dp))
                                    Text(it, color = MaterialTheme.colorScheme.primary)
                                }
                                err?.let {
                                    Spacer(Modifier.height(8.dp))
                                    Text(it, color = MaterialTheme.colorScheme.error)
                                }
                            }
                        }

                        Spacer(Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            OutlinedButton(
                                onClick = {
                                    leerUbicacionSegura(
                                        priority = priority,
                                        onStart = {
                                            loading = true; info = "Obteniendo ubicación…"; err = null
                                        },
                                        onResult = { la, lo, ac ->
                                            loading = false; info = "Ubicación actualizada."
                                            lat = la; lng = lo; acc = ac
                                        },
                                        onError = { m ->
                                            loading = false; err = m; info = null
                                        }
                                    )
                                },
                                modifier = Modifier.weight(1f),
                                enabled = !loading
                            ) {
                                Icon(Icons.Filled.MyLocation, contentDescription = null)
                                Spacer(Modifier.width(8.dp))
                                Text("Obtener")
                            }

                            Button(
                                onClick = {
                                    leerUbicacionSegura(
                                        priority = priority,
                                        onStart = {
                                            loading = true; info = "Obteniendo ubicación…"; err = null
                                        },
                                        onResult = { la, lo, ac ->
                                            lat = la; lng = lo; acc = ac
                                            guardarEnDb(
                                                lat = la,
                                                lng = lo,
                                                accuracy = ac?.toDouble()
                                            ) { ok, e ->
                                                loading = false
                                                if (ok) {
                                                    info = "Ubicación guardada."
                                                    err = null
                                                    Toast.makeText(this@GuardarUbicacionActivity, "Ubicación guardada.", Toast.LENGTH_SHORT).show()
                                                } else {
                                                    info = null
                                                    err = e ?: "No se pudo guardar."
                                                }
                                            }
                                        },
                                        onError = { m ->
                                            loading = false; err = m; info = null
                                        }
                                    )
                                },
                                modifier = Modifier.weight(1f),
                                enabled = !loading
                            ) {
                                Icon(Icons.Filled.Save, contentDescription = null)
                                Spacer(Modifier.width(8.dp))
                                Text(if (loading) "Guardando…" else "Guardar")
                            }
                        }
                    }
                }
            }
        }
    }

    // ===== Helpers de permisos y settings =====

    private fun hasLocationPermission(): Boolean {
        val fine = ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
        val coarse = ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION)
        return fine == PackageManager.PERMISSION_GRANTED || coarse == PackageManager.PERMISSION_GRANTED
    }

    private fun requestLocationPermission() {
        requestLocPermission.launch(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION
            )
        )
    }

    /** Intenta guiar al usuario a activar ubicación si está desactivada. */
    private fun checkLocationSettings(priority: Int, onReady: () -> Unit, onFail: (String) -> Unit) {
        val req = LocationRequest.Builder(priority, /* interval */ 10_000L).build()
        val settingsReq = LocationSettingsRequest.Builder().addLocationRequest(req).build()
        settingsClient.checkLocationSettings(settingsReq)
            .addOnSuccessListener { onReady() }
            .addOnFailureListener {
                onFail("Activa los servicios de ubicación (GPS) e inténtalo nuevamente.")
            }
    }

    // ===== Lectura y guardado =====

    /**
     * Llama a getCurrentLocation de forma segura: verifica permiso, captura SecurityException
     * y valida ajustes de ubicación. Con esto evitas el warning de lint y fallos en runtime.
     */
    private fun leerUbicacionSegura(
        priority: Int,
        onStart: () -> Unit,
        onResult: (Double, Double, Float?) -> Unit,
        onError: (String) -> Unit
    ) {
        if (!hasLocationPermission()) {
            requestLocationPermission()
            onError("Se requieren permisos de ubicación.")
            return
        }

        onStart()
        checkLocationSettings(
            priority = priority,
            onReady = {
                val cts = CancellationTokenSource()
                try {
                    @SuppressLint("MissingPermission")
                    val task = fused.getCurrentLocation(priority, cts.token)
                    task
                        .addOnSuccessListener { loc ->
                            if (loc == null) {
                                onError("No se pudo obtener ubicación (intenta nuevamente).")
                            } else if (loc.isFromMockProvider) {
                                onError("Ubicación simulada detectada.")
                            } else {
                                onResult(loc.latitude, loc.longitude, loc.accuracy)
                            }
                        }
                        .addOnFailureListener { ex ->
                            onError(ex.localizedMessage ?: "Error obteniendo ubicación.")
                        }
                } catch (se: SecurityException) {
                    onError("Permiso revocado o insuficiente: ${se.message}")
                }
            },
            onFail = { msg -> onError(msg) }
        )
    }

    private fun guardarEnDb(
        lat: Double,
        lng: Double,
        accuracy: Double?,
        callback: (ok: Boolean, error: String?) -> Unit
    ) {
        val uid = auth.currentUser?.uid ?: run {
            callback(false, "No hay usuario autenticado.")
            return
        }
        val data = mutableMapOf<String, Any>(
            "lat" to lat,
            "lng" to lng,
            "at" to ServerValue.TIMESTAMP
        )
        if (accuracy != null && !accuracy.isNaN()) data["accuracy"] = accuracy

        db.child("users").child(uid).child("lastLocation").updateChildren(data)
            .addOnSuccessListener { callback(true, null) }
            .addOnFailureListener { e -> callback(false, e.localizedMessage) }
    }
}

// =================== UI COMPONENTES ===================

@Composable
private fun PrecisionDropdown(
    options: List<String>,
    selected: String,
    onSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = Modifier.fillMaxWidth()
    ) {
        OutlinedTextField(
            value = selected,
            onValueChange = {},
            readOnly = true,
            label = { Text("Modo") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth()
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}

// =================== EXTENSIONES ===================

private fun Double.format(digits: Int) = "%.${digits}f".format(Locale.US, this)
