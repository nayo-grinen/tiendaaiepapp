package com.example.myapplication.ui

import android.content.Intent
import android.os.Bundle
<<<<<<< HEAD
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException

class RegisterActivity : ComponentActivity() {
    private lateinit var gClient: GoogleSignInClient
    private val RC_SIGN_IN = 9001
=======
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.myapplication.MainActivity
import com.example.myapplication.RegisterScreen // ⬅️ usamos el composable del paquete raíz
import com.example.myapplication.ui.theme.MyApplicationTheme

class RegisterActivity : ComponentActivity() {
>>>>>>> 2679e68 (primera subida)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

<<<<<<< HEAD
        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestEmail()
            .build()
        gClient = GoogleSignIn.getClient(this, gso)

        GoogleSignIn.getLastSignedInAccount(this)?.let {
            goToMenu(it)
            return
        }

        setContent {
            MyApplicationTheme {
                RegisterScreen { startActivityForResult(gClient.signInIntent, RC_SIGN_IN) }
            }
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == RC_SIGN_IN) {
            val task = GoogleSignIn.getSignedInAccountFromIntent(data)
            try {
                val account = task.getResult(ApiException::class.java)
                goToMenu(account)
            } catch (e: ApiException) {
                Toast.makeText(this, "Error de inicio de sesión", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun goToMenu(account: GoogleSignInAccount) {
        startActivity(Intent(this, MenuActivity::class.java).apply {
            putExtra("displayName", account.displayName)
            putExtra("email", account.email)
        })
        finish()
    }
}

@Composable
fun RegisterScreen(onGoogleClick: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(onClick = onGoogleClick) {
            Text("Continuar con Google")
        }
    }
=======
        setContent {
            MyApplicationTheme {
                RegisterScreen(
                    onRegistered = {
                        // Al terminar el registro, vamos al Main
                        startActivity(Intent(this, MainActivity::class.java))
                        finish()
                    }
                )
            }
        }
    }
>>>>>>> 2679e68 (primera subida)
}
