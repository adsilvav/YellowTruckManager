package com.example.yellowtruckmanager.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.yellowtruckmanager.data.entity.ProductoInsumo
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductoInsumoDao {

    @Insert
    suspend fun insertarProducto(
        producto: ProductoInsumo
    ): Long

    @Query(
        "SELECT * FROM producto_insumo " +
                "ORDER BY nombre ASC"
    )
    fun obtenerProductos(): Flow<List<ProductoInsumo>>

    @Query(
        "SELECT * FROM producto_insumo " +
                "WHERE nombre LIKE '%' || :texto || '%' " +
                "OR categoria LIKE '%' || :texto || '%' " +
                "ORDER BY nombre ASC"
    )
    fun buscarProductos(
        texto: String
    ): Flow<List<ProductoInsumo>>

    @Query(
        "SELECT * FROM producto_insumo " +
                "WHERE id_producto = :idProducto LIMIT 1"
    )
    suspend fun obtenerProductoPorId(
        idProducto: Int
    ): ProductoInsumo?
}
