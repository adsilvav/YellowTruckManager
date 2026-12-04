package com.example.yellowtruckmanager

import android.os.Bundle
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
import com.example.yellowtruckmanager.ui.screens.DetalleMantencionScreen
import com.example.yellowtruckmanager.ui.theme.YellowTruckManagerTheme
import com.example.yellowtruckmanager.data.database.DatosPrueba

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            YellowTruckManagerTheme {

                // CARGA TEMPORAL DE CAMIONES DE PRUEBA

                LaunchedEffect(Unit) {
                    DatosPrueba.cargarEquipos(this@MainActivity)
                }

                var pantallaActual by remember {
                    mutableStateOf("login")
                }

                var idMantencionSeleccionada by remember {
                    mutableStateOf(0)
                }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                    when (pantallaActual) {

                        // 1. INICIO DE SESIÓN

                        "login" -> {

                            LoginScreen(
                                onIngresar = {
                                    pantallaActual = "menu"
                                }
                            )
                        }

                        // 2. MENÚ PRINCIPAL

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

                        // 3. PRODUCTOS E INSUMOS

                        "productos" -> {

                            ProductosInsumosScreen(
                                onVolver = {
                                    pantallaActual = "menu"
                                }
                            )
                        }

                        // 4. REGISTRAR MANTENCIONES

                        "registrar" -> {

                            RegistrarMantencionScreen(
                                onVolver = {
                                    pantallaActual = "menu"
                                }
                            )
                        }

                        // 5. HISTORIAL DE MANTENCIONES

                        "historial" -> {

                            HistorialMantencionesScreen(

                                onVolver = {
                                    pantallaActual = "menu"
                                },

                                onVerDetalle = { idMantencion ->

                                    idMantencionSeleccionada = idMantencion
                                    pantallaActual = "detalle"
                                }
                            )
                        }

                        // 6. DETALLE DE MANTENCIÓN

                        "detalle" -> {

                            DetalleMantencionScreen(

                                idMantencion = idMantencionSeleccionada,

                                onVolver = {
                                    pantallaActual = "historial"
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}