package com.example.yellowtruckmanager.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.yellowtruckmanager.data.entity.ProductoInsumo
import kotlinx.coroutines.flow.Flow
import androidx.room.Update
import androidx.room.Delete

@Dao
interface ProductoInsumoDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertarProducto(producto: ProductoInsumo)

    @Query("SELECT * FROM producto_insumo ORDER BY nombre ASC")
    fun obtenerProductos(): Flow<List<ProductoInsumo>>

    @Query("""
        SELECT * FROM producto_insumo
        WHERE nombre LIKE '%' || :busqueda || '%'
        OR codigo LIKE '%' || :busqueda || '%'
        OR categoria LIKE '%' || :busqueda || '%'
        ORDER BY nombre ASC
    """)
    fun buscarProductos(busqueda: String): Flow<List<ProductoInsumo>>

    @Query("""
        SELECT * FROM producto_insumo
        WHERE tipo = :tipo
        ORDER BY nombre ASC
    """)
    fun filtrarPorTipo(tipo: String): Flow<List<ProductoInsumo>>

    @Query("""
        SELECT * FROM producto_insumo
        WHERE id_producto = :id
        LIMIT 1
    """)
    suspend fun obtenerProductoPorId(id: Int): ProductoInsumo?

    @Update
    suspend fun actualizarProducto(producto: ProductoInsumo)

    @Delete
    suspend fun eliminarProducto(producto: ProductoInsumo)
}