package com.example.chekeate.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chekeate.R
import com.example.chekeate.model.DateUtils
import com.example.chekeate.state.RegistroState
import com.example.chekeate.ui.theme.MetroBorderGray
import com.example.chekeate.ui.theme.MetroMint
import com.example.chekeate.ui.theme.MetroTextDark
import com.example.chekeate.ui.theme.MetroTextSecondary
import com.example.chekeate.ui.theme.MetroWhite

@Composable
fun MetricTile(
    @DrawableRes iconRes: Int,
    contentDescription: String,
    valueText: String,
    unitText: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(68.dp)
                .background(color = MetroMint, shape = RectangleShape),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = iconRes),
                contentDescription = contentDescription,
                modifier = Modifier.size(40.dp),
                contentScale = ContentScale.Fit
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = valueText,
            fontSize = 18.sp,
            fontWeight = FontWeight.Normal,
            color = MetroTextDark,
            textAlign = TextAlign.Center
        )
        Text(
            text = unitText,
            fontSize = 12.sp,
            fontWeight = FontWeight.Light,
            color = MetroTextSecondary,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun MetroInputBox(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = ""
) {
    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        textStyle = TextStyle(
            fontSize = 18.sp,
            fontWeight = FontWeight.Normal,
            color = MetroTextDark,
            textAlign = TextAlign.Center
        ),
        cursorBrush = SolidColor(MetroTextDark),
        modifier = modifier
            .height(40.dp)
            .background(MetroWhite, RectangleShape)
            .border(width = 1.dp, color = MetroBorderGray, shape = RectangleShape)
            .padding(horizontal = 8.dp),
        decorationBox = { innerTextField ->
            Box(
                contentAlignment = Alignment.CenterStart,
                modifier = Modifier.fillMaxWidth()
            ) {
                if (value.isEmpty() && placeholder.isNotEmpty()) {
                    Text(
                        text = placeholder,
                        fontSize = 14.sp,
                        color = MetroTextSecondary
                    )
                }
                innerTextField()
            }
        }
    )
}

@Composable
fun MetroMetricFieldRow(
    @DrawableRes iconRes: Int,
    label: String,
    content: @Composable () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .background(MetroMint, RectangleShape),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = iconRes),
                contentDescription = label,
                modifier = Modifier.size(38.dp),
                contentScale = ContentScale.Fit
            )
        }
        Spacer(modifier = Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal,
                color = MetroTextDark,
                letterSpacing = 0.4.sp
            )
            Spacer(modifier = Modifier.height(6.dp))
            content()
        }
    }
}

@Composable
fun CamposMedicionForm(
    state: RegistroState,
    onSistolicaChange: (String) -> Unit,
    onDiastolicaChange: (String) -> Unit,
    onGlucosaChange: (String) -> Unit,
    onOxigenoChange: (String) -> Unit,
    mostrarFecha: Boolean,
    onFechaClick: () -> Unit = {}
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "CAMPOS",
            fontSize = 20.sp,
            fontWeight = FontWeight.Light,
            color = MetroTextDark,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        MetroMetricFieldRow(
            iconRes = R.drawable.ic_presion,
            label = "PRESION SANGUINEA"
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MetroInputBox(
                    value = state.sistolica,
                    onValueChange = onSistolicaChange,
                    modifier = Modifier.width(84.dp)
                )
                Text(
                    text = "/",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Light,
                    color = MetroTextDark
                )
                MetroInputBox(
                    value = state.diastolica,
                    onValueChange = onDiastolicaChange,
                    modifier = Modifier.width(84.dp)
                )
                Text(
                    text = "mmHg",
                    fontSize = 12.sp,
                    color = MetroTextSecondary
                )
            }
        }

        MetroMetricFieldRow(
            iconRes = R.drawable.ic_glucosa,
            label = "NIVEL DE AZUCAR"
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MetroInputBox(
                    value = state.glucosa,
                    onValueChange = onGlucosaChange,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "mg/dL",
                    fontSize = 12.sp,
                    color = MetroTextSecondary
                )
            }
        }

        MetroMetricFieldRow(
            iconRes = R.drawable.ic_oxigeno,
            label = "NIVEL DE OXIGENO"
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MetroInputBox(
                    value = state.oxigeno,
                    onValueChange = onOxigenoChange,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "%",
                    fontSize = 14.sp,
                    color = MetroTextSecondary
                )
            }
        }

        if (mostrarFecha) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.size(64.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_calendario),
                        contentDescription = "Fecha",
                        modifier = Modifier.size(46.dp),
                        contentScale = ContentScale.Fit
                    )
                }
                Spacer(modifier = Modifier.width(14.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "FECHA",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Normal,
                        color = MetroTextDark
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(40.dp)
                            .background(MetroWhite, RectangleShape)
                            .border(1.dp, MetroBorderGray, RectangleShape)
                            .clickable { onFechaClick() }
                            .padding(horizontal = 12.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text(
                            text = DateUtils.isoToDisplaySlash(state.fechaIso),
                            fontSize = 16.sp,
                            color = MetroTextDark
                        )
                    }
                }
            }
        }
    }
}
