package com.elseatarot.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeMute
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Vibration
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.elseatarot.app.domain.model.Difficulty
import com.elseatarot.app.domain.model.TarotDeckType
import com.elseatarot.app.ui.components.MysticalBackground
import com.elseatarot.app.ui.components.OccultButton
import com.elseatarot.app.ui.components.OccultGlassCard
import com.elseatarot.app.ui.theme.*
import com.elseatarot.app.ui.viewmodel.TarotUiEvent
import com.elseatarot.app.ui.viewmodel.TarotUiState

@Composable
fun StartScreen(
    state: TarotUiState,
    onEvent: (TarotUiEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(horizontal = 18.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Top Bar Settings & Codex Button
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { onEvent(TarotUiEvent.OpenCodex) },
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(MysticBrown.copy(alpha = 0.8f))
                    .border(1.dp, MysticBorderAccent, RoundedCornerShape(8.dp))
            ) {
                Icon(
                    imageVector = Icons.Default.AutoStories,
                    contentDescription = "Tarot Codex",
                    tint = MysticGold
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                IconButton(
                    onClick = { onEvent(TarotUiEvent.ToggleHaptics) },
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(MysticBrown.copy(alpha = 0.8f))
                        .border(
                            1.dp,
                            if (state.isHapticsEnabled) MysticEmber else MysticBorderBrown,
                            RoundedCornerShape(8.dp)
                        )
                ) {
                    Icon(
                        imageVector = Icons.Default.Vibration,
                        contentDescription = "Toggle Haptics",
                        tint = if (state.isHapticsEnabled) MysticGold else MysticParchmentMuted
                    )
                }

                IconButton(
                    onClick = { onEvent(TarotUiEvent.ToggleSound) },
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(MysticBrown.copy(alpha = 0.8f))
                        .border(
                            1.dp,
                            if (state.isSoundEnabled) MysticEmber else MysticBorderBrown,
                            RoundedCornerShape(8.dp)
                        )
                ) {
                    Icon(
                        imageVector = if (state.isSoundEnabled) Icons.AutoMirrored.Filled.VolumeUp else Icons.AutoMirrored.Filled.VolumeMute,
                        contentDescription = "Toggle Audio",
                        tint = if (state.isSoundEnabled) MysticGold else MysticParchmentMuted
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Hero Card Glass Container
        OccultGlassCard(
            modifier = Modifier.fillMaxWidth()
        ) {
            // Cursive / Calligraphic Author Tag
            Text(
                text = "Elsea Lake's",
                color = MysticParchment,
                fontSize = 38.sp,
                fontFamily = FontFamily.Cursive,
                fontStyle = FontStyle.Italic,
                textAlign = TextAlign.Center,
                lineHeight = 38.sp
            )

            Spacer(modifier = Modifier.height(2.dp))

            // Main Title
            Text(
                text = "PSYCHIC TAROT TEST",
                color = MysticEmber,
                fontSize = 22.sp,
                fontFamily = SerifFontFamily,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.8.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Welcome, Seeker. The veil is thin today. Let us test your connection to the energies beyond.",
                color = MysticParchmentMuted,
                fontSize = 13.sp,
                fontFamily = SerifFontFamily,
                textAlign = TextAlign.Center,
                lineHeight = 19.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Deck Selector (Classic vs Enhanced)
            Text(
                text = "SELECT YOUR TAROT DECK",
                color = MysticGold,
                fontSize = 12.sp,
                fontFamily = SerifFontFamily,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 1.2.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                TarotDeckType.entries.forEach { deck ->
                    val isSelected = state.deckType == deck
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (isSelected) MysticEmber.copy(alpha = 0.85f) else MysticBrown)
                            .border(
                                width = if (isSelected) 2.dp else 1.dp,
                                color = if (isSelected) MysticGold else MysticBorderBrown,
                                shape = RoundedCornerShape(10.dp)
                            )
                            .clickable { onEvent(TarotUiEvent.SelectDeck(deck)) }
                            .padding(vertical = 10.dp, horizontal = 8.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = deck.title,
                                color = if (isSelected) Color(0xFF1A0E05) else MysticParchment,
                                fontSize = 14.sp,
                                fontFamily = SerifFontFamily,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Deck Back Live Preview & Subtitle
            Box(
                modifier = Modifier
                    .width(70.dp)
                    .aspectRatio(0.58f)
                    .shadow(8.dp, RoundedCornerShape(6.dp))
                    .clip(RoundedCornerShape(6.dp))
                    .border(1.dp, MysticGold.copy(alpha = 0.6f), RoundedCornerShape(6.dp))
            ) {
                Image(
                    painter = painterResource(id = state.deckType.backDrawableRes),
                    contentDescription = state.deckType.title,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = state.deckType.subtitle,
                color = MysticParchmentMuted,
                fontSize = 11.sp,
                fontFamily = SerifFontFamily,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Difficulty Options
            Text(
                text = "CHOOSE SCRYING DIFFICULTY",
                color = MysticGold,
                fontSize = 12.sp,
                fontFamily = SerifFontFamily,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 1.2.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Difficulty.entries.forEach { diff ->
                    val isCurrent = state.difficulty == diff
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(
                                Brush.horizontalGradient(
                                    colors = if (isCurrent) {
                                        listOf(MysticBrownLight, MysticBrown)
                                    } else {
                                        listOf(MysticBrown.copy(alpha = 0.6f), DeepVelvetBrown)
                                    }
                                )
                            )
                            .border(
                                width = if (isCurrent) 1.8.dp else 1.dp,
                                color = if (isCurrent) MysticGold else MysticBorderBrown,
                                shape = RoundedCornerShape(10.dp)
                            )
                            .clickable { onEvent(TarotUiEvent.SelectDifficulty(diff)) }
                            .padding(horizontal = 12.dp, vertical = 10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = diff.title,
                                    color = if (isCurrent) MysticGold else MysticParchment,
                                    fontSize = 15.sp,
                                    fontFamily = SerifFontFamily,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = diff.description,
                                    color = MysticParchmentMuted,
                                    fontSize = 11.sp,
                                    fontFamily = SerifFontFamily,
                                    lineHeight = 15.sp
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(if (isCurrent) MysticEmber else MysticBrown)
                                    .border(1.dp, MysticBorderAccent, RoundedCornerShape(6.dp))
                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = diff.badge,
                                    color = if (isCurrent) Color(0xFF1A0E05) else MysticParchment,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = SerifFontFamily
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Start Game CTA Button
            OccultButton(
                text = "COMMENCE DIVINATION",
                onClick = { onEvent(TarotUiEvent.StartGame(state.difficulty)) },
                modifier = Modifier.fillMaxWidth(),
                height = 50.dp,
                fontSize = 16.sp,
                isActive = true
            )
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true, backgroundColor = 0xFF0D0805)
@Composable
private fun StartScreenPreview() {
    ElseaTarotTheme {
        MysticalBackground {
            StartScreen(
                state = TarotUiState(),
                onEvent = {}
            )
        }
    }
}

