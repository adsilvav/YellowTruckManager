
package com.example.yellowtruckmanager.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.yellowtruckmanager.R

private val FondoLogin = Color(0xFF0D1518)
private val CampoLoginColor = Color(0xFF1B2529)
private val AmarilloLogin = Color(0xFFFFD629)

@Composable
fun LoginScreen(
    onIngresar: () -> Unit
) {
    var usuario by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var mostrarContrasena by remember { mutableStateOf(false) }
    var mensaje by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoLogin)
            .verticalScroll(rememberScrollState())
    ) {
        // Logotipo y título
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 25.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.logo_yellow_truck),
                contentDescription = "Logo Yellow Truck",
                modifier = Modifier
                    .size(95.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Fit
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "YELLOW TRUCK",
                color = Color.White,
                fontSize = 27.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Text(
                text = "CONTROL DE MANTENCIONES",
                color = AmarilloLogin,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // Fotografía del camión
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(175.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.camion_yellow_truck),
                contentDescription = "Camión Yellow Truck",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Text(
                text = "Tu flota, siempre en marcha.",
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopCenter)
                    .padding(top = 24.dp),
                color = Color.White,
                textAlign = TextAlign.Center,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // Formulario
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    FondoLogin,
                    RoundedCornerShape(
                        topStart = 20.dp,
                        topEnd = 20.dp
                    )
                )
                .padding(
                    start = 20.dp,
                    end = 20.dp,
                    top = 25.dp,
                    bottom = 45.dp
                )
        ) {
            Text(
                text = "Inicia sesión",
                color = Color.White,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(22.dp))

            Text(
                text = "Usuario",
                color = Color.White,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(Modifier.height(8.dp))

            CampoOscuro(
                valor = usuario,
                alCambiar = { usuario = it },
                pista = "Ingresa tu usuario",
                icono = "♙"
            )

            Spacer(Modifier.height(18.dp))

            Text(
                text = "Contraseña",
                color = Color.White,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(Modifier.height(8.dp))

            CampoOscuro(
                valor = contrasena,
                alCambiar = { contrasena = it },
                pista = "••••••••",
                icono = "▢",
                esContrasena = true,
                mostrarContrasena = mostrarContrasena,
                alMostrar = {
                    mostrarContrasena = !mostrarContrasena
                }
            )

            Spacer(Modifier.height(30.dp))

            Button(
                onClick = {
                    if (usuario.isBlank() || contrasena.isBlank()) {
                        mensaje = "Completa todos los campos"
                    } else {
                        mensaje = ""
                        onIngresar()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AmarilloLogin,
                    contentColor = Color.Black
                )
            ) {
                Text(
                    text = "Ingresar",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            if (mensaje.isNotEmpty()) {
                Spacer(Modifier.height(12.dp))
                Text(
                    text = mensaje,
                    color = Color(0xFFFF8080)
                )
            }
        }
    }
}

@Composable
private fun CampoOscuro(
    valor: String,
    alCambiar: (String) -> Unit,
    pista: String,
    icono: String,
    esContrasena: Boolean = false,
    mostrarContrasena: Boolean = false,
    alMostrar: () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(CampoLoginColor)
            .border(
                1.dp,
                Color(0xFF48575D),
                RoundedCornerShape(10.dp)
            )
            .padding(horizontal = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = icono,
            color = Color.LightGray,
            fontSize = 20.sp
        )

        Spacer(Modifier.width(12.dp))

        BasicTextField(
            value = valor,
            onValueChange = alCambiar,
            singleLine = true,
            textStyle = TextStyle(
                color = Color.White,
                fontSize = 15.sp
            ),
            cursorBrush = SolidColor(AmarilloLogin),
            keyboardOptions = KeyboardOptions(
                keyboardType = if (esContrasena) {
                    KeyboardType.Password
                } else {
                    KeyboardType.Text
                }
            ),
            visualTransformation = if (
                esContrasena && !mostrarContrasena
            ) {
                PasswordVisualTransformation()
            } else {
                VisualTransformation.None
            },
            modifier = Modifier.weight(1f),
            decorationBox = { innerTextField ->
                Box {
                    if (valor.isEmpty()) {
                        Text(
                            text = pista,
                            color = Color(0xFFB2B8BB),
                            fontSize = 15.sp
                        )
                    }
                    innerTextField()
                }
            }
        )

        if (esContrasena) {
            Text(
                text = if (mostrarContrasena) "Ocultar" else "Ver",
                color = Color.LightGray,
                fontSize = 12.sp,
                modifier = Modifier
                    .clickable { alMostrar() }
                    .padding(6.dp)
            )
        }
    }
}
