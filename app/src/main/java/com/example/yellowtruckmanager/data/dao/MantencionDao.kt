package com.example.yellowtruckmanager.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.yellowtruckmanager.data.entity.Mantencion
import kotlinx.coroutines.flow.Flow

@Dao
interface MantencionDao {

    @Insert
    suspend fun insertarMantencion(
        mantencion: Mantencion
    ): Long

    @Query("SELECT * FROM mantencion ORDER BY fecha DESC, id_mantencion DESC")
    fun obtenerMantenciones(): Flow<List<Mantencion>>

    @Query(
        "SELECT * FROM mantencion " +
                "WHERE id_equipo = :idEquipo " +
                "ORDER BY fecha DESC, id_mantencion DESC"
    )
    fun obtenerMantencionesPorEquipo(
        idEquipo: Int
    ): Flow<List<Mantencion>>

    @Query(
        "SELECT * FROM mantencion " +
                "WHERE id_mantencion = :idMantencion LIMIT 1"
    )
    suspend fun obtenerMantencionPorId(
        idMantencion: Int
    ): Mantencion?
}
