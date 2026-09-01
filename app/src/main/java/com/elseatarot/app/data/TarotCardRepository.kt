package com.elseatarot.app.data

import com.elseatarot.app.domain.model.Difficulty
import com.elseatarot.app.domain.model.TarotCard

class TarotCardRepository {

    private val allCards: List<TarotCard> = TarotCardDefinitions.ALL_CARDS

    fun getAllCards(): List<TarotCard> = allCards

    fun getRandomCard(): TarotCard = allCards.random()

    fun getCandidateCards(targetCard: TarotCard, difficulty: Difficulty): List<TarotCard> {
        val totalCount = difficulty.cardCount
        if (totalCount >= allCards.size) {
            return allCards.shuffled()
        }
        val pool = allCards.filter { it.id != targetCard.id }.shuffled()
        val distractors = pool.take(totalCount - 1)
        return (distractors + targetCard).shuffled()
    }

    fun getCardById(id: String): TarotCard? = allCards.find { it.id == id }
}
