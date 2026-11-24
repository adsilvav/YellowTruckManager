package com.example.yellowtruckmanager.ui.screens

import android.app.DatePickerDialog
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.yellowtruckmanager.R
import java.util.Calendar
import java.util.Locale
import com.example.yellowtruckmanager.data.database.DatabaseProvider
import com.example.yellowtruckmanager.data.entity.Mantencion
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

private val AmarilloMantencion = Color(0xFFFFD329)
private val NegroMantencion = Color(0xFF171918)
private val FondoMantencion = Color(0xFFF4F5F1)
private val GrisMantencion = Color(0xFFD4D7D1)

@Composable
fun RegistrarMantencionScreen(
    onVolver: () -> Unit
) {

    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var guardando by remember { mutableStateOf(false) }

    val database = remember(context) {
        DatabaseProvider.getDatabase(context)
    }


    var equipo by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }
    var tipo by remember { mutableStateOf("") }
    var kilometraje by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var responsable by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    // Posteriormente se cargarán los equipos desde Room.

    val equiposRegistrados by remember(database) {
        database.equipoDao().obtenerEquipos()
    }.collectAsState(initial = emptyList())

    val equipos = equiposRegistrados.map { equipo ->
        "${equipo.patente} · ${equipo.marca} ${equipo.modelo}"
    }

    val tipos = listOf(
        "Preventiva",
        "Correctiva"
    )

    BackHandler {
        onVolver()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoMantencion)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {

        // ENCABEZADO

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(NegroMantencion)
                .padding(
                    start = 20.dp,
                    end = 20.dp,
                    top = 16.dp
                )
        ) {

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

                Spacer(modifier = Modifier.width(28.dp))

                Image(
                    painter = painterResource(
                        id = R.drawable.logo_yellow_truck
                    ),
                    contentDescription = "Logo Yellow Truck",
                    modifier = Modifier
                        .size(52.dp)
                        .background(
                            Color.White,
                            RoundedCornerShape(10.dp)
                        )
                        .padding(4.dp)
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "Registrar mantenciones",
                color = Color.White,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Registra cada servicio de tu camión.",
                color = Color.LightGray,
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(18.dp))

            Box(
                modifier = Modifier
                    .width(42.dp)
                    .height(5.dp)
                    .background(
                        AmarilloMantencion,
                        RoundedCornerShape(5.dp)
                    )
            )
        }

        // FORMULARIO

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {

            SelectorMantencion(
                titulo = "Equipo o camión",
                valor = equipo,
                placeholder = "Seleccionar equipo",
                opciones = equipos,
                onSeleccionar = {
                    equipo = it
                    mensaje = ""
                }
            )

            Spacer(modifier = Modifier.height(14.dp))

            // FECHA DE MANTENCIÓN

            EtiquetaMantencion("Fecha de mantención")

            OutlinedButton(
                onClick = {

                    val idioma = Locale.forLanguageTag("es-CL")

                    val calendario = Calendar.getInstance(idioma)

                    val selectorFecha = DatePickerDialog(
                        context,
                        { _, anio, mes, dia ->

                            fecha = String.format(
                                idioma,
                                "%02d/%02d/%04d",
                                dia,
                                mes + 1,
                                anio
                            )

                            mensaje = ""
                        },
                        calendario.get(Calendar.YEAR),
                        calendario.get(Calendar.MONTH),
                        calendario.get(Calendar.DAY_OF_MONTH)
                    )

                    selectorFecha.setTitle("Seleccionar fecha")

                    selectorFecha.show()

                    selectorFecha.getButton(
                        android.content.DialogInterface.BUTTON_POSITIVE
                    ).text = "Aceptar"

                    selectorFecha.getButton(
                        android.content.DialogInterface.BUTTON_NEGATIVE
                    ).text = "Cancelar"
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp),
                border = androidx.compose.foundation.BorderStroke(
                    1.dp,
                    GrisMantencion
                ),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = Color.White,
                    contentColor = NegroMantencion
                )
            ) {
                Text(
                    text = fecha.ifEmpty {
                        "Seleccionar fecha"
                    },
                    modifier = Modifier.weight(1f)
                )

                Text("▦", fontSize = 22.sp)
            }

            Spacer(modifier = Modifier.height(14.dp))

            // TIPO DE MANTENCIÓN

            SelectorMantencion(
                titulo = "Tipo de mantención",
                valor = tipo,
                placeholder = "Seleccionar tipo",
                opciones = tipos,
                onSeleccionar = {
                    tipo = it
                    mensaje = ""
                }
            )

            Spacer(modifier = Modifier.height(14.dp))

            // KILOMETRAJE

            CampoMantencion(
                titulo = "Kilometraje",
                valor = kilometraje,
                placeholder = "Ingresar kilometraje",
                onCambio = {
                    kilometraje = it.filter { caracter ->
                        caracter.isDigit()
                    }
                    mensaje = ""
                },
                numerico = true
            )

            Spacer(modifier = Modifier.height(14.dp))

            // DESCRIPCIÓN

            CampoMantencion(
                titulo = "Descripción del trabajo realizado",
                valor = descripcion,
                placeholder = "Describir el trabajo realizado",
                onCambio = {
                    descripcion = it
                    mensaje = ""
                },
                multilinea = true
            )

            Spacer(modifier = Modifier.height(14.dp))

            // RESPONSABLE

            CampoMantencion(
                titulo = "Nombre del encargado",
                valor = responsable,
                placeholder = "Ingresar nombre del encargado",
                onCambio = {
                    responsable = it
                    mensaje = ""
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

// BOTÓN GUARDAR

            Button(
                enabled = !guardando,
                onClick = {

                    val equipoSeleccionado = equiposRegistrados.find {
                        "${it.patente} · ${it.marca} ${it.modelo}" == equipo
                    }

                    val km = kilometraje.toIntOrNull()

                    mensaje = when {

                        equipoSeleccionado == null ->
                            "Debe seleccionar un equipo."

                        fecha.isBlank() ->
                            "Debe seleccionar una fecha."

                        tipo.isBlank() ->
                            "Debe seleccionar el tipo de mantención."

                        km == null || km < 0 ->
                            "Debe ingresar un kilometraje válido."

                        descripcion.isBlank() ->
                            "Debe ingresar una descripción."

                        responsable.isBlank() ->
                            "Debe ingresar el nombre del encargado."

                        else -> ""
                    }

                    if (
                        mensaje.isEmpty() &&
                        equipoSeleccionado != null &&
                        km != null
                    ) {

                        guardando = true

                        scope.launch {

                            try {

                                val fechaBD = LocalDate.parse(
                                    fecha,
                                    DateTimeFormatter.ofPattern("dd/MM/uuuu")
                                ).toString()

                                val nuevaMantencion = Mantencion(
                                    idEquipo = equipoSeleccionado.idEquipo,
                                    fecha = fechaBD,
                                    tipoTrabajo = tipo,
                                    kilometraje = km,
                                    descripcion = descripcion.trim(),
                                    responsable = responsable.trim(),
                                    estado = "En proceso"
                                )

                                database.mantencionDao()
                                    .insertarMantencion(nuevaMantencion)

                                mensaje = "Mantención guardada correctamente."

                                equipo = ""
                                fecha = ""
                                tipo = ""
                                kilometraje = ""
                                descripcion = ""
                                responsable = ""

                            } catch (e: kotlinx.coroutines.CancellationException) {

                                throw e

                            } catch (e: Exception) {

                                mensaje = "Error al guardar la mantención."

                                android.util.Log.e(
                                    "YellowTruck",
                                    "Error al guardar mantención",
                                    e
                                )

                            } finally {

                                guardando = false
                            }
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AmarilloMantencion,
                    contentColor = NegroMantencion
                )
            ) {

                Text(
                    text = "✓",
                    fontSize = 22.sp
                )

                Spacer(modifier = Modifier.width(16.dp))

                Text(
                    text = if (guardando) {
                        "Guardando..."
                    } else {
                        "Guardar mantención"
                    },
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            if (mensaje.isNotEmpty()) {

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = mensaje,
                    color = if (
                        mensaje == "Mantención guardada correctamente."
                    ) {
                        Color(0xFF2E7D32)
                    } else {
                        Color(0xFFB3261E)
                    },
                    fontSize = 13.sp
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

// ETIQUETA DE LOS CAMPOS

@Composable
private fun EtiquetaMantencion(
    titulo: String
) {

    Text(
        text = titulo,
        color = NegroMantencion,
        fontSize = 13.sp,
        fontWeight = FontWeight.SemiBold
    )

    Spacer(modifier = Modifier.height(6.dp))
}

// CAMPOS DE TEXTO

@Composable
private fun CampoMantencion(
    titulo: String,
    valor: String,
    placeholder: String,
    onCambio: (String) -> Unit,
    numerico: Boolean = false,
    multilinea: Boolean = false
) {

    EtiquetaMantencion(titulo)

    OutlinedTextField(
        value = valor,
        onValueChange = onCambio,
        modifier = Modifier.fillMaxWidth(),
        placeholder = {
            Text(
                text = placeholder,
                fontSize = 13.sp
            )
        },
        singleLine = !multilinea,
        minLines = if (multilinea) 3 else 1,
        shape = RoundedCornerShape(12.dp),
        keyboardOptions = KeyboardOptions(
            keyboardType = if (numerico) {
                KeyboardType.Number
            } else {
                KeyboardType.Text
            }
        ),
        trailingIcon = if (numerico) {
            {
                Text(
                    text = "km",
                    color = Color.Gray
                )
            }
        } else {
            null
        },
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedBorderColor = AmarilloMantencion,
            unfocusedBorderColor = GrisMantencion,
            focusedTextColor = NegroMantencion,
            unfocusedTextColor = NegroMantencion,
            cursorColor = NegroMantencion
        )
    )
}

// SELECTOR DESPLEGABLE

@Composable
private fun SelectorMantencion(
    titulo: String,
    valor: String,
    placeholder: String,
    opciones: List<String>,
    onSeleccionar: (String) -> Unit
) {

    var expandido by remember {
        mutableStateOf(false)
    }

    EtiquetaMantencion(titulo)

    Box(
        modifier = Modifier.fillMaxWidth()
    ) {

        OutlinedButton(
            onClick = {
                expandido = true
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(12.dp),
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                GrisMantencion
            ),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color.White,
                contentColor = NegroMantencion
            )
        ) {

            Text(
                text = valor.ifEmpty {
                    placeholder
                },
                modifier = Modifier.weight(1f)
            )

            Text(
                text = "⌄",
                fontSize = 22.sp
            )
        }

        DropdownMenu(
            expanded = expandido,
            onDismissRequest = {
                expandido = false
            },
            modifier = Modifier.background(Color.White)
        ) {

            if (opciones.isEmpty()) {

                DropdownMenuItem(
                    text = {
                        Text("No hay equipos registrados")
                    },
                    onClick = {
                        expandido = false
                    }
                )

            } else {

                opciones.forEach { opcion ->

                    DropdownMenuItem(
                        text = {
                            Text(opcion)
                        },
                        onClick = {
                            onSeleccionar(opcion)
                            expandido = false
                        }
                    )
                }
            }
        }
    }
}