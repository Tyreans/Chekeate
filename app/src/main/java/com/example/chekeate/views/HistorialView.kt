package com.example.chekeate.views

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.chekeate.R
import com.example.chekeate.components.MetroHeader
import com.example.chekeate.components.MetricTile
import com.example.chekeate.model.DateUtils
import com.example.chekeate.ui.theme.MetroDivider
import com.example.chekeate.ui.theme.MetroTextDark
import com.example.chekeate.ui.theme.MetroWhite
import com.example.chekeate.viewModel.DatosViewModel
import kotlin.math.roundToInt

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun HistorialView(
    navController: NavController,
    datosVM: DatosViewModel
) {
    val historial by datosVM.historial.collectAsState()
    val promedioPresion by datosVM.promedioPresion.collectAsState()
    val promedioGlucosa by datosVM.promedioGlucosa.collectAsState()
    val promedioOxigeno by datosVM.promedioOxigeno.collectAsState()

    val presionAvgText = if (
        promedioPresion?.sistolica != null &&
        promedioPresion?.diastolica != null
    ) {
        "${promedioPresion!!.sistolica!!.roundToInt()}/${promedioPresion!!.diastolica!!.roundToInt()}"
    } else {
        "~"
    }
    val glucosaAvgText = promedioGlucosa?.roundToInt()?.toString() ?: "~"
    val oxigenoAvgText = promedioOxigeno?.let { "${it.roundToInt()}%" } ?: "~"

    Scaffold(
        containerColor = MetroWhite,
        topBar = {
            MetroHeader(title = "HISTORIAL")
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MetroWhite)
                .padding(paddingValues)
                .navigationBarsPadding()
        ) {
            stickyHeader {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MetroWhite)
                        .padding(horizontal = 24.dp, vertical = 18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "PROMEDIO HISTORICO",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Light,
                        color = MetroTextDark,
                        letterSpacing = 0.5.sp
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        MetricTile(
                            iconRes = R.drawable.ic_presion,
                            contentDescription = "Presión promedio",
                            valueText = presionAvgText,
                            unitText = "mmHg"
                        )
                        MetricTile(
                            iconRes = R.drawable.ic_glucosa,
                            contentDescription = "Glucosa promedio",
                            valueText = glucosaAvgText,
                            unitText = "mg/dl"
                        )
                        MetricTile(
                            iconRes = R.drawable.ic_oxigeno,
                            contentDescription = "Oxígeno promedio",
                            valueText = oxigenoAvgText,
                            unitText = "oxigenacion"
                        )
                    }
                }
            }

            items(
                items = historial,
                key = { it.id }
            ) { registro ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            navController.navigate("Editar/${registro.id}")
                        }
                        .padding(horizontal = 24.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.ic_calendario),
                            contentDescription = "Registro",
                            modifier = Modifier.size(44.dp),
                            contentScale = ContentScale.Fit
                        )
                        Spacer(modifier = Modifier.width(14.dp))
                        Text(
                            text = "REGISTRO ${DateUtils.isoToDisplayDash(registro.fecha)}",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Normal,
                            color = MetroTextDark
                        )
                    }
                    HorizontalDivider(thickness = 1.dp, color = MetroDivider)
                }
            }
        }
    }
}
