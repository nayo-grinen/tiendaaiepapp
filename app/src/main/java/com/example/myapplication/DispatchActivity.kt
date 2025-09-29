package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme

class DispatchActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Si quieres usar el total enviado desde el catálogo:
        // val total = intent.getDoubleExtra("totalCompra", 0.0)

        setContent {
            MaterialTheme {
                DispatchScreen()
            }
        }
    }
}