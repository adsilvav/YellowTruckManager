package com.example.yellowtruckmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.example.yellowtruckmanager.ui.screens.LoginScreen
import com.example.yellowtruckmanager.ui.theme.YellowTruckManagerTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            YellowTruckManagerTheme {

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                    LoginScreen(
                        onIngresar = {
                            // Conectaremos el menú principal
                            // en el siguiente paso.
                        }
                    )

                }
            }
        }
    }
}
