package com.example.chekeate

import com.example.chekeate.model.DateUtils
import com.example.chekeate.state.RegistroState
import com.example.chekeate.viewModel.RegistroViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class ValidacionYFechasTest {

    private fun estadoValido(
        fechaIso: String = "2026-12-03",
        sistolica: String = "120",
        diastolica: String = "80",
        glucosa: String = "100",
        oxigeno: String = "95"
    ) = RegistroState(
        fechaIso = fechaIso,
        sistolica = sistolica,
        diastolica = diastolica,
        glucosa = glucosa,
        oxigeno = oxigeno
    )

    @Test
    fun dateUtils_convierteEntreIsoYFormatosDePantalla() {
        val iso = "2026-12-03"
        assertEquals("03/12/2026", DateUtils.isoToDisplaySlash(iso))
        assertEquals("03-12-2026", DateUtils.isoToDisplayDash(iso))

        val millis = DateUtils.isoToUtcMillis(iso)
        assertEquals(iso, DateUtils.utcMillisToIso(millis))
    }

    @Test
    fun validacion_aceptaValoresValidosYLimitesExactos() {
        assertNull(RegistroViewModel.validarCampos(estadoValido()))
        assertNull(
            RegistroViewModel.validarCampos(
                estadoValido(sistolica = "50", diastolica = "30", glucosa = "20", oxigeno = "0")
            )
        )
        assertNull(
            RegistroViewModel.validarCampos(
                estadoValido(sistolica = "300", diastolica = "200", glucosa = "600", oxigeno = "100")
            )
        )
    }

    @Test
    fun validacion_rechazaCamposVaciosYFueraDeRango() {
        assertNotNull(RegistroViewModel.validarCampos(estadoValido(sistolica = "")))
        assertNotNull(RegistroViewModel.validarCampos(estadoValido(diastolica = "")))
        assertNotNull(RegistroViewModel.validarCampos(estadoValido(glucosa = "")))
        assertNotNull(RegistroViewModel.validarCampos(estadoValido(oxigeno = "")))

        assertNotNull(RegistroViewModel.validarCampos(estadoValido(sistolica = "49")))
        assertNotNull(RegistroViewModel.validarCampos(estadoValido(sistolica = "301")))
        assertNotNull(RegistroViewModel.validarCampos(estadoValido(diastolica = "29")))
        assertNotNull(RegistroViewModel.validarCampos(estadoValido(diastolica = "201")))
        assertNotNull(RegistroViewModel.validarCampos(estadoValido(glucosa = "19")))
        assertNotNull(RegistroViewModel.validarCampos(estadoValido(glucosa = "601")))
        assertNotNull(RegistroViewModel.validarCampos(estadoValido(oxigeno = "101")))
    }
}
