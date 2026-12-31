package com.elseatarot.app

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.elseatarot.app.audio.HapticFeedbackController
import com.elseatarot.app.audio.SoundEffectManager
import com.elseatarot.app.data.TarotCardRepository
import com.elseatarot.app.ui.screens.MainTarotScreen
import com.elseatarot.app.ui.theme.ElseaTarotTheme
import com.elseatarot.app.ui.theme.ObsidianBlack
import com.elseatarot.app.ui.viewmodel.TarotGameViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: TarotGameViewModel by viewModels {
        object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val repository = TarotCardRepository()
                val soundEffectManager = SoundEffectManager(applicationContext)
                val hapticController = HapticFeedbackController(applicationContext)
                return TarotGameViewModel(
                    repository = repository,
                    soundEffectManager = soundEffectManager,
                    hapticController = hapticController
                ) as T
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )

        setContent {
            ElseaTarotTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = ObsidianBlack
                ) {
                    MainTarotScreen(viewModel = viewModel)
                }
            }
        }
    }
}
