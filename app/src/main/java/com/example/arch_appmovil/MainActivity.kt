package com.example.arch_appmovil

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.arch_appmovil.ui.theme.ArchappmovilTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ArchappmovilTheme {
                VistaPrincipal()
            }
        }
    }
}
