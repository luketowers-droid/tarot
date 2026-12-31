package com.elseatarot.app.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.elseatarot.app.ui.components.EtherealMaskCard
import com.elseatarot.app.ui.components.OccultGlassCard
import com.elseatarot.app.ui.theme.*
import com.elseatarot.app.ui.viewmodel.TarotUiState

@Composable
fun RevealingScreen(
    state: TarotUiState,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "VeilPulsing")
    val textAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "PulsingText"
    )

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val scrollState = rememberScrollState()
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = maxHeight)
                .verticalScroll(scrollState)
                .padding(horizontal = 20.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top Veil Header
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(MysticBrown.copy(alpha = 0.9f))
                    .border(1.dp, MysticEmber.copy(alpha = 0.8f), RoundedCornerShape(20.dp))
                    .padding(horizontal = 24.dp, vertical = 8.dp)
            ) {
                Text(
                    text = "ROUND ${state.currentRound} OF ${state.maxRounds}",
                    color = MysticGold,
                    fontSize = 14.sp,
                    fontFamily = SerifFontFamily,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )
            }

            // Center Animated Mask Card
            Box(
                modifier = Modifier.padding(vertical = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                EtherealMaskCard(
                    targetCard = state.targetCard,
                    deckType = state.deckType,
                    animationState = state.maskAnimationState,
                    cardWidth = 220.dp
                )
            }

            // Pulsing Piercing the Veil Notice
            OccultGlassCard(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Piercing the veil...",
                    color = MysticGold.copy(alpha = textAlpha),
                    fontSize = 18.sp,
                    fontFamily = SerifFontFamily,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "The cosmic ether shifts to reveal the hidden truth",
                    color = MysticParchmentMuted,
                    fontSize = 12.sp,
                    fontFamily = SerifFontFamily,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
