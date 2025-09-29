package com.example.myapplication

<<<<<<< HEAD
import android.util.Patterns
import androidx.compose.foundation.layout.*
=======
import android.widget.Toast
import android.util.Patterns
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
>>>>>>> 2679e68 (primera subida)
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
<<<<<<< HEAD
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import com.example.myapplication.data.UserPrefs
=======
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.UserPrefs
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
>>>>>>> 2679e68 (primera subida)
import kotlinx.coroutines.launch

@Composable
fun RegisterScreen(onRegistered: () -> Unit = {}) {

    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()

<<<<<<< HEAD
=======
    val auth = remember { FirebaseAuth.getInstance() }
    val dbRef = remember { FirebaseDatabase.getInstance().reference }

>>>>>>> 2679e68 (primera subida)
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var pass2 by remember { mutableStateOf("") }
    var accept by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    var loading by remember { mutableStateOf(false) }

    fun validate(): String? {
        if (name.isBlank()) return "Ingresa tu nombre."
        if (email.isBlank() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) return "Correo no válido."
        if (pass.length < 6) return "La contraseña debe tener al menos 6 caracteres."
        if (pass != pass2) return "Las contraseñas no coinciden."
        if (!accept) return "Debes aceptar los términos."
        return null
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Registro de usuario", style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = name, onValueChange = { name = it },
                label = { Text("Nombre") }, singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = email, onValueChange = { email = it },
                label = { Text("Correo") }, singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = pass, onValueChange = { pass = it },
                label = { Text("Contraseña") }, singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = pass2, onValueChange = { pass2 = it },
                label = { Text("Confirmar contraseña") }, singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = accept, onCheckedChange = { accept = it })
                Spacer(Modifier.width(8.dp))
                Text("Acepto términos y condiciones")
            }

            if (error != null) {
                Spacer(Modifier.height(8.dp))
                Text(error!!, color = MaterialTheme.colorScheme.error)
            }

            Spacer(Modifier.height(16.dp))
            Button(
                onClick = {
                    val v = validate()
                    if (v != null) {
                        error = v
                        return@Button
                    }
                    error = null
                    loading = true
<<<<<<< HEAD
                    scope.launch {
                        // Guardar “sesión” localmente
                        UserPrefs.saveUser(ctx, name.trim(), email.trim())
                        loading = false
                        onRegistered()
                    }
=======

                    auth.createUserWithEmailAndPassword(email.trim(), pass)
                        .addOnCompleteListener { task ->
                            if (!task.isSuccessful) {
                                loading = false
                                error = task.exception?.localizedMessage ?: "No se pudo registrar."
                                return@addOnCompleteListener
                            }
                            val uid = auth.currentUser?.uid
                            if (uid == null) {
                                loading = false
                                error = "No se obtuvo UID de usuario."
                                return@addOnCompleteListener
                            }
                            val userData = mapOf(
                                "name" to name.trim(),
                                "email" to email.trim(),
                                "createdAt" to System.currentTimeMillis()
                            )
                            dbRef.child("users").child(uid).setValue(userData)
                                .addOnCompleteListener { t2 ->
                                    loading = false
                                    if (!t2.isSuccessful) {
                                        error = t2.exception?.localizedMessage ?: "No se guardó en la BD."
                                    } else {
                                        // guardar local (opcional)
                                        scope.launch { UserPrefs.saveUser(ctx, name.trim(), email.trim()) }
                                        Toast.makeText(ctx, "Usuario registrado", Toast.LENGTH_SHORT).show()
                                        onRegistered()
                                    }
                                }
                        }
>>>>>>> 2679e68 (primera subida)
                },
                enabled = !loading,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (loading) "Guardando..." else "Registrarme")
            }
        }
    }
}
