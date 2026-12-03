package com.example.chekeate.repository

import com.example.chekeate.model.Datos
import com.example.chekeate.model.PromedioPresion
import com.example.chekeate.model.RegistroResumen
import com.example.chekeate.room.DatosDatabaseDao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class DatosRepository @Inject constructor(
    private val datosDatabaseDao: DatosDatabaseDao
) {
    suspend fun addDatos(datos: Datos) = datosDatabaseDao.insert(datos)

    suspend fun updateDatos(datos: Datos) = datosDatabaseDao.update(datos)

    suspend fun deleteDatos(datos: Datos) = datosDatabaseDao.delete(datos)

    suspend fun existeFecha(fecha: String): Boolean =
        datosDatabaseDao.existeFecha(fecha) > 0

    fun getRegistroPorFecha(fecha: String): Flow<Datos?> =
        datosDatabaseDao.getRegistroPorFecha(fecha).flowOn(Dispatchers.IO)

    fun getHistorialResumen(): Flow<List<RegistroResumen>> =
        datosDatabaseDao.getHistorialResumen().flowOn(Dispatchers.IO)

    fun getPromedioPresion(): Flow<PromedioPresion?> =
        datosDatabaseDao.getPromedioPresion().flowOn(Dispatchers.IO)

    fun getPromedioGlucosa(): Flow<Double?> =
        datosDatabaseDao.getPromedioGlucosa().flowOn(Dispatchers.IO)

    fun getPromedioOxigeno(): Flow<Double?> =
        datosDatabaseDao.getPromedioOxigeno().flowOn(Dispatchers.IO)

    fun getRegistroById(id: Int): Flow<Datos?> =
        datosDatabaseDao.getRegistroById(id).flowOn(Dispatchers.IO)
}
