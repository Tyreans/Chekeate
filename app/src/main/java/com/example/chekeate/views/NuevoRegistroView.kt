package com.example.chekeate.views

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.chekeate.components.CamposMedicionForm
import com.example.chekeate.components.MetroActionButton
import com.example.chekeate.components.MetroErrorDialog
import com.example.chekeate.components.MetroHeader
import com.example.chekeate.model.DateUtils
import com.example.chekeate.ui.theme.MetroGrayButton
import com.example.chekeate.ui.theme.MetroLimeGreen
import com.example.chekeate.ui.theme.MetroTextDark
import com.example.chekeate.ui.theme.MetroWhite
import com.example.chekeate.viewModel.RegistroViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NuevoRegistroView(
    navController: NavController,
    registroVM: RegistroViewModel
) {
    LaunchedEffect(Unit) {
        registroVM.resetNuevo()
    }

    val state = registroVM.state
    var showDatePicker by remember { mutableStateOf(false) }

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = DateUtils.isoToUtcMillis(state.fechaIso)
        )
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            shape = RectangleShape,
            colors = DatePickerDefaults.colors(containerColor = MetroWhite),
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            registroVM.onFechaChange(DateUtils.utcMillisToIso(millis))
                        }
                        showDatePicker = false
                    },
                    shape = RectangleShape
                ) {
                    Text("Aceptar", color = MetroTextDark, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showDatePicker = false },
                    shape = RectangleShape
                ) {
                    Text("Cancelar", color = MetroTextDark)
                }
            }
        ) {
            DatePicker(
                state = datePickerState,
                colors = DatePickerDefaults.colors(
                    containerColor = MetroWhite,
                    selectedDayContainerColor = MetroLimeGreen,
                    selectedDayContentColor = MetroTextDark,
                    todayDateBorderColor = MetroLimeGreen,
                    todayContentColor = MetroTextDark
                )
            )
        }
    }

    if (state.showErrorDialog) {
        MetroErrorDialog(
            message = state.errorMessage,
            onDismiss = { registroVM.dismissError() }
        )
    }

    Scaffold(
        containerColor = MetroWhite,
        topBar = {
            MetroHeader(title = "NUEVO")
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MetroWhite)
                .padding(paddingValues)
                .navigationBarsPadding()
                .padding(horizontal = 24.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {
                CamposMedicionForm(
                    state = state,
                    onSistolicaChange = registroVM::onSistolicaChange,
                    onDiastolicaChange = registroVM::onDiastolicaChange,
                    onGlucosaChange = registroVM::onGlucosaChange,
                    onOxigenoChange = registroVM::onOxigenoChange,
                    mostrarFecha = true,
                    onFechaClick = { showDatePicker = true }
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp, bottom = 8.dp)
            ) {
                MetroActionButton(
                    text = "guardar",
                    backgroundColor = MetroLimeGreen,
                    contentColor = MetroTextDark,
                    modifier = Modifier.weight(1f),
                    onClick = {
                        registroVM.guardarNuevo {
                            navController.popBackStack()
                        }
                    }
                )
                MetroActionButton(
                    text = "cancelar",
                    backgroundColor = MetroGrayButton,
                    contentColor = MetroTextDark,
                    modifier = Modifier.weight(1f),
                    onClick = { navController.popBackStack() }
                )
            }
        }
    }
}
