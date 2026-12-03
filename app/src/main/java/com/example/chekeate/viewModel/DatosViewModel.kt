package com.example.chekeate.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.chekeate.datastore.StoreOnBoarding
import com.example.chekeate.model.DateUtils
import com.example.chekeate.model.Datos
import com.example.chekeate.model.PromedioPresion
import com.example.chekeate.model.RegistroResumen
import com.example.chekeate.repository.DatosRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class DatosViewModel @Inject constructor(
    private val repository: DatosRepository,
    private val storeOnBoarding: StoreOnBoarding
) : ViewModel() {

    private val _onboardingCompleted = MutableStateFlow<Boolean?>(null)
    val onboardingCompleted = _onboardingCompleted.asStateFlow()

    private val _fechaHoy = MutableStateFlow(DateUtils.hoyIso())

    private val _registroHoy = MutableStateFlow<Datos?>(null)
    val registroHoy = _registroHoy.asStateFlow()

    private val _historial = MutableStateFlow<List<RegistroResumen>>(emptyList())
    val historial = _historial.asStateFlow()

    private val _promedioPresion = MutableStateFlow<PromedioPresion?>(null)
    val promedioPresion = _promedioPresion.asStateFlow()

    private val _promedioGlucosa = MutableStateFlow<Double?>(null)
    val promedioGlucosa = _promedioGlucosa.asStateFlow()

    private val _promedioOxigeno = MutableStateFlow<Double?>(null)
    val promedioOxigeno = _promedioOxigeno.asStateFlow()

    init {
        viewModelScope.launch(Dispatchers.IO) {
            storeOnBoarding.getOnBoarding.collect { completed ->
                _onboardingCompleted.value = completed
            }
        }
        viewModelScope.launch(Dispatchers.IO) {
            _fechaHoy.flatMapLatest { fecha ->
                repository.getRegistroPorFecha(fecha)
            }.collect { item ->
                _registroHoy.value = item
            }
        }
        viewModelScope.launch(Dispatchers.IO) {
            repository.getHistorialResumen().collect { lista ->
                _historial.value = lista
            }
        }
        viewModelScope.launch(Dispatchers.IO) {
            repository.getPromedioPresion().collect { promedio ->
                _promedioPresion.value = promedio
            }
        }
        viewModelScope.launch(Dispatchers.IO) {
            repository.getPromedioGlucosa().collect { promedio ->
                _promedioGlucosa.value = promedio
            }
        }
        viewModelScope.launch(Dispatchers.IO) {
            repository.getPromedioOxigeno().collect { promedio ->
                _promedioOxigeno.value = promedio
            }
        }
    }

    fun refrescarFechaHoy() {
        val hoy = DateUtils.hoyIso()
        if (_fechaHoy.value != hoy) {
            _fechaHoy.value = hoy
        }
    }

    fun completarOnBoarding() {
        viewModelScope.launch(Dispatchers.IO) {
            storeOnBoarding.saveOnBoarding(true)
        }
    }
}
