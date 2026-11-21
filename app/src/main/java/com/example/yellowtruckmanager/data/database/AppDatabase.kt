package com.example.yellowtruckmanager.data.database

import androidx.room.Database
import androidx.room.RoomDatabase

import com.example.yellowtruckmanager.data.dao.EquipoDao
import com.example.yellowtruckmanager.data.dao.MantencionDao
import com.example.yellowtruckmanager.data.dao.ProductoInsumoDao

import com.example.yellowtruckmanager.data.entity.Equipo
import com.example.yellowtruckmanager.data.entity.Mantencion
import com.example.yellowtruckmanager.data.entity.ProductoInsumo

@Database(
    entities = [
        Equipo::class,
        Mantencion::class,
        ProductoInsumo::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun equipoDao(): EquipoDao

    abstract fun mantencionDao(): MantencionDao

    abstract fun productoInsumoDao(): ProductoInsumoDao
}
