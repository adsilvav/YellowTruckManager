package com.example.yellowtruckmanager.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.yellowtruckmanager.R
import androidx.compose.ui.platform.LocalContext
import com.example.yellowtruckmanager.data.database.DatabaseProvider
import com.example.yellowtruckmanager.data.entity.ProductoInsumo
import kotlinx.coroutines.launch
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType

// COLORES CORPORATIVOS

private val NegroCatalogo = Color(0xFF171918)
private val AmarilloCatalogo = Color(0xFFFFD329)
private val FondoCatalogo = Color(0xFFF5F5F2)
private val BordeCatalogo = Color(0xFFD5D8D2)
private val GrisCatalogo = Color(0xFF626762)

// MODELO TEMPORAL DEL CATÁLOGO

private data class ArticuloCatalogo(
    val idProducto: Int,
    val codigo: String,
    val nombre: String,
    val tipo: String,
    val categoria: String,
    val descripcion: String,
    val cantidad: Int
)

// PANTALLA PRODUCTOS E INSUMOS

@Composable
fun ProductosInsumosScreen(
    onVolver: () -> Unit
) {

    val context = LocalContext.current

    var mostrarFormulario by remember {
        mutableStateOf(false)
    }

    var productoParaEditar by remember {
        mutableStateOf<ArticuloCatalogo?>(null)
    }

    var productoParaEliminar by remember {
        mutableStateOf<ArticuloCatalogo?>(null)
    }

    val scope = rememberCoroutineScope()

    var mensajeFormulario by remember {
        mutableStateOf("")
    }

    var guardandoProducto by remember {
        mutableStateOf(false)
    }

    val database = remember(context) {
        DatabaseProvider.getDatabase(context)
    }

    val productoDao = remember(database) {
        database.productoInsumoDao()
    }

    val productosGuardados by remember(productoDao) {
        productoDao.obtenerProductos()
    }.collectAsState(initial = emptyList())

    var busqueda by remember {
        mutableStateOf("")
    }

    var consulta by remember {
        mutableStateOf("")
    }

    var filtroSeleccionado by remember {
        mutableStateOf("Todos")
    }

    // REGRESAR AL MENÚ PRINCIPAL

    BackHandler {
        onVolver()
    }

    // CATÁLOGO DESDE LA BASE DE DATOS ROOM

    val articulos = remember(productosGuardados) {
        productosGuardados.map { producto ->
            ArticuloCatalogo(
                idProducto = producto.idProducto,
                codigo = producto.codigo.orEmpty(),
                nombre = producto.nombre,
                tipo = producto.tipo,
                categoria = producto.categoria,
                descripcion = producto.descripcion,
                cantidad = producto.cantidad
            )
        }
    }

    // FILTRAR Y BUSCAR ARTÍCULOS

    val articulosFiltrados = articulos.filter { articulo ->

        val coincideFiltro = when (filtroSeleccionado) {
            "Productos" -> articulo.tipo == "Producto"
            "Insumos" -> articulo.tipo == "Insumo"
            else -> true
        }

        val coincideBusqueda =
            articulo.nombre.contains(
                consulta.trim(),
                ignoreCase = true
            ) ||
                    articulo.codigo.contains(
                        consulta.trim(),
                        ignoreCase = true
                    )

        coincideFiltro && coincideBusqueda
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FondoCatalogo)
    ) {  // ENCABEZADO PRINCIPAL

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(NegroCatalogo)
                .statusBarsPadding()
                .padding(horizontal = 20.dp)
        ) {

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) { Text(
                text = "YELLOW TRUCK",
                color = Color.White,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )

                Spacer(modifier = Modifier.width(40.dp))

                Image(
                    painter = painterResource(
                        id = R.drawable.logo_yellow_truck
                    ),
                    contentDescription = "Logo Yellow Truck",
                    modifier = Modifier
                        .width(58.dp)
                        .height(46.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.White)
                )
            }

            Spacer(modifier = Modifier.height(22.dp))

            Text(
                text = "Productos e insumos",
                color = Color.White,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Consulta el catálogo para tus mantenciones.",
                color = Color(0xFFCCCCCC),
                fontSize = 13.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            Box(
                modifier = Modifier
                    .width(43.dp)
                    .height(6.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(AmarilloCatalogo)
            )
            Spacer(modifier = Modifier.height(16.dp))

            // BOTÓN VOLVER AL MENÚ
            OutlinedButton(
                onClick = onVolver,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, Color.White),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Color.White
                )
            ) {
                Text("← VOLVER AL MENÚ")
            }

            Spacer(modifier = Modifier.height(20.dp))

            // BOTÓN AGREGAR PRODUCTO O INSUMO
            Button(
                onClick = {
                    mostrarFormulario = true
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AmarilloCatalogo,
                    contentColor = NegroCatalogo
                )
            ) {
                Text(
                    text = "+ AGREGAR PRODUCTO O INSUMO",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

        }

        // CONTENIDO DEL CATÁLOGO

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .navigationBarsPadding(),
            contentPadding = PaddingValues(
                horizontal = 20.dp,
                vertical = 26.dp
            )
        ) {

            item {

                Text(
                    text = "Buscar producto o insumo",
                    color = NegroCatalogo,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(10.dp))

                // BUSCADOR

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    OutlinedTextField(
                        value = busqueda,
                        onValueChange = {
                            busqueda = it
                        },
                        placeholder = {
                            Text(
                                text = "Nombre o código",
                                color = GrisCatalogo,
                                fontSize = 14.sp
                            )
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = AmarilloCatalogo,
                            unfocusedBorderColor = BordeCatalogo,
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedTextColor = NegroCatalogo,
                            unfocusedTextColor = NegroCatalogo,
                            cursorColor = NegroCatalogo
                        )
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Button(
                        onClick = {
                            consulta = busqueda
                        },
                        modifier = Modifier
                            .width(96.dp)
                            .height(52.dp),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = AmarilloCatalogo,
                            contentColor = NegroCatalogo
                        ),
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Text(
                            text = "Buscar",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // BOTONES DE FILTRO

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {

                    FiltroArticulo(
                        texto = "Todos",
                        seleccionado = filtroSeleccionado == "Todos",
                        modifier = Modifier.weight(0.7f),
                        onClick = {
                            filtroSeleccionado = "Todos"
                        }
                    )

                    FiltroArticulo(
                        texto = "Productos",
                        seleccionado = filtroSeleccionado == "Productos",
                        modifier = Modifier.weight(1f),
                        onClick = {
                            filtroSeleccionado = "Productos"
                        }
                    )

                    FiltroArticulo(
                        texto = "Insumos",
                        seleccionado = filtroSeleccionado == "Insumos",
                        modifier = Modifier.weight(1f),
                        onClick = {
                            filtroSeleccionado = "Insumos"
                        }
                    )
                }

                Spacer(modifier = Modifier.height(28.dp))

                // TÍTULO Y CONTADOR

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {

                    Text(
                        text = "Catálogo",
                        color = NegroCatalogo,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "${articulosFiltrados.size} artículos",
                        color = GrisCatalogo,
                        fontSize = 12.sp
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))
            }

            // LISTADO DE ARTÍCULOS

            items(
                items = articulosFiltrados,
                key = { it.idProducto }
            ) { articulo ->

                TarjetaArticulo(
                    articulo = articulo,
                    onEditar = {
                        productoParaEditar = articulo
                    },
                    onEliminar = {
                        productoParaEliminar = articulo
                    }
                )

                Spacer(modifier = Modifier.height(12.dp))
            }

            // MENSAJE SIN RESULTADOS

            if (articulosFiltrados.isEmpty()) {

                item {

                    Text(
                        text = "No se encontraron artículos.",
                        color = GrisCatalogo,
                        fontSize = 14.sp,
                        modifier = Modifier.padding(
                            vertical = 20.dp
                        )
                    )
                }
            }

            // PIE DEL CATÁLOGO

            item {

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Catálogo Yellow Truck SPA",
                    color = GrisCatalogo,
                    fontSize = 12.sp
                )

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }

    if (mostrarFormulario) {

        var codigo by remember { mutableStateOf("") }
        var nombre by remember { mutableStateOf("") }
        var categoria by remember { mutableStateOf("") }
        var descripcion by remember { mutableStateOf("") }
        var tipo by remember { mutableStateOf("Producto") }
        var cantidad by remember { mutableStateOf("") }

        AlertDialog(
            onDismissRequest = {
                if (!guardandoProducto) {
                    mostrarFormulario = false
                    mensajeFormulario = ""
                }
            },

            title = {
                Text("Agregar producto o insumo")
            },

            text = {
                Column(
                    modifier = Modifier
                        .heightIn(max = 450.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    OutlinedTextField(
                        value = codigo,
                        onValueChange = { codigo = it },
                        label = { Text("Código") },
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = nombre,
                        onValueChange = { nombre = it },
                        label = { Text("Nombre") },
                        singleLine = true
                    )

                    Text("Tipo de artículo")

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = tipo == "Producto",
                            onClick = { tipo = "Producto" }
                        )
                        Text("Producto")

                        RadioButton(
                            selected = tipo == "Insumo",
                            onClick = { tipo = "Insumo" }
                        )
                        Text("Insumo")
                    }

                    OutlinedTextField(
                        value = categoria,
                        onValueChange = { categoria = it },
                        label = { Text("Categoría") },
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = cantidad,
                        onValueChange = { valor ->
                            if (valor.all { it.isDigit() }) cantidad = valor
                        },
                        label = { Text("Cantidad disponible") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )

                    OutlinedTextField(
                        value = descripcion,
                        onValueChange = { descripcion = it },
                        label = { Text("Descripción") },
                        minLines = 2
                    )

                    if (mensajeFormulario.isNotEmpty()) {
                        Text(
                            text = mensajeFormulario,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            },

            confirmButton = {
                Button(
                    enabled = !guardandoProducto,
                    onClick = {

                        val codigoLimpio = codigo.trim()
                        val nombreLimpio = nombre.trim()
                        val categoriaLimpia = categoria.trim()
                        val descripcionLimpia = descripcion.trim()
                        val cantidadNumero = cantidad.toIntOrNull()

                        if (
                            codigoLimpio.isEmpty() ||
                            nombreLimpio.isEmpty() ||
                            categoriaLimpia.isEmpty() ||
                            descripcionLimpia.isEmpty() ||
                            cantidadNumero == null || cantidadNumero < 0
                        ) {
                            mensajeFormulario =
                                "Completa los campos e ingresa una cantidad válida (0 o más)."
                        } else {

                            guardandoProducto = true
                            mensajeFormulario = ""

                            scope.launch {
                                try {
                                    productoDao.insertarProducto(
                                        ProductoInsumo(
                                            codigo = codigoLimpio,
                                            nombre = nombreLimpio,
                                            tipo = tipo,
                                            categoria = categoriaLimpia,
                                            descripcion = descripcionLimpia,
                                            cantidad = cantidadNumero
                                        )
                                    )

                                    mostrarFormulario = false
                                    mensajeFormulario = ""

                                    // Mostrar todos los artículos,
                                    // incluyendo el nuevo registro.
                                    busqueda = ""
                                    consulta = ""
                                    filtroSeleccionado = "Todos"

                                } catch (e: Exception) {
                                    mensajeFormulario =
                                        "No se pudo guardar. Revisa que el código no esté repetido."
                                } finally {
                                    guardandoProducto = false
                                }
                            }
                        }
                    }
                ) {
                    Text(
                        if (guardandoProducto) "Guardando..."
                        else "GUARDAR"
                    )
                }
            },

            dismissButton = {
                TextButton(
                    enabled = !guardandoProducto,
                    onClick = {
                        mostrarFormulario = false
                        mensajeFormulario = ""
                    }
                ) {
                    Text("CANCELAR")
                }
            }
        )
    }

    // VENTANA PARA CONFIRMAR ELIMINACIÓN
    productoParaEliminar?.let { articulo ->

        var eliminando by remember {
            mutableStateOf(false)
        }

        var errorEliminar by remember {
            mutableStateOf("")
        }

        AlertDialog(
            onDismissRequest = {
                if (!eliminando) {
                    productoParaEliminar = null
                }
            },

            title = {
                Text("Eliminar producto o insumo")
            },

            text = {
                Column {
                    Text(
                        "¿Estás seguro de eliminar '${articulo.nombre}'?"
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text("Esta acción no se puede deshacer.")

                    if (errorEliminar.isNotEmpty()) {
                        Text(
                            text = errorEliminar,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }


            },

            confirmButton = {
                Button(
                    enabled = !eliminando,
                    onClick = {
                        eliminando = true
                        errorEliminar = ""

                        scope.launch {
                            try {
                                val producto =
                                    productoDao.obtenerProductoPorId(
                                        articulo.idProducto
                                    )

                                if (producto != null) {
                                    productoDao.eliminarProducto(producto)
                                    productoParaEliminar = null
                                } else {
                                    errorEliminar =
                                        "El producto ya no existe."
                                }

                            } catch (e: Exception) {
                                errorEliminar =
                                    "No se pudo eliminar el producto."
                            } finally {
                                eliminando = false
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFB3261E)
                    )
                ) {
                    Text(
                        if (eliminando) "ELIMINANDO..."
                        else "ELIMINAR"
                    )
                }
            },

            dismissButton = {
                TextButton(
                    enabled = !eliminando,
                    onClick = {
                        productoParaEliminar = null
                    }
                ) {
                    Text("CANCELAR")
                }
            }
        )
    }

    // FORMULARIO PARA EDITAR PRODUCTOS E INSUMOS
    productoParaEditar?.let { articulo ->

        var codigo by remember(articulo.idProducto) {
            mutableStateOf(articulo.codigo)
        }
        var nombre by remember(articulo.idProducto) {
            mutableStateOf(articulo.nombre)
        }
        var tipo by remember(articulo.idProducto) {
            mutableStateOf(articulo.tipo)
        }
        var categoria by remember(articulo.idProducto) {
            mutableStateOf(articulo.categoria)
        }
        var descripcion by remember(articulo.idProducto) {
            mutableStateOf(articulo.descripcion)
        }
        var cantidad by remember(articulo.idProducto) {
            mutableStateOf(articulo.cantidad.toString())
        }
        var errorEditar by remember(articulo.idProducto) {
            mutableStateOf("")
        }
        var guardandoEdicion by remember(articulo.idProducto) {
            mutableStateOf(false)
        }

        AlertDialog(
            onDismissRequest = {
                if (!guardandoEdicion) {
                    productoParaEditar = null
                }
            },
            title = {
                Text("Editar producto o insumo")
            },
            text = {
                Column(
                    modifier = Modifier
                        .heightIn(max = 450.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = codigo,
                        onValueChange = { codigo = it },
                        label = { Text("Código") },
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = nombre,
                        onValueChange = { nombre = it },
                        label = { Text("Nombre") },
                        singleLine = true
                    )

                    Text("Tipo de artículo")

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = tipo == "Producto",
                            onClick = { tipo = "Producto" }
                        )
                        Text("Producto")

                        RadioButton(
                            selected = tipo == "Insumo",
                            onClick = { tipo = "Insumo" }
                        )
                        Text("Insumo")
                    }

                    OutlinedTextField(
                        value = categoria,
                        onValueChange = { categoria = it },
                        label = { Text("Categoría") },
                        singleLine = true
                    )

                    OutlinedTextField(
                        value = cantidad,
                        onValueChange = { valor ->
                            if (valor.all { it.isDigit() }) cantidad = valor
                        },
                        label = { Text("Cantidad disponible") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                    )

                    OutlinedTextField(
                        value = descripcion,
                        onValueChange = { descripcion = it },
                        label = { Text("Descripción") },
                        minLines = 2
                    )

                    if (errorEditar.isNotEmpty()) {
                        Text(
                            text = errorEditar,
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    enabled = !guardandoEdicion,
                    onClick = {
                        val codigoLimpio = codigo.trim()
                        val nombreLimpio = nombre.trim()
                        val categoriaLimpia = categoria.trim()
                        val descripcionLimpia = descripcion.trim()
                        val cantidadNumero = cantidad.toIntOrNull()

                        if (
                            codigoLimpio.isEmpty() ||
                            nombreLimpio.isEmpty() ||
                            categoriaLimpia.isEmpty() ||
                            descripcionLimpia.isEmpty() ||
                            cantidadNumero == null || cantidadNumero < 0
                        ) {
                            errorEditar = "Completa los campos e ingresa una cantidad válida (0 o más)."
                        } else {
                            guardandoEdicion = true
                            errorEditar = ""

                            scope.launch {
                                try {
                                    val productoActual =
                                        productoDao.obtenerProductoPorId(
                                            articulo.idProducto
                                        )

                                    if (productoActual != null) {
                                        productoDao.actualizarProducto(
                                            productoActual.copy(
                                                codigo = codigoLimpio,
                                                nombre = nombreLimpio,
                                                tipo = tipo,
                                                categoria = categoriaLimpia,
                                                descripcion = descripcionLimpia,
                                                cantidad = cantidadNumero
                                            )
                                        )

                                        productoParaEditar = null
                                        busqueda = ""
                                        consulta = ""
                                        filtroSeleccionado = "Todos"
                                    } else {
                                        errorEditar =
                                            "El producto ya no existe."
                                    }
                                } catch (e: Exception) {
                                    errorEditar =
                                        "No se pudo actualizar. Revisa que el código no esté repetido."
                                } finally {
                                    guardandoEdicion = false
                                }
                            }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AmarilloCatalogo,
                        contentColor = NegroCatalogo
                    )
                ) {
                    Text(
                        if (guardandoEdicion) "GUARDANDO..."
                        else "GUARDAR CAMBIOS"
                    )
                }
            },
            dismissButton = {
                TextButton(
                    enabled = !guardandoEdicion,
                    onClick = {
                        productoParaEditar = null
                    }
                ) {
                    Text("CANCELAR")
                }
            }
        )
    }

}

// COMPONENTE BOTÓN DE FILTRO

@Composable
private fun FiltroArticulo(
    texto: String,
    seleccionado: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {

    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(43.dp),
        shape = RoundedCornerShape(50),
        border = BorderStroke(
            width = 1.dp,
            color = if (seleccionado) {
                NegroCatalogo
            } else {
                BordeCatalogo
            }
        ),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = if (seleccionado) {
                NegroCatalogo
            } else {
                Color.White
            },
            contentColor = if (seleccionado) {
                Color.White
            } else {
                NegroCatalogo
            }
        ),
        contentPadding = PaddingValues(
            horizontal = 4.dp
        )
    ) {

        Text(
            text = texto,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1
        )
    }
}

// COMPONENTE TARJETA DE ARTÍCULO

@Composable
private fun TarjetaArticulo(
    articulo: ArticuloCatalogo,
    onEditar: () -> Unit,
    onEliminar: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 77.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        border = BorderStroke(
            width = 1.dp,
            color = BordeCatalogo
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = articulo.nombre,
                color = NegroCatalogo,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(5.dp))

            Text(
                text = "${articulo.tipo} · ${articulo.categoria}",
                color = GrisCatalogo,
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Cantidad disponible: ${articulo.cantidad}",
                color = NegroCatalogo,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onEditar,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AmarilloCatalogo,
                        contentColor = NegroCatalogo
                    )
                ) {
                    Text("EDITAR")
                }

                OutlinedButton(
                    onClick = onEliminar,
                    modifier = Modifier.weight(1f),
                    border = BorderStroke(
                        1.dp,
                        Color(0xFFB3261E)
                    ),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color(0xFFB3261E)
                    )
                ) {
                    Text("ELIMINAR")
                }
            }
        }
    }
}