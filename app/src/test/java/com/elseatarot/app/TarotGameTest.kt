package com.elseatarot.app

import com.elseatarot.app.data.TarotCardDefinitions
import com.elseatarot.app.data.TarotCardRepository
import com.elseatarot.app.domain.model.Difficulty
import com.elseatarot.app.domain.model.PsychicRank
import com.elseatarot.app.domain.model.TarotDeckType
import org.junit.Assert.*
import org.junit.Test

class TarotGameTest {

    private val repository = TarotCardRepository()

    @Test
    fun testAll22MajorArcanaCardsExist() {
        val allCards = repository.getAllCards()
        assertEquals("There should be exactly 22 Major Arcana cards", 22, allCards.size)

        val uniqueIds = allCards.map { it.id }.toSet()
        assertEquals("All card IDs must be unique", 22, uniqueIds.size)
    }

    @Test
    fun testCandidateCardGenerationMatchesDifficulty() {
        val target = repository.getAllCards().first()

        val easyCandidates = repository.getCandidateCards(target, Difficulty.EASY)
        assertEquals(2, easyCandidates.size)
        assertTrue("Candidate list must contain target card", easyCandidates.any { it.id == target.id })

        val mediumCandidates = repository.getCandidateCards(target, Difficulty.MEDIUM)
        assertEquals(5, mediumCandidates.size)
        assertTrue("Candidate list must contain target card", mediumCandidates.any { it.id == target.id })

        val hardCandidates = repository.getCandidateCards(target, Difficulty.HARD)
        assertEquals(22, hardCandidates.size)
        assertTrue("Candidate list must contain target card", hardCandidates.any { it.id == target.id })
    }

    @Test
    fun testPsychicRankCalculation() {
        val perfectOracle = PsychicRank.fromScore(score = 5, totalRounds = 5, difficulty = Difficulty.MEDIUM)
        assertEquals(PsychicRank.ORACLE, perfectOracle)

        val highMystic = PsychicRank.fromScore(score = 4, totalRounds = 5, difficulty = Difficulty.MEDIUM)
        assertEquals(PsychicRank.HIGH_MYSTIC, highMystic)

        val novice = PsychicRank.fromScore(score = 0, totalRounds = 5, difficulty = Difficulty.MEDIUM)
        assertEquals(PsychicRank.NOVICE, novice)
    }

    @Test
    fun testDeckDrawablesAssignedCorrectly() {
        val fool = TarotCardDefinitions.ALL_CARDS.first { it.id == "the_fool" }
        assertNotEquals(0, fool.getDrawableRes(TarotDeckType.CLASSIC))
        assertNotEquals(0, fool.getDrawableRes(TarotDeckType.ENHANCED))
    }
}
