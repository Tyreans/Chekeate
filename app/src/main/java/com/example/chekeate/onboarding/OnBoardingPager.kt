package com.example.chekeate.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chekeate.R
import com.example.chekeate.model.PageData
import com.example.chekeate.ui.theme.MetroTextDark
import com.example.chekeate.ui.theme.MetroWhite
import com.google.accompanist.pager.ExperimentalPagerApi
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.PagerState

@OptIn(ExperimentalPagerApi::class)
@Composable
fun OnBoardingPager(
    items: List<PageData>,
    pagerState: PagerState,
    onFinish: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MetroWhite)
            .statusBarsPadding()
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) { page ->
            when (page) {
                0 -> OnBoardingStepOne(items[page])
                1 -> OnBoardingStepTwo(items[page])
                else -> OnBoardingStepThree(items[page], onFinish)
            }
        }
        PagerIndicator(size = items.size, currentPage = pagerState.currentPage)
    }
}

@Composable
private fun OnBoardingStepOne(data: PageData) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 36.dp)
    ) {
        Text(
            text = data.title,
            fontSize = 48.sp,
            fontWeight = FontWeight.Light,
            color = MetroTextDark,
            modifier = Modifier.padding(horizontal = 24.dp)
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = data.description,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = MetroTextDark,
            textAlign = TextAlign.End,
            lineHeight = 24.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        )
        Spacer(modifier = Modifier.weight(1f))
        data.imageRes?.let { resId ->
            Image(
                painter = painterResource(id = resId),
                contentDescription = data.title,
                contentScale = ContentScale.Fit,
                alignment = Alignment.BottomStart,
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .height(360.dp)
            )
        }
    }
}

@Composable
private fun OnBoardingStepTwo(data: PageData) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 36.dp)
    ) {
        Text(
            text = data.title,
            fontSize = 48.sp,
            fontWeight = FontWeight.Light,
            color = MetroTextDark,
            textAlign = TextAlign.End,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        )
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = data.description,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = MetroTextDark,
            textAlign = TextAlign.Start,
            lineHeight = 24.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
        )
        Spacer(modifier = Modifier.weight(1f))
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.BottomEnd
        ) {
            data.imageRes?.let { resId ->
                Image(
                    painter = painterResource(id = resId),
                    contentDescription = data.title,
                    contentScale = ContentScale.Fit,
                    alignment = Alignment.BottomEnd,
                    modifier = Modifier
                        .fillMaxWidth(0.85f)
                        .height(360.dp)
                )
            }
        }
    }
}

@Composable
private fun OnBoardingStepThree(
    data: PageData,
    onFinish: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 36.dp, bottom = 12.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = data.title,
            fontSize = 52.sp,
            fontWeight = FontWeight.Light,
            color = MetroTextDark,
            lineHeight = 56.sp,
            modifier = Modifier.padding(horizontal = 24.dp)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            LoaderData(
                modifier = Modifier.size(220.dp),
                image = data.lottieRes ?: R.raw.ready_check
            )
        }
        ButtonFinish(currentPage = 2, onFinish = onFinish)
    }
}
