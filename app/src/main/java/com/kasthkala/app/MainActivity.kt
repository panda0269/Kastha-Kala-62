package com.kasthkala.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.kasthkala.app.navigation.AppNavigation
import com.kasthkala.app.ui.theme.KasthKalaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KasthKalaTheme {
                // Toggle between Kannada and English
                var useKannada by remember { mutableStateOf(value = false) }
                Surface(modifier = Modifier.fillMaxSize()) {
                    AppNavigation(useKannada = useKannada)
                }
            }
        }
    }
}
