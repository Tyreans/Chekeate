package com.example.chekeate.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chekeate.ui.theme.MetroLimeGreen
import com.example.chekeate.ui.theme.MetroTextDark
import com.example.chekeate.ui.theme.MetroWhite

@Composable
fun MetroActionButton(
    text: String,
    backgroundColor: Color,
    contentColor: Color = MetroTextDark,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        shape = RectangleShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
            contentColor = contentColor
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 0.dp,
            pressedElevation = 0.dp
        ),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
        modifier = modifier.height(44.dp)
    ) {
        Text(
            text = text,
            fontSize = 15.sp,
            fontWeight = FontWeight.Normal,
            color = contentColor
        )
    }
}

@Composable
fun MetroErrorDialog(
    title: String = "Dato inválido",
    message: String,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        shape = RectangleShape,
        containerColor = MetroWhite,
        titleContentColor = MetroTextDark,
        textContentColor = MetroTextDark,
        title = {
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        },
        text = {
            Text(
                text = message,
                fontSize = 15.sp
            )
        },
        confirmButton = {
            TextButton(
                onClick = onDismiss,
                shape = RectangleShape
            ) {
                Text(
                    text = "Aceptar",
                    color = MetroLimeGreen,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    )
}
