package com.example.chekeate.model

data class PageData(
    val title: String,
    val description: String,
    val imageRes: Int? = null,
    val lottieRes: Int? = null,
    val isLottie: Boolean = false
)
