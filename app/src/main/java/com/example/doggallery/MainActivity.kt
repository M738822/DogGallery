package com.example.doggallery

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.doggallery.ui.DogApp
import com.example.doggallery.ui.theme.DogGalleryTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Establece el contenido de la UI usando Jetpack Compose
        setContent {
            DogGalleryTheme {  // Aplica el tema personalizado de la app
                DogApp()       // Lanza la UI principal de la app
            }
        }
    }
}
