
package com.example.yellowtruckmanager.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "producto_insumo",
    indices = [
        Index(value = ["codigo"], unique = true)
    ]
)
data class ProductoInsumo(

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id_producto")
    val idProducto: Int = 0,

    val nombre: String,

    val categoria: String,

    val descripcion: String,

    val codigo: String? = null,

    @ColumnInfo(defaultValue = "'Sin clasificar'")
    val tipo: String = "Sin clasificar",

    // CANTIDAD DISPONIBLE EN INVENTARIO
    @ColumnInfo(defaultValue = "0")
    val cantidad: Int = 0
)
