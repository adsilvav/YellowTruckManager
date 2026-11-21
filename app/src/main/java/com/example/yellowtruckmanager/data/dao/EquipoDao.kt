package com.example.yellowtruckmanager.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.yellowtruckmanager.data.entity.Equipo
import kotlinx.coroutines.flow.Flow

@Dao
interface EquipoDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertarEquipo(equipo: Equipo): Long

    @Query("SELECT * FROM equipo ORDER BY patente ASC")
    fun obtenerEquipos(): Flow<List<Equipo>>

    @Query("SELECT * FROM equipo WHERE id_equipo = :idEquipo LIMIT 1")
    suspend fun obtenerEquipoPorId(idEquipo: Int): Equipo?
}
