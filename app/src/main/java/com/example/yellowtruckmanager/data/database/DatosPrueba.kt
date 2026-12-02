
package com.example.yellowtruckmanager.data.database

import android.content.Context
import com.example.yellowtruckmanager.data.entity.Equipo
import kotlinx.coroutines.flow.first

object DatosPrueba {

    suspend fun cargarEquipos(context: Context) {

        val database = DatabaseProvider.getDatabase(context)

        val equipoDao = database.equipoDao()

        val equiposExistentes = equipoDao.obtenerEquipos().first()

        val equiposPrueba = listOf(

            Equipo(
                patente = "ABCD-12",
                marca = "Volvo",
                modelo = "FH 460",
                anio = 2022,
                kilometrajeActual = 125400
            ),

            Equipo(
                patente = "ZXCV-34",
                marca = "Scania",
                modelo = "R450",
                anio = 2023,
                kilometrajeActual = 87650
            )

        )

        for (equipo in equiposPrueba) {

            val existe = equiposExistentes.any {
                it.patente.equals(
                    equipo.patente,
                    ignoreCase = true
                )
            }

            if (!existe) {
                equipoDao.insertarEquipo(equipo)
            }
        }
    }
}
