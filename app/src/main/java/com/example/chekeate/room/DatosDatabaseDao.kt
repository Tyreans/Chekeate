package com.example.chekeate.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.chekeate.model.Datos
import com.example.chekeate.model.PromedioPresion
import com.example.chekeate.model.RegistroResumen
import kotlinx.coroutines.flow.Flow

@Dao
interface DatosDatabaseDao {

    @Query("SELECT * FROM datos WHERE fecha = :fecha LIMIT 1")
    fun getRegistroPorFecha(fecha: String): Flow<Datos?>

    @Query("SELECT id, fecha FROM datos ORDER BY fecha DESC")
    fun getHistorialResumen(): Flow<List<RegistroResumen>>

    @Query("SELECT AVG(sistolica) AS sistolica, AVG(diastolica) AS diastolica FROM datos")
    fun getPromedioPresion(): Flow<PromedioPresion?>

    @Query("SELECT AVG(glucosa) FROM datos")
    fun getPromedioGlucosa(): Flow<Double?>

    @Query("SELECT AVG(oxigeno) FROM datos")
    fun getPromedioOxigeno(): Flow<Double?>

    @Query("SELECT * FROM datos WHERE id = :id LIMIT 1")
    fun getRegistroById(id: Int): Flow<Datos?>

    @Query("SELECT COUNT(*) FROM datos WHERE fecha = :fecha")
    suspend fun existeFecha(fecha: String): Int

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(datos: Datos)

    @Update
    suspend fun update(datos: Datos)

    @Delete
    suspend fun delete(datos: Datos)
}
