package com.example.chekeate.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import com.example.chekeate.ui.theme.MetroGrayButton
import com.example.chekeate.ui.theme.MetroLimeGreen

@Composable
fun PagerIndicator(size: Int, currentPage: Int) {
    Row(
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier.padding(vertical = 12.dp)
    ) {
        repeat(size) {
            Indicator(isSelect = it == currentPage)
        }
    }
}

@Composable
fun Indicator(isSelect: Boolean) {
    Box(
        modifier = Modifier
            .padding(horizontal = 4.dp)
            .height(6.dp)
            .width(28.dp)
            .background(
                color = if (isSelect) MetroLimeGreen else MetroGrayButton,
                shape = RectangleShape
            )
    )
}
