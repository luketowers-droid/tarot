package com.elseatarot.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.elseatarot.app.ui.components.MysticalBackground
import com.elseatarot.app.ui.components.OccultButton
import com.elseatarot.app.ui.components.OccultGlassCard
import com.elseatarot.app.ui.theme.*
import com.elseatarot.app.ui.viewmodel.TarotUiEvent
import com.elseatarot.app.ui.viewmodel.TarotUiState

@Composable
fun EndSummaryScreen(
    state: TarotUiState,
    onEvent: (TarotUiEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    val rank = state.psychicRank

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 20.dp, vertical = 28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Completion Header
        Text(
            text = "THE READING IS COMPLETE",
            color = MysticGold,
            fontSize = 22.sp,
            fontFamily = SerifFontFamily,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Psychic Rank & Score Glass Card
        OccultGlassCard(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = rank.icon,
                fontSize = 38.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = rank.title,
                color = MysticEmber,
                fontSize = 20.sp,
                fontFamily = SerifFontFamily,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Text(
                text = rank.stars,
                color = MysticGold,
                fontSize = 16.sp,
                letterSpacing = 2.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Score Banner
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(MysticBrown)
                    .border(1.dp, MysticGold.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                    .padding(horizontal = 20.dp, vertical = 6.dp)
            ) {
                Text(
                    text = "Spiritual Resonance: ${state.score} / ${state.maxRounds}",
                    color = MysticGold,
                    fontSize = 15.sp,
                    fontFamily = SerifFontFamily,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = rank.description,
                color = MysticParchmentMuted,
                fontSize = 13.sp,
                fontFamily = SerifFontFamily,
                textAlign = TextAlign.Center,
                lineHeight = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Readings Journal Log Glass Card
        OccultGlassCard(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "YOUR READINGS JOURNAL",
                color = MysticGold,
                fontSize = 14.sp,
                fontFamily = SerifFontFamily,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.2.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                state.gameHistory.forEach { item ->
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(
                                if (item.isCorrect) MysticBrown.copy(alpha = 0.8f)
                                else Color(0xFF241010).copy(alpha = 0.8f)
                            )
                            .border(
                                width = 1.dp,
                                color = if (item.isCorrect) CorrectGlowGold.copy(alpha = 0.6f)
                                else WrongGlowCrimson.copy(alpha = 0.6f),
                                shape = RoundedCornerShape(8.dp)
                            )
                            .padding(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    text = if (item.isCorrect) "✨" else "🌑",
                                    fontSize = 16.sp
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Column {
                                    Text(
                                        text = "Round ${item.round}",
                                        color = MysticGold,
                                        fontSize = 12.sp,
                                        fontFamily = SerifFontFamily,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = if (item.isCorrect) {
                                            "Sensed: ${item.actualCard.name}"
                                        } else {
                                            "Guessed: ${item.guessedCard.name}\nActual: ${item.actualCard.name}"
                                        },
                                        color = MysticParchment,
                                        fontSize = 12.sp,
                                        fontFamily = SerifFontFamily,
                                        lineHeight = 15.sp
                                    )
                                }
                            }

                            // Thumbnail of Actual Target Card
                            Box(
                                modifier = Modifier
                                    .width(36.dp)
                                    .aspectRatio(0.58f)
                                    .clip(RoundedCornerShape(4.dp))
                                    .border(0.8.dp, MysticGold.copy(alpha = 0.5f), RoundedCornerShape(4.dp))
                            ) {
                                Image(
                                    painter = painterResource(id = item.actualCard.getDrawableRes(state.deckType)),
                                    contentDescription = item.actualCard.name,
                                    modifier = Modifier.fillMaxSize(),
                                    contentScale = ContentScale.Crop
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Action Buttons
        OccultButton(
            text = "TEST AGAIN",
            onClick = { onEvent(TarotUiEvent.RestartGame) },
            modifier = Modifier.fillMaxWidth(),
            height = 50.dp,
            fontSize = 16.sp,
            isActive = true
        )

        Spacer(modifier = Modifier.height(10.dp))

        OccultButton(
            text = "CONSULT TAROT CODEX",
            onClick = { onEvent(TarotUiEvent.OpenCodex) },
            modifier = Modifier.fillMaxWidth(),
            height = 46.dp,
            fontSize = 14.sp
        )
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true, backgroundColor = 0xFF0D0805)
@Composable
private fun EndSummaryScreenPreview() {
    val cards = com.elseatarot.app.data.TarotCardDefinitions.ALL_CARDS
    val history = listOf(
        com.elseatarot.app.domain.model.GameHistoryItem(1, cards[0], cards[0], true),
        com.elseatarot.app.domain.model.GameHistoryItem(2, cards[1], cards[2], false),
        com.elseatarot.app.domain.model.GameHistoryItem(3, cards[3], cards[3], true),
        com.elseatarot.app.domain.model.GameHistoryItem(4, cards[4], cards[4], true),
        com.elseatarot.app.domain.model.GameHistoryItem(5, cards[5], cards[6], false)
    )
    ElseaTarotTheme {
        MysticalBackground {
            EndSummaryScreen(
                state = TarotUiState(
                    score = 3,
                    gameHistory = history
                ),
                onEvent = {}
            )
        }
    }
}

