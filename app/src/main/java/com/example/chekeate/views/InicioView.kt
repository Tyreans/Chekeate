package com.example.chekeate.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.chekeate.R
import com.example.chekeate.components.MetroActionButton
import com.example.chekeate.components.MetroHeader
import com.example.chekeate.components.MetricTile
import com.example.chekeate.ui.theme.MetroDarkGreenFrame
import com.example.chekeate.ui.theme.MetroGrayButton
import com.example.chekeate.ui.theme.MetroLimeGreen
import com.example.chekeate.ui.theme.MetroTextDark
import com.example.chekeate.ui.theme.MetroWhite
import com.example.chekeate.viewModel.DatosViewModel

@Composable
fun InicioView(
    navController: NavController,
    datosVM: DatosViewModel
) {
    val registroHoy by datosVM.registroHoy.collectAsState()

    LaunchedEffect(Unit) {
        datosVM.refrescarFechaHoy()
    }

    Scaffold(
        containerColor = MetroWhite,
        topBar = {
            MetroHeader(title = "INICIO")
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MetroWhite)
                .padding(paddingValues)
                .navigationBarsPadding()
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(210.dp)
                        .border(width = 10.dp, color = MetroDarkGreenFrame, shape = RectangleShape)
                        .padding(10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.doctor_perrito),
                        contentDescription = "Doctor Chekeate",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Spacer(modifier = Modifier.height(22.dp))

                Text(
                    text = "MEDICIONES DEL DIA",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Light,
                    color = MetroTextDark,
                    letterSpacing = 0.5.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                val presionText = registroHoy?.let { "${it.sistolica}/${it.diastolica}" } ?: "~"
                val glucosaText = registroHoy?.glucosa?.toString() ?: "~"
                val oxigenoText = registroHoy?.let { "${it.oxigeno}%" } ?: "~"

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    MetricTile(
                        iconRes = R.drawable.ic_presion,
                        contentDescription = "Presión arterial",
                        valueText = presionText,
                        unitText = "mmHg"
                    )
                    MetricTile(
                        iconRes = R.drawable.ic_glucosa,
                        contentDescription = "Nivel de azúcar",
                        valueText = glucosaText,
                        unitText = "mg/dl"
                    )
                    MetricTile(
                        iconRes = R.drawable.ic_oxigeno,
                        contentDescription = "Oxigenación",
                        valueText = oxigenoText,
                        unitText = "oxigenacion"
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp)
            ) {
                MetroActionButton(
                    text = "agregar",
                    backgroundColor = MetroLimeGreen,
                    contentColor = MetroTextDark,
                    modifier = Modifier.weight(1f),
                    onClick = { navController.navigate("Nuevo") }
                )
                MetroActionButton(
                    text = "historial",
                    backgroundColor = MetroGrayButton,
                    contentColor = MetroTextDark,
                    modifier = Modifier.weight(1f),
                    onClick = { navController.navigate("Historial") }
                )
            }
        }
    }
}
