package com.example.yellowtruckmanager.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.yellowtruckmanager.R
import com.example.yellowtruckmanager.data.database.DatabaseProvider
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.text.NumberFormat
import java.util.Locale

private val NegroDetalle = Color(0xFF171918)
private val AmarilloDetalle = Color(0xFFFFD326)
private val FondoDetalle = Color(0xFFF4F5F0)
private val GrisDetalle = Color(0xFF646963)
private val BordeDetalle = Color(0xFFDDDFD8)

@Composable
fun DetalleMantencionScreen(
    idMantencion: Int,
    onVolver: () -> Unit
) {

    val context = LocalContext.current

    val database = remember(context) {
        DatabaseProvider.getDatabase(context)
    }

    val mantenciones by database.mantencionDao()
        .obtenerMantenciones()
        .collectAsState(initial = emptyList())

    val equipos by database.equipoDao()
        .obtenerEquipos()
        .collectAsState(initial = emptyList())

    val mantencion = mantenciones.find {
        it.idMantencion == idMantencion
    }

    val equipo = equipos.find {
        it.idEquipo == mantencion?.idEquipo
    }

    BackHandler {
        onVolver()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoDetalle)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {

        // ENCABEZADO

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(NegroDetalle)
                .padding(
                    start = 24.dp,
                    end = 24.dp,
                    top = 12.dp
                )
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                TextButton(
                    onClick = onVolver,
                    contentPadding = PaddingValues(0.dp),
                    modifier = Modifier.width(32.dp)
                ) {
                    Text(
                        text = "←",
                        color = Color.White,
                        fontSize = 26.sp
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Text(
                    text = "YELLOW TRUCK",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.width(36.dp))

                Image(
                    painter = painterResource(
                        id = R.drawable.logo_yellow_truck
                    ),
                    contentDescription = "Logo Yellow Truck",
                    modifier = Modifier.size(54.dp)
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "Detalle de mantención",
                color = Color.White,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Información completa del servicio.",
                color = Color(0xFFD0D0D0),
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Box(
                modifier = Modifier
                    .width(44.dp)
                    .height(6.dp)
                    .background(
                        AmarilloDetalle,
                        RoundedCornerShape(4.dp)
                    )
            )
        }

        // CONTENIDO PRINCIPAL

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {

            if (mantencion == null) {

                Text(
                    text = "No hay información disponible de esta mantención.",
                    color = GrisDetalle,
                    fontSize = 15.sp
                )

            } else {

                // TARJETA AMARILLA DEL CAMIÓN

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            AmarilloDetalle,
                            RoundedCornerShape(16.dp)
                        )
                        .padding(20.dp)
                ) {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top
                    ) {

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {

                            Text(
                                text = "PATENTE DEL CAMIÓN",
                                color = NegroDetalle,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(
                                modifier = Modifier.height(10.dp)
                            )

                            Text(
                                text = equipo?.patente
                                    ?: "Sin patente",
                                color = NegroDetalle,
                                fontSize = 29.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Box(
                            modifier = Modifier
                                .background(
                                    NegroDetalle,
                                    RoundedCornerShape(30.dp)
                                )
                                .padding(
                                    horizontal = 14.dp,
                                    vertical = 7.dp
                                )
                        ) {

                            Text(
                                text = if (
                                    mantencion.estado == "Realizada"
                                ) {
                                    "✓ Realizada"
                                } else {
                                    mantencion.estado
                                },
                                color = Color.White,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = if (equipo != null) {
                            "${equipo.marca} ${equipo.modelo} · ${equipo.anio}"
                        } else {
                            "Equipo no disponible"
                        },
                        color = NegroDetalle,
                        fontSize = 13.sp
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                // TARJETA DE INFORMACIÓN

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Color.White,
                            RoundedCornerShape(14.dp)
                        )
                        .border(
                            1.dp,
                            BordeDetalle,
                            RoundedCornerShape(14.dp)
                        )
                        .padding(16.dp)
                ) {

                    CampoDetalle(
                        titulo = "Fecha de mantención",
                        valor = formatearFechaDetalle(
                            mantencion.fecha
                        )
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    HorizontalDivider(
                        color = BordeDetalle
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {

                            CampoDetalle(
                                titulo = "Tipo de mantención",
                                valor = mantencion.tipoTrabajo
                            )
                        }

                        Column(
                            modifier = Modifier.weight(1f)
                        ) {

                            CampoDetalle(
                                titulo = "Kilometraje",
                                valor = NumberFormat
                                    .getIntegerInstance(
                                        Locale.forLanguageTag("es-CL")
                                    )
                                    .format(mantencion.kilometraje) + " km"
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // DESCRIPCIÓN DEL TRABAJO

                Text(
                    text = "Descripción del trabajo",
                    color = NegroDetalle,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = mantencion.descripcion,
                    color = GrisDetalle,
                    fontSize = 15.sp,
                    lineHeight = 22.sp
                )

                Spacer(modifier = Modifier.height(32.dp))

                // RESPONSABLE

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Color.White,
                            RoundedCornerShape(14.dp)
                        )
                        .border(
                            1.dp,
                            BordeDetalle,
                            RoundedCornerShape(14.dp)
                        )
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .background(
                                Color(0xFFE9ECE4),
                                RoundedCornerShape(10.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {

                        Text(
                            text = "♙",
                            color = NegroDetalle,
                            fontSize = 27.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    CampoDetalle(
                        titulo = "Responsable",
                        valor = mantencion.responsable
                    )
                }
            }

            Spacer(modifier = Modifier.height(36.dp))

            // BOTÓN VOLVER AL HISTORIAL

            Button(
                onClick = onVolver,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AmarilloDetalle,
                    contentColor = NegroDetalle
                )
            ) {

                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = "←",
                        fontSize = 24.sp,
                        modifier = Modifier.align(
                            Alignment.CenterStart
                        )
                    )

                    Text(
                        text = "Volver al historial",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

// COMPONENTE PARA MOSTRAR INFORMACIÓN

@Composable
private fun CampoDetalle(
    titulo: String,
    valor: String
) {

    Column {

        Text(
            text = titulo,
            color = GrisDetalle,
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = valor,
            color = NegroDetalle,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

// FORMATEAR FECHA EN ESPAÑOL

private fun formatearFechaDetalle(
    fecha: String
): String {

    return try {

        val fechaLocal = if (fecha.contains("/")) {

            LocalDate.parse(
                fecha,
                DateTimeFormatter.ofPattern("dd/MM/uuuu")
            )

        } else {

            LocalDate.parse(fecha)
        }

        fechaLocal.format(
            DateTimeFormatter.ofPattern(
                "d 'de' MMMM 'de' uuuu",
                Locale.forLanguageTag("es-CL")
            )
        )

    } catch (e: Exception) {

        fecha
    }
}