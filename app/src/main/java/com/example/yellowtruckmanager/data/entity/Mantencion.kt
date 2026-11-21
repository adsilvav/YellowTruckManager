package com.example.yellowtruckmanager.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "mantencion",
    foreignKeys = [
        ForeignKey(
            entity = Equipo::class,
            parentColumns = ["id_equipo"],
            childColumns = ["id_equipo"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["id_equipo"])
    ]
)
data class Mantencion(

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id_mantencion")
    val idMantencion: Int = 0,

    @ColumnInfo(name = "id_equipo")
    val idEquipo: Int,

    val fecha: String,

    @ColumnInfo(name = "tipo_trabajo")
    val tipoTrabajo: String,

    val kilometraje: Int,

    val descripcion: String,

    val responsable: String,

    val estado: String = "En proceso"
)
