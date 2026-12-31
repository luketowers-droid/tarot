package com.elseatarot.app.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.elseatarot.app.domain.model.GameState
import com.elseatarot.app.ui.components.MysticalBackground
import com.elseatarot.app.ui.viewmodel.TarotGameViewModel
import com.elseatarot.app.ui.viewmodel.TarotUiEvent

@Composable
fun MainTarotScreen(
    viewModel: TarotGameViewModel,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsState()

    // Handle back button behavior idiomatic to Android
    BackHandler(enabled = state.gameState != GameState.Start) {
        when (state.gameState) {
            GameState.Codex -> viewModel.onEvent(TarotUiEvent.CloseCodex)
            GameState.Summary -> viewModel.onEvent(TarotUiEvent.RestartGame)
            else -> viewModel.onEvent(TarotUiEvent.RestartGame)
        }
    }

    MysticalBackground(modifier = modifier) {
        AnimatedContent(
            targetState = state.gameState,
            transitionSpec = {
                fadeIn(animationSpec = tween(350)) togetherWith fadeOut(animationSpec = tween(350))
            },
            label = "ScreenTransition",
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
        ) { currentGameState ->
            when (currentGameState) {
                is GameState.Start -> {
                    StartScreen(
                        state = state,
                        onEvent = viewModel::onEvent
                    )
                }
                is GameState.Scrying -> {
                    ScryingScreen(
                        state = state,
                        onEvent = viewModel::onEvent
                    )
                }
                is GameState.Selecting -> {
                    SelectionScreen(
                        state = state,
                        onEvent = viewModel::onEvent
                    )
                }
                is GameState.Revealing -> {
                    RevealingScreen(
                        state = state
                    )
                }
                is GameState.RoundResult -> {
                    ResultScreen(
                        state = state,
                        resultState = currentGameState,
                        onEvent = viewModel::onEvent
                    )
                }
                is GameState.Summary -> {
                    EndSummaryScreen(
                        state = state,
                        onEvent = viewModel::onEvent
                    )
                }
                is GameState.Codex -> {
                    CodexScreen(
                        state = state,
                        onEvent = viewModel::onEvent
                    )
                }
            }
        }
    }
}
