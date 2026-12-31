package com.elseatarot.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.elseatarot.app.domain.model.Difficulty
import com.elseatarot.app.ui.components.MysticalBackground
import com.elseatarot.app.ui.components.OccultGlassCard
import com.elseatarot.app.ui.components.TarotCardView
import com.elseatarot.app.ui.theme.*
import com.elseatarot.app.ui.viewmodel.TarotUiEvent
import com.elseatarot.app.ui.viewmodel.TarotUiState

@Composable
fun SelectionScreen(
    state: TarotUiState,
    onEvent: (TarotUiEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    val columns = when (state.difficulty) {
        Difficulty.EASY -> 2
        Difficulty.MEDIUM -> 3
        Difficulty.HARD -> 3
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Round & Instructions Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(MysticBrown.copy(alpha = 0.9f))
                    .border(1.dp, MysticBorderBrown, RoundedCornerShape(16.dp))
                    .padding(horizontal = 14.dp, vertical = 6.dp)
            ) {
                Text(
                    text = "Round ${state.currentRound}/${state.maxRounds}",
                    color = MysticGold,
                    fontSize = 13.sp,
                    fontFamily = SerifFontFamily,
                    fontWeight = FontWeight.Bold
                )
            }

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(MysticBrown.copy(alpha = 0.9f))
                    .border(1.dp, MysticBorderBrown, RoundedCornerShape(16.dp))
                    .padding(horizontal = 14.dp, vertical = 6.dp)
            ) {
                Text(
                    text = "Score: ${state.score}",
                    color = MysticParchment,
                    fontSize = 13.sp,
                    fontFamily = SerifFontFamily,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Instructional Banner
        OccultGlassCard(
            modifier = Modifier.fillMaxWidth(),
            cornerRadius = 14.dp
        ) {
            Text(
                text = "FOCUS YOUR MIND",
                color = MysticEmber,
                fontSize = 16.sp,
                fontFamily = SerifFontFamily,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.2.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Touch the card that resonates with the hidden mystery",
                color = MysticParchmentMuted,
                fontSize = 12.sp,
                fontFamily = SerifFontFamily,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Grid of Candidate Cards
        LazyVerticalGrid(
            columns = GridCells.Fixed(columns),
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentPadding = PaddingValues(vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = state.candidateCards,
                key = { it.id }
            ) { card ->
                val isThisCardSelected = state.selectedCard?.id == card.id
                val canClick = state.selectedCard == null

                TarotCardView(
                    card = card,
                    deckType = state.deckType,
                    isFaceUp = true,
                    isSelected = isThisCardSelected,
                    isCorrect = if (isThisCardSelected) state.isSelectionCorrect else null,
                    showLabel = state.difficulty != Difficulty.HARD,
                    onClick = if (canClick) {
                        { onEvent(TarotUiEvent.MakeGuess(card)) }
                    } else null
                )
            }
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true, backgroundColor = 0xFF0D0805)
@Composable
private fun SelectionScreenPreview() {
    val sampleCards = com.elseatarot.app.data.TarotCardDefinitions.ALL_CARDS.take(5)
    ElseaTarotTheme {
        MysticalBackground {
            SelectionScreen(
                state = TarotUiState(
                    candidateCards = sampleCards
                ),
                onEvent = {}
            )
        }
    }
}

