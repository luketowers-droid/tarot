package com.elseatarot.app.ui.viewmodel

import com.elseatarot.app.domain.model.*
import com.elseatarot.app.ui.components.MaskAnimationState

data class TarotUiState(
    val gameState: GameState = GameState.Start,
    val deckType: TarotDeckType = TarotDeckType.CLASSIC,
    val difficulty: Difficulty = Difficulty.MEDIUM,
    val currentRound: Int = 1,
    val maxRounds: Int = 5,
    val score: Int = 0,
    val targetCard: TarotCard? = null,
    val candidateCards: List<TarotCard> = emptyList(),
    val selectedCard: TarotCard? = null,
    val isSelectionCorrect: Boolean? = null,
    val maskAnimationState: MaskAnimationState = MaskAnimationState.IDLE,
    val gameHistory: List<GameHistoryItem> = emptyList(),
    val isSoundEnabled: Boolean = true,
    val isHapticsEnabled: Boolean = true,
    val inspectedCardForCodex: TarotCard? = null
) {
    val psychicRank: PsychicRank
        get() = PsychicRank.fromScore(score, maxRounds, difficulty)
}

sealed interface TarotUiEvent {
    data class SelectDeck(val deckType: TarotDeckType) : TarotUiEvent
    data class SelectDifficulty(val difficulty: Difficulty) : TarotUiEvent
    data class StartGame(val difficulty: Difficulty) : TarotUiEvent
    data object ReadyToSelect : TarotUiEvent
    data class MakeGuess(val card: TarotCard) : TarotUiEvent
    data object AdvanceRound : TarotUiEvent
    data object RestartGame : TarotUiEvent
    data object OpenCodex : TarotUiEvent
    data class InspectCodexCard(val card: TarotCard?) : TarotUiEvent
    data object CloseCodex : TarotUiEvent
    data object ToggleSound : TarotUiEvent
    data object ToggleHaptics : TarotUiEvent
}

sealed interface TarotUiEffect {
    data object SoundReveal : TarotUiEffect
    data object SoundSuccess : TarotUiEffect
    data object SoundFail : TarotUiEffect
    data object HapticClick : TarotUiEffect
    data class HapticAura(val isCorrect: Boolean) : TarotUiEffect
    data object HapticVeilPiercing : TarotUiEffect
}
