package com.elseatarot.app

import com.elseatarot.app.data.TarotCardDefinitions
import com.elseatarot.app.data.TarotCardRepository
import com.elseatarot.app.domain.model.Difficulty
import com.elseatarot.app.domain.model.GameState
import com.elseatarot.app.domain.model.PsychicRank
import com.elseatarot.app.domain.model.TarotDeckType
import com.elseatarot.app.ui.viewmodel.TarotGameViewModel
import com.elseatarot.app.ui.viewmodel.TarotUiEvent
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class TarotGameTest {

    private val repository = TarotCardRepository()
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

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

    @Test
    fun testRestartDuringRevealCancelsCoroutinesCleanly() = runTest(testDispatcher) {
        val viewModel = TarotGameViewModel(repository = repository)
        viewModel.onEvent(TarotUiEvent.StartGame(Difficulty.EASY))
        viewModel.onEvent(TarotUiEvent.ReadyToSelect)

        val target = requireNotNull(viewModel.uiState.value.targetCard)
        viewModel.onEvent(TarotUiEvent.MakeGuess(target))

        // Advance partway into the reveal sequence, then back out to Start
        advanceTimeBy(1000)
        assertTrue(viewModel.uiState.value.gameState is GameState.Revealing)

        viewModel.onEvent(TarotUiEvent.RestartGame)
        assertEquals(GameState.Start, viewModel.uiState.value.gameState)

        // Advance past the entire 3.5s reveal duration — must stay on Start
        advanceUntilIdle()
        assertEquals(GameState.Start, viewModel.uiState.value.gameState)
        assertEquals(0, viewModel.uiState.value.score)
        assertTrue(viewModel.uiState.value.gameHistory.isEmpty())
    }

    @Test
    fun testCodexReturnsToSummaryWhenOpenedFromSummary() = runTest(testDispatcher) {
        val viewModel = TarotGameViewModel(repository = repository)
        viewModel.onEvent(TarotUiEvent.StartGame(Difficulty.EASY))

        repeat(5) {
            viewModel.onEvent(TarotUiEvent.ReadyToSelect)
            val target = requireNotNull(viewModel.uiState.value.targetCard)
            viewModel.onEvent(TarotUiEvent.MakeGuess(target))
            advanceUntilIdle()
            assertTrue(viewModel.uiState.value.gameState is GameState.RoundResult)
            viewModel.onEvent(TarotUiEvent.AdvanceRound)
        }

        assertEquals(GameState.Summary, viewModel.uiState.value.gameState)
        assertEquals(5, viewModel.uiState.value.score)

        // Open Codex from Summary and close it — must return to Summary with score intact
        viewModel.onEvent(TarotUiEvent.OpenCodex)
        assertEquals(GameState.Codex, viewModel.uiState.value.gameState)

        viewModel.onEvent(TarotUiEvent.CloseCodex)
        assertEquals(GameState.Summary, viewModel.uiState.value.gameState)
        assertEquals(5, viewModel.uiState.value.score)
        assertEquals(5, viewModel.uiState.value.gameHistory.size)
    }

    @Test
    fun testCodexReturnsToStartWhenOpenedFromStart() = runTest(testDispatcher) {
        val viewModel = TarotGameViewModel(repository = repository)
        viewModel.onEvent(TarotUiEvent.OpenCodex)
        assertEquals(GameState.Codex, viewModel.uiState.value.gameState)

        viewModel.onEvent(TarotUiEvent.CloseCodex)
        assertEquals(GameState.Start, viewModel.uiState.value.gameState)
    }
}
