package com.elseatarot.app.domain.model

data class GameHistoryItem(
    val round: Int,
    val guessedCard: TarotCard,
    val actualCard: TarotCard,
    val isCorrect: Boolean
)
