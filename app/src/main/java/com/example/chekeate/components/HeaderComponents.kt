package com.example.chekeate.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chekeate.R
import com.example.chekeate.ui.theme.MetroHeaderGray
import com.example.chekeate.ui.theme.MetroTextDark

@Composable
fun MetroHeader(title: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MetroHeaderGray)
            .statusBarsPadding()
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = R.drawable.icono_chekeate),
            contentDescription = "CHEKEATE",
            modifier = Modifier.size(48.dp),
            contentScale = ContentScale.Fit
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(
                text = "CHEKEATE",
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = MetroTextDark,
                letterSpacing = 0.8.sp
            )
            Text(
                text = title,
                fontSize = 30.sp,
                fontWeight = FontWeight.Light,
                color = MetroTextDark,
                lineHeight = 32.sp
            )
        }
    }
}
