package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme

class CatalogActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                CatalogScreen(
                    onCheckout = { total ->
                        startActivity(
                            Intent(this, DispatchActivity::class.java)
                                .putExtra("totalCompra", total)
                        )
                    }
                )
            }
        }
    }
}
