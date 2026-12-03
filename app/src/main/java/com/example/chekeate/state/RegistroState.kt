package com.example.chekeate.state

import com.example.chekeate.model.DateUtils

data class RegistroState(
    val id: Int = 0,
    val fechaIso: String = DateUtils.hoyIso(),
    val sistolica: String = "",
    val diastolica: String = "",
    val glucosa: String = "",
    val oxigeno: String = "",
    val showErrorDialog: Boolean = false,
    val errorMessage: String = ""
)
