package com.example.chekeate.onboarding

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.chekeate.components.MetroActionButton
import com.example.chekeate.ui.theme.MetroLimeGreen
import com.example.chekeate.ui.theme.MetroTextDark

@Composable
fun ButtonFinish(
    currentPage: Int,
    onFinish: () -> Unit
) {
    if (currentPage == 2) {
        MetroActionButton(
            text = "empezar",
            backgroundColor = MetroLimeGreen,
            contentColor = MetroTextDark,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 16.dp),
            onClick = onFinish
        )
    }
}
