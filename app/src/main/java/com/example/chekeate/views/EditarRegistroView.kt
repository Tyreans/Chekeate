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
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.chekeate.components.CamposMedicionForm
import com.example.chekeate.components.MetroActionButton
import com.example.chekeate.components.MetroErrorDialog
import com.example.chekeate.components.MetroHeader
import com.example.chekeate.model.DateUtils
import com.example.chekeate.ui.theme.MetroLimeGreen
import com.example.chekeate.ui.theme.MetroRedDelete
import com.example.chekeate.ui.theme.MetroTextDark
import com.example.chekeate.ui.theme.MetroWhite
import com.example.chekeate.viewModel.RegistroViewModel

@Composable
fun EditarRegistroView(
    navController: NavController,
    registroVM: RegistroViewModel,
    id: Int
) {
    LaunchedEffect(id) {
        registroVM.cargarRegistro(id)
    }

    val state = registroVM.state

    if (state.showErrorDialog) {
        MetroErrorDialog(
            message = state.errorMessage,
            onDismiss = { registroVM.dismissError() }
        )
    }

    Scaffold(
        containerColor = MetroWhite,
        topBar = {
            MetroHeader(title = DateUtils.isoToDisplaySlash(state.fechaIso))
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
                    mostrarFecha = false
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp, bottom = 8.dp)
            ) {
                MetroActionButton(
                    text = "aceptar",
                    backgroundColor = MetroLimeGreen,
                    contentColor = MetroTextDark,
                    modifier = Modifier.weight(1f),
                    onClick = {
                        registroVM.actualizarRegistro {
                            navController.popBackStack()
                        }
                    }
                )
                MetroActionButton(
                    text = "eliminar",
                    backgroundColor = MetroRedDelete,
                    contentColor = MetroWhite,
                    modifier = Modifier.weight(1f),
                    onClick = {
                        registroVM.eliminarRegistroActual {
                            navController.popBackStack()
                        }
                    }
                )
            }
        }
    }
}
