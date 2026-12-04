package com.example.yellowtruckmanager.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.example.yellowtruckmanager.data.entity.Mantencion
import java.text.NumberFormat
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

private val NegroHistorial = Color(0xFF171918)
private val AmarilloHistorial = Color(0xFFFFD322)
private val FondoHistorial = Color(0xFFF4F5F1)
private val GrisHistorial = Color(0xFFD4D7D1)

@Composable
fun HistorialMantencionesScreen(
    onVolver: () -> Unit,
    onVerDetalle: (Int) -> Unit
) {

    val context = LocalContext.current

    val database = remember(context) {
        DatabaseProvider.getDatabase(context)
    }

    var busqueda by remember {
        mutableStateOf("")
    }

    // OBTENER EQUIPOS DESDE ROOM

    val equipos by remember(database) {
        database.equipoDao().obtenerEquipos()
    }.collectAsState(initial = emptyList())

    // OBTENER MANTENCIONES DESDE ROOM

    val mantenciones by remember(database) {
        database.mantencionDao().obtenerMantenciones()
    }.collectAsState(initial = emptyList())

    // RELACIONAR EQUIPOS CON MANTENCIONES

    val equiposPorId = equipos.associateBy {
        it.idEquipo
    }

    // FILTRAR POR PATENTE

    val mantencionesFiltradas = mantenciones.filter {
        val patente = equiposPorId[it.idEquipo]?.patente ?: ""

        patente.replace("-", "").replace(" ", "")
            .contains(
                busqueda.replace("-", "").replace(" ", ""),
                ignoreCase = true
            )
    }

    BackHandler {
        onVolver()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoHistorial)
            .systemBarsPadding()
    ) {

        // ENCABEZADO

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(NegroHistorial)
                .padding(horizontal = 20.dp)
        ) {

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "←",
                    color = Color.White,
                    fontSize = 26.sp,
                    modifier = Modifier.clickable {
                        onVolver()
                    }
                )

                Spacer(modifier = Modifier.width(16.dp))

                Text(
                    text = "YELLOW TRUCK",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.width(32.dp))

                Image(
                    painter = painterResource(
                        id = R.drawable.logo_yellow_truck
                    ),
                    contentDescription = "Logo Yellow Truck",
                    modifier = Modifier.size(48.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Historial de mantenciones",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Toda la información de tu flota.",
                color = Color(0xFFD4D4D4),
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            Box(
                modifier = Modifier
                    .width(42.dp)
                    .height(5.dp)
                    .background(
                        AmarilloHistorial,
                        RoundedCornerShape(8.dp)
                    )
            )
        }

        // CONTENIDO PRINCIPAL

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {

            Text(
                text = "Buscar por patente",
                color = NegroHistorial,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(8.dp))

            // BUSCADOR

            OutlinedTextField(
                value = busqueda,
                onValueChange = {
                    busqueda = it.uppercase(Locale.ROOT)
                },
                placeholder = {
                    Text(
                        text = "Ej. ABCD-12",
                        color = Color.Gray
                    )
                },
                leadingIcon = {
                    Text(
                        text = "⌕",
                        fontSize = 28.sp,
                        color = Color.Gray
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = AmarilloHistorial,
                    unfocusedBorderColor = GrisHistorial,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedTextColor = NegroHistorial,
                    unfocusedTextColor = NegroHistorial
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            // CONTADOR DE MANTENCIONES

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = if (mantencionesFiltradas.size == 1) {
                        "1 mantención"
                    } else {
                        "${mantencionesFiltradas.size} mantenciones"
                    },
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = NegroHistorial
                )

                Text(
                    text = "Más recientes",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // LISTADO DE MANTENCIONES

            if (mantencionesFiltradas.isEmpty()) {

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {

                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "☷",
                            fontSize = 48.sp,
                            color = Color.Gray
                        )

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Text(
                            text = if (busqueda.isBlank()) {
                                "No hay mantenciones registradas."
                            } else {
                                "No se encontraron mantenciones."
                            },
                            fontSize = 14.sp,
                            color = Color.Gray
                        )
                    }
                }

            } else {

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {

                    items(
                        items = mantencionesFiltradas,
                        key = { it.idMantencion }
                    ) { mantencion ->

                        val patente =
                            equiposPorId[mantencion.idEquipo]?.patente
                                ?: "Equipo no disponible"

                        TarjetaHistorialMantencion(
                            mantencion = mantencion,
                            patente = patente,
                            onVerDetalle = {
                                onVerDetalle(
                                    mantencion.idMantencion
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}

// TARJETA DE MANTENCIÓN

@Composable
private fun TarjetaHistorialMantencion(
    mantencion: Mantencion,
    patente: String,
    onVerDetalle: () -> Unit
) {

    val realizada = mantencion.estado.equals(
        "Realizada",
        ignoreCase = true
    )

    val kilometrajeFormateado =
        NumberFormat.getIntegerInstance(
            Locale.forLanguageTag("es-CL")
        ).format(mantencion.kilometraje)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color.White,
                RoundedCornerShape(14.dp)
            )
            .border(
                width = 1.dp,
                color = GrisHistorial,
                shape = RoundedCornerShape(14.dp)
            )
            .padding(16.dp)
    ) {

        // PATENTE Y ESTADO

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = patente,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = NegroHistorial,
                modifier = Modifier.weight(1f)
            )

            Box(
                modifier = Modifier
                    .background(
                        color = if (realizada) {
                            Color(0xFFE9ECE4)
                        } else {
                            AmarilloHistorial
                        },
                        shape = RoundedCornerShape(20.dp)
                    )
                    .padding(
                        horizontal = 18.dp,
                        vertical = 6.dp
                    )
            ) {

                Text(
                    text = mantencion.estado,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = NegroHistorial
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // FECHA

        Text(
            text = "▦  ${formatearFechaHistorial(mantencion.fecha)}",
            color = Color.Gray,
            fontSize = 13.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        // TIPO Y KILOMETRAJE

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text(
                text = mantencion.tipoTrabajo,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = NegroHistorial
            )

            Text(
                text = "$kilometrajeFormateado km",
                fontSize = 13.sp,
                color = Color.Gray
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        HorizontalDivider(
            color = GrisHistorial
        )

        Spacer(modifier = Modifier.height(12.dp))

        // BOTÓN VER DETALLE

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    onVerDetalle()
                },
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "Ver detalle",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = NegroHistorial
            )

            Text(
                text = "→",
                fontSize = 22.sp,
                color = NegroHistorial
            )
        }
    }
}

// FORMATEAR FECHA EN ESPAÑOL

private fun formatearFechaHistorial(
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
                "dd MMM uuuu",
                Locale.forLanguageTag("es-CL")
            )
        )

    } catch (e: Exception) {

        fecha
    }
}