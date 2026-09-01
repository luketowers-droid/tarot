package com.elseatarot.app.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.elseatarot.app.data.TarotCardDefinitions
import com.elseatarot.app.domain.model.TarotCard
import com.elseatarot.app.domain.model.TarotDeckType
import com.elseatarot.app.ui.components.OccultButton
import com.elseatarot.app.ui.components.OccultGlassCard
import com.elseatarot.app.ui.components.TarotCardView
import com.elseatarot.app.ui.theme.*
import com.elseatarot.app.ui.viewmodel.TarotUiEvent
import com.elseatarot.app.ui.viewmodel.TarotUiState

@Composable
fun CodexScreen(
    state: TarotUiState,
    onEvent: (TarotUiEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    val allCards = remember { TarotCardDefinitions.ALL_CARDS }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Top Navigation Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { onEvent(TarotUiEvent.CloseCodex) },
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(MysticBrown)
                    .border(1.dp, MysticBorderAccent, RoundedCornerShape(8.dp))
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = MysticGold
                )
            }

            Text(
                text = "MAJOR ARCANA CODEX",
                color = MysticGold,
                fontSize = 16.sp,
                fontFamily = SerifFontFamily,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.2.sp
            )

            Spacer(modifier = Modifier.width(48.dp)) // Visual balance
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Grid of all 22 Major Arcana cards
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentPadding = PaddingValues(vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = allCards,
                key = { it.id }
            ) { card ->
                TarotCardView(
                    card = card,
                    deckType = state.deckType,
                    isFaceUp = true,
                    showLabel = true,
                    onClick = { onEvent(TarotUiEvent.InspectCodexCard(card)) }
                )
            }
        }
    }

    // Card Detail Inspection Dialog
    state.inspectedCardForCodex?.let { inspectedCard ->
        CardDetailDialog(
            card = inspectedCard,
            deckType = state.deckType,
            onDismiss = { onEvent(TarotUiEvent.InspectCodexCard(null)) }
        )
    }
}

@Composable
private fun CardDetailDialog(
    card: TarotCard,
    deckType: TarotDeckType,
    onDismiss: () -> Unit
) {
    var previewDeckType by remember { mutableStateOf(deckType) }
    val scrollState = rememberScrollState()

    Dialog(onDismissRequest = onDismiss) {
        OccultGlassCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp)
                .verticalScroll(scrollState),
            cornerRadius = 16.dp
        ) {
            // Close Button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                IconButton(onClick = onDismiss) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Close",
                        tint = MysticParchment
                    )
                }
            }

            // Card Numeral & Title
            Text(
                text = "Arcana ${card.numeral}",
                color = MysticEmberBright,
                fontSize = 13.sp,
                fontFamily = SerifFontFamily,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp
            )

            Text(
                text = card.name,
                color = MysticGold,
                fontSize = 22.sp,
                fontFamily = SerifFontFamily,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Card Image
            Box(
                modifier = Modifier
                    .width(160.dp)
                    .aspectRatio(0.58f)
                    .shadow(12.dp, RoundedCornerShape(8.dp))
                    .clip(RoundedCornerShape(8.dp))
                    .border(1.5.dp, MysticGold, RoundedCornerShape(8.dp))
            ) {
                Image(
                    painter = painterResource(id = card.getDrawableRes(previewDeckType)),
                    contentDescription = card.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Deck Style Toggle in Dialog
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TarotDeckType.entries.forEach { deck ->
                    val isSelected = previewDeckType == deck
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(if (isSelected) MysticEmber else MysticBrown)
                            .border(1.dp, if (isSelected) MysticGold else MysticBorderBrown, RoundedCornerShape(6.dp))
                            .clickable { previewDeckType = deck }
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = deck.title,
                            color = if (isSelected) Color(0xFF1A0E05) else MysticParchment,
                            fontSize = 11.sp,
                            fontFamily = SerifFontFamily,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Association
            Text(
                text = "COSMIC ALIGNMENT: ${card.association}",
                color = MysticParchment,
                fontSize = 12.sp,
                fontFamily = SerifFontFamily,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 1.sp
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Keywords
            Text(
                text = card.archetypeKeywords,
                color = MysticEmberBright,
                fontSize = 13.sp,
                fontFamily = SerifFontFamily,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Meaning Lore
            Text(
                text = card.esotericMeaning,
                color = MysticParchmentMuted,
                fontSize = 13.sp,
                fontFamily = SerifFontFamily,
                textAlign = TextAlign.Center,
                lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            OccultButton(
                text = "CLOSE CODEX",
                onClick = onDismiss,
                modifier = Modifier.fillMaxWidth(),
                height = 44.dp,
                fontSize = 14.sp
            )
        }
    }
}
