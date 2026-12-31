package com.elseatarot.app.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.elseatarot.app.audio.HapticFeedbackController
import com.elseatarot.app.audio.SoundEffectManager
import com.elseatarot.app.data.TarotCardRepository
import com.elseatarot.app.domain.model.*
import com.elseatarot.app.ui.components.MaskAnimationState
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TarotGameViewModel(
    private val repository: TarotCardRepository = TarotCardRepository(),
    private val soundEffectManager: SoundEffectManager? = null,
    private val hapticController: HapticFeedbackController? = null
) : ViewModel() {

    private val _uiState = MutableStateFlow(TarotUiState())
    val uiState: StateFlow<TarotUiState> = _uiState.asStateFlow()

    private var revealSequenceJob: Job? = null
    private var codexReturnState: GameState = GameState.Start

    fun onEvent(event: TarotUiEvent) {
        when (event) {
            is TarotUiEvent.SelectDeck -> onSelectDeck(event.deckType)
            is TarotUiEvent.SelectDifficulty -> onSelectDifficulty(event.difficulty)
            is TarotUiEvent.StartGame -> startGame(event.difficulty)
            is TarotUiEvent.ReadyToSelect -> onReadyToSelect()
            is TarotUiEvent.MakeGuess -> onMakeGuess(event.card)
            is TarotUiEvent.AdvanceRound -> advanceRound()
            is TarotUiEvent.RestartGame -> restartGame()
            is TarotUiEvent.OpenCodex -> onOpenCodex()
            is TarotUiEvent.InspectCodexCard -> onInspectCodexCard(event.card)
            is TarotUiEvent.CloseCodex -> onCloseCodex()
            is TarotUiEvent.ToggleSound -> onToggleSound()
            is TarotUiEvent.ToggleHaptics -> onToggleHaptics()
        }
    }

    private fun onSelectDeck(deckType: TarotDeckType) {
        hapticController?.click()
        _uiState.update { it.copy(deckType = deckType) }
    }

    private fun onSelectDifficulty(difficulty: Difficulty) {
        hapticController?.click()
        _uiState.update { it.copy(difficulty = difficulty) }
    }

    private fun startGame(difficulty: Difficulty) {
        revealSequenceJob?.cancel()
        revealSequenceJob = null
        hapticController?.click()
        _uiState.update {
            it.copy(
                difficulty = difficulty,
                currentRound = 1,
                score = 0,
                gameHistory = emptyList()
            )
        }
        initRound(roundNumber = 1)
    }

    private fun initRound(roundNumber: Int) {
        val target = repository.getRandomCard()
        val candidates = repository.getCandidateCards(target, _uiState.value.difficulty)

        _uiState.update {
            it.copy(
                gameState = GameState.Scrying,
                currentRound = roundNumber,
                targetCard = target,
                candidateCards = candidates,
                selectedCard = null,
                isSelectionCorrect = null,
                maskAnimationState = MaskAnimationState.IDLE
            )
        }
    }

    private fun onReadyToSelect() {
        hapticController?.click()
        _uiState.update { it.copy(gameState = GameState.Selecting) }
    }

    private fun onMakeGuess(card: TarotCard) {
        val currentState = _uiState.value
        val target = currentState.targetCard ?: return
        if (currentState.selectedCard != null) return // Ignore if already selected

        val isCorrect = card.id == target.id

        _uiState.update {
            it.copy(
                selectedCard = card,
                isSelectionCorrect = isCorrect
            )
        }

        // 1. Aura glow flash and tactile vibration
        hapticController?.pulseAura(isCorrect)

        val roundNumber = currentState.currentRound

        revealSequenceJob?.cancel()
        revealSequenceJob = viewModelScope.launch {
            // 2. Pause 700ms so the seeker can admire the aura glow
            delay(700)

            _uiState.update {
                it.copy(
                    gameState = GameState.Revealing(
                        round = roundNumber,
                        guessedCard = card,
                        targetCard = target,
                        isCorrect = isCorrect
                    ),
                    maskAnimationState = MaskAnimationState.WOBBLE
                )
            }

            soundEffectManager?.playReveal()
            hapticController?.veilPiercing()

            // 3. Wobble for 800ms
            delay(800)

            // 4. Start ethereal smoke dissolve
            _uiState.update { it.copy(maskAnimationState = MaskAnimationState.DISSOLVE) }

            // 5. Dissolve runs for 2000ms
            delay(2000)

            // 6. Record in game history & update score atomically from current state
            if (isCorrect) {
                soundEffectManager?.playSuccess()
            } else {
                soundEffectManager?.playFail()
            }

            _uiState.update { latest ->
                val newHistoryItem = GameHistoryItem(
                    round = latest.currentRound,
                    guessedCard = card,
                    actualCard = target,
                    isCorrect = isCorrect
                )
                latest.copy(
                    maskAnimationState = MaskAnimationState.REVEALED,
                    gameState = GameState.RoundResult(
                        round = latest.currentRound,
                        guessedCard = card,
                        targetCard = target,
                        isCorrect = isCorrect
                    ),
                    score = if (isCorrect) latest.score + 1 else latest.score,
                    gameHistory = latest.gameHistory + newHistoryItem
                )
            }
        }
    }

    private fun advanceRound() {
        hapticController?.click()
        val currentRound = _uiState.value.currentRound
        val maxRounds = _uiState.value.maxRounds

        if (currentRound < maxRounds) {
            initRound(roundNumber = currentRound + 1)
        } else {
            _uiState.update { it.copy(gameState = GameState.Summary) }
        }
    }

    private fun restartGame() {
        revealSequenceJob?.cancel()
        revealSequenceJob = null
        codexReturnState = GameState.Start
        hapticController?.click()
        _uiState.update {
            it.copy(
                gameState = GameState.Start,
                selectedCard = null,
                isSelectionCorrect = null,
                maskAnimationState = MaskAnimationState.IDLE
            )
        }
    }

    private fun onOpenCodex() {
        revealSequenceJob?.cancel()
        revealSequenceJob = null
        codexReturnState = if (_uiState.value.gameState == GameState.Summary) {
            GameState.Summary
        } else {
            GameState.Start
        }
        hapticController?.click()
        _uiState.update { it.copy(gameState = GameState.Codex, inspectedCardForCodex = null) }
    }

    private fun onInspectCodexCard(card: TarotCard?) {
        hapticController?.click()
        _uiState.update { it.copy(inspectedCardForCodex = card) }
    }

    private fun onCloseCodex() {
        hapticController?.click()
        val returnTo = codexReturnState
        codexReturnState = GameState.Start
        _uiState.update { it.copy(gameState = returnTo, inspectedCardForCodex = null) }
    }

    private fun onToggleSound() {
        val newSoundState = !_uiState.value.isSoundEnabled
        soundEffectManager?.isMuted = !newSoundState
        _uiState.update { it.copy(isSoundEnabled = newSoundState) }
    }

    private fun onToggleHaptics() {
        val newHapticState = !_uiState.value.isHapticsEnabled
        hapticController?.isHapticsEnabled = newHapticState
        _uiState.update { it.copy(isHapticsEnabled = newHapticState) }
    }

    override fun onCleared() {
        super.onCleared()
        revealSequenceJob?.cancel()
        soundEffectManager?.release()
    }
}
