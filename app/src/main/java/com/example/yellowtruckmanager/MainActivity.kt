package com.example.yellowtruckmanager

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.yellowtruckmanager.ui.screens.LoginScreen
import com.example.yellowtruckmanager.ui.screens.MenuPrincipalScreen
import com.example.yellowtruckmanager.ui.screens.ProductosInsumosScreen
import com.example.yellowtruckmanager.ui.screens.RegistrarMantencionScreen
import com.example.yellowtruckmanager.ui.screens.HistorialMantencionesScreen
import com.example.yellowtruckmanager.ui.theme.YellowTruckManagerTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            YellowTruckManagerTheme {

                var pantallaActual by remember {
                    mutableStateOf("login")
                }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                    when (pantallaActual) {

                        // PANTALLA DE INICIO DE SESIÓN

                        "login" -> {

                            LoginScreen(
                                onIngresar = {
                                    pantallaActual = "menu"
                                }
                            )
                        }

                        // MENÚ PRINCIPAL

                        "menu" -> {

                            MenuPrincipalScreen(

                                onProductos = {
                                    pantallaActual = "productos"
                                },

                                onRegistrarMantencion = {
                                    pantallaActual = "registrar"
                                },

                                onHistorial = {
                                    pantallaActual = "historial"
                                },

                                onCerrarSesion = {
                                    pantallaActual = "login"
                                }
                            )
                        }

                        // PRODUCTOS E INSUMOS

                        "productos" -> {

                            ProductosInsumosScreen(
                                onVolver = {
                                    pantallaActual = "menu"
                                }
                            )
                        }

                        // REGISTRAR MANTENCIONES

                        "registrar" -> {

                            RegistrarMantencionScreen(
                                onVolver = {
                                    pantallaActual = "menu"
                                }
                            )
                        }

                        // HISTORIAL DE MANTENCIONES

                        "historial" -> {

                            HistorialMantencionesScreen(

                                onVolver = {
                                    pantallaActual = "menu"
                                },

                                onVerDetalle = { idMantencion ->

                                    Toast.makeText(
                                        this@MainActivity,
                                        "Detalle de mantención N° $idMantencion",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}