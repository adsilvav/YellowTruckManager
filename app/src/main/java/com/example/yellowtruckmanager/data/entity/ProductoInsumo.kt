package com.example.yellowtruckmanager.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "producto_insumo")
data class ProductoInsumo(

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id_producto")
    val idProducto: Int = 0,

    val nombre: String,

    val categoria: String,

    val descripcion: String
)
