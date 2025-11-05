package com.santiagomurciarodriguez.imc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.santiagomurciarodriguez.imc.ui.ImcScreen
import com.santiagomurciarodriguez.imc.viewmodel.ImcViewModel
import com.santiagomurciarodriguez.imc.ui.theme.IMCTheme

class MainActivity : ComponentActivity() {
    private val vm: ImcViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Si tu Theme tiene otro nombre, reemplázalo aquí por el que exista en ui.theme
            IMCTheme {
                ImcScreen(viewModel = vm)
            }
        }
    }
}