package com.example.yellowtruckmanager.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "equipo",
    indices = [
        Index(value = ["patente"], unique = true)
    ]
)
data class Equipo(

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id_equipo")
    val idEquipo: Int = 0,

    val patente: String,

    val marca: String,

    val modelo: String,

    val anio: Int,

    @ColumnInfo(name = "kilometraje_actual")
    val kilometrajeActual: Int

)
