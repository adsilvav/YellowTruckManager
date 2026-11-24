package com.example.yellowtruckmanager.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.yellowtruckmanager.R

@Composable
fun MenuPrincipalScreen(
    onProductos: () -> Unit,
    onRegistrarMantencion: () -> Unit,
    onHistorial: () -> Unit,
    onCerrarSesion: () -> Unit
) {

    val negro = Color(0xFF171918)
    val fondo = Color(0xFFF5F5F1)
    val gris = Color(0xFF626761)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(fondo)
            .navigationBarsPadding()
    ) {

        // ENCABEZADO

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(negro)
                .statusBarsPadding()
                .padding(
                    horizontal = 20.dp,
                    vertical = 24.dp
                )
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Image(
                    painter = painterResource(
                        id = R.drawable.logo_yellow_truck
                    ),
                    contentDescription = "Logo Yellow Truck",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .width(58.dp)
                        .height(46.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.White)
                        .padding(4.dp)
                )

                Spacer(modifier = Modifier.width(12.dp))

                Column {

                    Text(
                        text = "YELLOW TRUCK",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Control de mantenciones",
                        color = Color.LightGray,
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(34.dp))

            Text(
                text = "Menú principal",
                color = Color.White,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))
        }

        // CONTENIDO PRINCIPAL

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(
                    horizontal = 20.dp,
                    vertical = 30.dp
                )
        ) {

            Text(
                text = "¿Qué necesitas hacer?",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = negro
            )

            Spacer(modifier = Modifier.height(22.dp))

            TarjetaMenuPrincipal(
                titulo = "Productos e insumos",
                descripcion = "Consulta el catálogo",
                tipoIcono = 1,
                onClick = onProductos
            )

            Spacer(modifier = Modifier.height(16.dp))

            TarjetaMenuPrincipal(
                titulo = "Registrar mantenciones",
                descripcion = "Registra un nuevo servicio",
                tipoIcono = 2,
                onClick = onRegistrarMantencion
            )

            Spacer(modifier = Modifier.height(16.dp))

            TarjetaMenuPrincipal(
                titulo = "Historial de mantenciones",
                descripcion = "Consulta servicios y estados",
                tipoIcono = 3,
                onClick = onHistorial
            )
        }

        // BOTÓN CERRAR SESIÓN

        OutlinedButton(
            onClick = onCerrarSesion,
            modifier = Modifier
                .padding(
                    start = 20.dp,
                    end = 20.dp,
                    bottom = 36.dp
                )
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = negro
            ),
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                Color(0xFFC8CCC4)
            )
        ) {

            IconoMenuPrincipal(tipo = 4)

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = "Cerrar sesión",
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}


// TARJETAS DEL MENÚ

@Composable
private fun TarjetaMenuPrincipal(
    titulo: String,
    descripcion: String,
    tipoIcono: Int,
    onClick: () -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 108.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .border(
                width = 1.dp,
                color = Color(0xFFDCDED8),
                shape = RoundedCornerShape(16.dp)
            )
            .clickable { onClick() }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(54.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(Color(0xFFFFF0B7)),
            contentAlignment = Alignment.Center
        ) {

            IconoMenuPrincipal(tipo = tipoIcono)
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {

            Text(
                text = titulo,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF171918)
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = descripcion,
                fontSize = 12.sp,
                color = Color(0xFF626761)
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = "›",
            fontSize = 28.sp,
            color = Color(0xFF626761)
        )
    }
}


// ICONOS DEL MENÚ

@Composable
private fun IconoMenuPrincipal(tipo: Int) {

    Canvas(
        modifier = Modifier.size(26.dp)
    ) {

        val color = Color(0xFF171918)
        val w = size.width
        val h = size.height
        val grosor = 1.8.dp.toPx()

        fun linea(
            x1: Float,
            y1: Float,
            x2: Float,
            y2: Float
        ) {
            drawLine(
                color = color,
                start = Offset(w * x1, h * y1),
                end = Offset(w * x2, h * y2),
                strokeWidth = grosor,
                cap = StrokeCap.Round
            )
        }

        when (tipo) {

            // PRODUCTOS E INSUMOS

            1 -> {

                val caja = Path().apply {
                    moveTo(w * 0.10f, h * 0.28f)
                    lineTo(w * 0.50f, h * 0.08f)
                    lineTo(w * 0.90f, h * 0.28f)
                    lineTo(w * 0.90f, h * 0.72f)
                    lineTo(w * 0.50f, h * 0.92f)
                    lineTo(w * 0.10f, h * 0.72f)
                    close()
                }

                drawPath(
                    path = caja,
                    color = color,
                    style = Stroke(width = grosor)
                )

                linea(0.10f, 0.28f, 0.50f, 0.48f)
                linea(0.90f, 0.28f, 0.50f, 0.48f)
                linea(0.50f, 0.48f, 0.50f, 0.92f)
                linea(0.30f, 0.18f, 0.70f, 0.38f)
            }

            // REGISTRAR MANTENCIONES

            2 -> {

                val llave = Path().apply {

                    moveTo(w * 0.88f, h * 0.12f)
                    lineTo(w * 0.68f, h * 0.32f)
                    lineTo(w * 0.52f, h * 0.18f)
                    lineTo(w * 0.72f, h * 0.02f)

                    quadraticBezierTo(
                        w * 0.25f,
                        h * 0.02f,
                        w * 0.34f,
                        h * 0.45f
                    )

                    lineTo(w * 0.08f, h * 0.73f)

                    quadraticBezierTo(
                        w * -0.02f,
                        h * 0.88f,
                        w * 0.15f,
                        h * 0.96f
                    )

                    quadraticBezierTo(
                        w * 0.25f,
                        h,
                        w * 0.34f,
                        h * 0.86f
                    )

                    lineTo(w * 0.58f, h * 0.60f)

                    quadraticBezierTo(
                        w * 0.96f,
                        h * 0.65f,
                        w * 0.88f,
                        h * 0.12f
                    )
                }

                drawPath(
                    path = llave,
                    color = color,
                    style = Stroke(width = grosor)
                )
            }

            // HISTORIAL

            3 -> {

                drawArc(
                    color = color,
                    startAngle = 215f,
                    sweepAngle = 305f,
                    useCenter = false,
                    topLeft = Offset(
                        w * 0.12f,
                        h * 0.12f
                    ),
                    size = androidx.compose.ui.geometry.Size(
                        w * 0.76f,
                        h * 0.76f
                    ),
                    style = Stroke(width = grosor)
                )

                linea(0.08f, 0.15f, 0.08f, 0.45f)
                linea(0.08f, 0.45f, 0.36f, 0.45f)
                linea(0.50f, 0.28f, 0.50f, 0.52f)
                linea(0.50f, 0.52f, 0.66f, 0.63f)
            }

            // CERRAR SESIÓN

            4 -> {

                linea(0.40f, 0.15f, 0.15f, 0.15f)
                linea(0.15f, 0.15f, 0.15f, 0.85f)
                linea(0.15f, 0.85f, 0.40f, 0.85f)

                linea(0.35f, 0.50f, 0.85f, 0.50f)
                linea(0.65f, 0.30f, 0.85f, 0.50f)
                linea(0.85f, 0.50f, 0.65f, 0.70f)
            }
        }
    }
}