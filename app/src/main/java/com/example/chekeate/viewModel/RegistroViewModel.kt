package com.example.chekeate.viewModel

import android.database.sqlite.SQLiteConstraintException
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.chekeate.model.DateUtils
import com.example.chekeate.model.Datos
import com.example.chekeate.repository.DatosRepository
import com.example.chekeate.state.RegistroState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class RegistroViewModel @Inject constructor(
    private val repository: DatosRepository
) : ViewModel() {

    var state by mutableStateOf(RegistroState())
        private set

    private var cargaJob: Job? = null

    fun resetNuevo() {
        cargaJob?.cancel()
        state = RegistroState(fechaIso = DateUtils.hoyIso())
    }

    fun cargarRegistro(id: Int) {
        cargaJob?.cancel()
        cargaJob = viewModelScope.launch(Dispatchers.IO) {
            repository.getRegistroById(id).collect { item ->
                if (item != null) {
                    withContext(Dispatchers.Main) {
                        state = RegistroState(
                            id = item.id,
                            fechaIso = item.fecha,
                            sistolica = item.sistolica.toString(),
                            diastolica = item.diastolica.toString(),
                            glucosa = item.glucosa.toString(),
                            oxigeno = item.oxigeno.toString()
                        )
                    }
                }
            }
        }
    }

    fun onSistolicaChange(value: String) {
        state = state.copy(sistolica = soloDigitos(value))
    }

    fun onDiastolicaChange(value: String) {
        state = state.copy(diastolica = soloDigitos(value))
    }

    fun onGlucosaChange(value: String) {
        state = state.copy(glucosa = soloDigitos(value))
    }

    fun onOxigenoChange(value: String) {
        state = state.copy(oxigeno = soloDigitos(value))
    }

    fun onFechaChange(fechaIso: String) {
        state = state.copy(fechaIso = fechaIso)
    }

    fun dismissError() {
        state = state.copy(showErrorDialog = false, errorMessage = "")
    }

    fun guardarNuevo(onSuccess: () -> Unit) {
        val error = validarCampos(state)
        if (error != null) {
            state = state.copy(showErrorDialog = true, errorMessage = error)
            return
        }

        val datos = construirDatos(id = 0)
        viewModelScope.launch(Dispatchers.IO) {
            val yaExiste = repository.existeFecha(datos.fecha)
            if (yaExiste) {
                withContext(Dispatchers.Main) {
                    state = state.copy(
                        showErrorDialog = true,
                        errorMessage = "Ya existe un registro para la fecha ${DateUtils.isoToDisplaySlash(datos.fecha)}."
                    )
                }
                return@launch
            }

            try {
                repository.addDatos(datos)
                withContext(Dispatchers.Main) {
                    onSuccess()
                }
            } catch (_: SQLiteConstraintException) {
                withContext(Dispatchers.Main) {
                    state = state.copy(
                        showErrorDialog = true,
                        errorMessage = "Ya existe un registro para la fecha ${DateUtils.isoToDisplaySlash(datos.fecha)}."
                    )
                }
            }
        }
    }

    fun actualizarRegistro(onSuccess: () -> Unit) {
        val error = validarCampos(state)
        if (error != null) {
            state = state.copy(showErrorDialog = true, errorMessage = error)
            return
        }

        val datos = construirDatos(id = state.id)
        viewModelScope.launch(Dispatchers.IO) {
            repository.updateDatos(datos)
            withContext(Dispatchers.Main) {
                onSuccess()
            }
        }
    }

    fun eliminarRegistroActual(onSuccess: () -> Unit) {
        if (state.id == 0) return
        val datos = Datos(
            id = state.id,
            fecha = state.fechaIso,
            sistolica = state.sistolica.toIntOrNull() ?: 0,
            diastolica = state.diastolica.toIntOrNull() ?: 0,
            oxigeno = state.oxigeno.toIntOrNull() ?: 0,
            glucosa = state.glucosa.toIntOrNull() ?: 0
        )
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteDatos(datos)
            withContext(Dispatchers.Main) {
                onSuccess()
            }
        }
    }

    private fun construirDatos(id: Int): Datos = Datos(
        id = id,
        fecha = state.fechaIso,
        sistolica = state.sistolica.toInt(),
        diastolica = state.diastolica.toInt(),
        oxigeno = state.oxigeno.toInt(),
        glucosa = state.glucosa.toInt()
    )

    private fun soloDigitos(value: String): String =
        value.filter { it.isDigit() }.take(3)

    companion object {
        fun validarCampos(state: RegistroState): String? {
            if (state.sistolica.isBlank() ||
                state.diastolica.isBlank() ||
                state.glucosa.isBlank() ||
                state.oxigeno.isBlank() ||
                state.fechaIso.isBlank()
            ) {
                return "Todos los campos son obligatorios."
            }

            val sistolica = state.sistolica.toIntOrNull()
                ?: return "La presión sistólica debe ser un número válido."
            val diastolica = state.diastolica.toIntOrNull()
                ?: return "La presión diastólica debe ser un número válido."
            val glucosa = state.glucosa.toIntOrNull()
                ?: return "El nivel de azúcar debe ser un número válido."
            val oxigeno = state.oxigeno.toIntOrNull()
                ?: return "El nivel de oxígeno debe ser un número válido."

            if (sistolica !in 50..300) {
                return "La presión sistólica debe estar entre 50 y 300 mmHg."
            }
            if (diastolica !in 30..200) {
                return "La presión diastólica debe estar entre 30 y 200 mmHg."
            }
            if (glucosa !in 20..600) {
                return "El nivel de azúcar debe estar entre 20 y 600 mg/dL."
            }
            if (oxigeno !in 0..100) {
                return "El nivel de oxígeno debe estar entre 0 y 100 %."
            }
            return null
        }
    }
}
