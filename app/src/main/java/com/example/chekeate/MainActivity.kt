package com.example.chekeate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.chekeate.navigator.NavManager
import com.example.chekeate.ui.theme.ChekeateTheme
import com.example.chekeate.ui.theme.MetroWhite
import com.example.chekeate.viewModel.DatosViewModel
import com.example.chekeate.viewModel.RegistroViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val datosVM: DatosViewModel by viewModels()
    private val registroVM: RegistroViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)

        splashScreen.setKeepOnScreenCondition {
            datosVM.onboardingCompleted.value == null
        }

        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            ),
            navigationBarStyle = SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            )
        )

        setContent {
            val onboardingCompleted by datosVM.onboardingCompleted.collectAsState()
            ChekeateTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MetroWhite
                ) {
                    if (onboardingCompleted != null) {
                        val startDestination = if (onboardingCompleted == true) {
                            "Inicio"
                        } else {
                            "OnBoarding"
                        }
                        NavManager(
                            datosVM = datosVM,
                            registroVM = registroVM,
                            startDestination = startDestination
                        )
                    }
                }
            }
        }
    }
}
