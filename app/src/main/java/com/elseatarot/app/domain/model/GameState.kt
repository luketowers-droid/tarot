package com.elseatarot.app.domain.model

sealed interface GameState {
    data object Start : GameState
    data object Scrying : GameState
    data object Selecting : GameState
    data class Revealing(
        val round: Int,
        val guessedCard: TarotCard,
        val targetCard: TarotCard,
        val isCorrect: Boolean
    ) : GameState
    data class RoundResult(
        val round: Int,
        val guessedCard: TarotCard,
        val targetCard: TarotCard,
        val isCorrect: Boolean
    ) : GameState
    data object Summary : GameState
    data object Codex : GameState
}
