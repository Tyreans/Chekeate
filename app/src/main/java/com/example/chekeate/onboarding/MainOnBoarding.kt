package com.example.chekeate.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.chekeate.R
import com.example.chekeate.model.PageData
import com.example.chekeate.ui.theme.MetroWhite
import com.google.accompanist.pager.ExperimentalPagerApi
import com.google.accompanist.pager.rememberPagerState

@OptIn(ExperimentalPagerApi::class)
@Composable
fun MainOnBoarding(onFinish: () -> Unit) {
    val items = listOf(
        PageData(
            title = "CHEKEATE",
            description = "La app de seguimiento\nmedico mas\nusada en\nCuautitlán Izcalli",
            imageRes = R.drawable.onboarding_paso1
        ),
        PageData(
            title = "CHECK",
            description = "Facilite el trabajo a\nsu medico registrando:\n- Presion Arterial\n- Nivel de azucar\n- Nivel de Oxigeno",
            imageRes = R.drawable.onboarding_paso2
        ),
        PageData(
            title = "TODO\nLISTO",
            description = "",
            lottieRes = R.raw.ready_check,
            isLottie = true
        )
    )

    val pagerState = rememberPagerState(
        pageCount = items.size,
        initialOffscreenLimit = 2,
        infiniteLoop = false,
        initialPage = 0
    )

    OnBoardingPager(
        items = items,
        pagerState = pagerState,
        onFinish = onFinish,
        modifier = Modifier
            .fillMaxSize()
            .background(MetroWhite)
    )
}
