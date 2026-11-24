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

// COLORES CORPORATIVOS

private val NegroCatalogo = Color(0xFF171918)
private val AmarilloCatalogo = Color(0xFFFFD329)
private val FondoCatalogo = Color(0xFFF5F5F2)
private val BordeCatalogo = Color(0xFFD5D8D2)
private val GrisCatalogo = Color(0xFF626762)

// MODELO TEMPORAL DEL CATÁLOGO

private data class ArticuloCatalogo(
    val codigo: String,
    val nombre: String,
    val tipo: String,
    val categoria: String
)

// PANTALLA PRODUCTOS E INSUMOS

@Composable
fun ProductosInsumosScreen(
    onVolver: () -> Unit
) {

    val context = LocalContext.current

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
                codigo = producto.codigo.orEmpty(),
                nombre = producto.nombre,
                tipo = producto.tipo,
                categoria = producto.categoria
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
    ) {

        // ENCABEZADO PRINCIPAL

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
            ) {

                Text(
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
                key = { it.codigo }
            ) { articulo ->

                TarjetaArticulo(
                    articulo = articulo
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
    articulo: ArticuloCatalogo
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
            modifier = Modifier.padding(
                horizontal = 16.dp,
                vertical = 15.dp
            )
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
        }
    }
}