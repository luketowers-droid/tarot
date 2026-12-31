package com.elseatarot.app.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.elseatarot.app.domain.model.GameState
import com.elseatarot.app.ui.components.MysticalBackground
import com.elseatarot.app.ui.components.OccultButton
import com.elseatarot.app.ui.components.OccultGlassCard
import com.elseatarot.app.ui.components.TarotCardView
import com.elseatarot.app.ui.theme.*
import com.elseatarot.app.ui.viewmodel.TarotUiEvent
import com.elseatarot.app.ui.viewmodel.TarotUiState
import kotlinx.coroutines.delay

@Composable
fun ResultScreen(
    state: TarotUiState,
    resultState: GameState.RoundResult,
    onEvent: (TarotUiEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    var showButton by remember { mutableStateOf(false) }

    LaunchedEffect(resultState) {
        showButton = false
        delay(600)
        showButton = true
    }

    val isCorrect = resultState.isCorrect
    val targetCard = resultState.targetCard

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 20.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Result Status Pill
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(20.dp))
                .background(if (isCorrect) MysticBrown else Color(0xFF2A0D0D))
                .border(
                    width = 1.5.dp,
                    color = if (isCorrect) CorrectGlowGold else WrongGlowCrimson,
                    shape = RoundedCornerShape(20.dp)
                )
                .padding(horizontal = 20.dp, vertical = 8.dp)
        ) {
            Text(
                text = if (isCorrect) "✨ VEIL PIERCED ✨" else "🌑 VISION CLOUDED 🌑",
                color = if (isCorrect) CorrectGlowGold else Color(0xFFFF8A80),
                fontSize = 14.sp,
                fontFamily = SerifFontFamily,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Center Target Card
        TarotCardView(
            card = targetCard,
            deckType = state.deckType,
            isFaceUp = true,
            isSelected = true,
            isCorrect = isCorrect,
            modifier = Modifier.width(200.dp),
            cornerRadius = 12.dp
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Result Details Glass Card
        OccultGlassCard(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = if (isCorrect) {
                    "The veil lifts. You sensed ${targetCard.name}."
                } else {
                    "Shadows clouded your vision. It was ${targetCard.name}."
                },
                color = if (isCorrect) MysticGold else MysticParchment,
                fontSize = 17.sp,
                fontFamily = SerifFontFamily,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                lineHeight = 24.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Esoteric Archetype & Details
            Text(
                text = targetCard.archetypeKeywords,
                color = MysticEmberBright,
                fontSize = 12.sp,
                fontFamily = SerifFontFamily,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = targetCard.esotericMeaning,
                color = MysticParchmentMuted,
                fontSize = 12.sp,
                fontFamily = SerifFontFamily,
                textAlign = TextAlign.Center,
                lineHeight = 17.sp
            )

            Spacer(modifier = Modifier.height(20.dp))

            AnimatedVisibility(
                visible = showButton,
                enter = fadeIn(tween(400)) + slideInVertically(tween(400)) { it / 2 }
            ) {
                OccultButton(
                    text = if (state.currentRound < state.maxRounds) "CONTINUE READING" else "VIEW FINAL READING",
                    onClick = { onEvent(TarotUiEvent.AdvanceRound) },
                    modifier = Modifier.fillMaxWidth(),
                    height = 50.dp,
                    fontSize = 15.sp,
                    isActive = true
                )
            }
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true, backgroundColor = 0xFF0D0805)
@Composable
private fun ResultScreenPreview() {
    val card = com.elseatarot.app.data.TarotCardDefinitions.ALL_CARDS.first()
    ElseaTarotTheme {
        MysticalBackground {
            ResultScreen(
                state = TarotUiState(),
                resultState = GameState.RoundResult(
                    round = 1,
                    guessedCard = card,
                    targetCard = card,
                    isCorrect = true
                ),
                onEvent = {}
            )
        }
    }
}

