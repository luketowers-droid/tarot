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
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.elseatarot.app.ui.components.EtherealMaskCard
import com.elseatarot.app.ui.components.MaskAnimationState
import com.elseatarot.app.ui.components.MysticalBackground
import com.elseatarot.app.ui.components.OccultButton
import com.elseatarot.app.ui.components.OccultGlassCard
import com.elseatarot.app.ui.theme.*
import com.elseatarot.app.ui.viewmodel.TarotUiEvent
import com.elseatarot.app.ui.viewmodel.TarotUiState

@Composable
fun ScryingScreen(
    state: TarotUiState,
    onEvent: (TarotUiEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    // Breathing aura glow behind mystery card
    val infiniteTransition = rememberInfiniteTransition(label = "ScryingAura")
    val auraRadius by infiniteTransition.animateFloat(
        initialValue = 18f,
        targetValue = 40f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "AuraBreathing"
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
            // Round Indicator Banner
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(MysticBrown.copy(alpha = 0.9f))
                    .border(1.dp, MysticGold.copy(alpha = 0.6f), RoundedCornerShape(20.dp))
                    .padding(horizontal = 24.dp, vertical = 8.dp)
            ) {
                Text(
                    text = "ROUND ${state.currentRound} OF ${state.maxRounds}",
                    color = MysticGold,
                    fontSize = 15.sp,
                    fontFamily = SerifFontFamily,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )
            }

            // Mystery Card in Center
            Box(
                modifier = Modifier
                    .padding(vertical = 16.dp)
                    .drawBehind {
                        drawIntoCanvas { canvas ->
                            val paint = Paint().asFrameworkPaint().apply {
                                color = android.graphics.Color.TRANSPARENT
                                setShadowLayer(
                                    auraRadius,
                                    0f,
                                    0f,
                                    MysticEmber.copy(alpha = 0.7f).toArgb()
                                )
                            }
                            canvas.nativeCanvas.drawCircle(
                                size.width / 2f,
                                size.height / 2f,
                                size.width / 2.2f,
                                paint
                            )
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                EtherealMaskCard(
                    targetCard = state.targetCard,
                    deckType = state.deckType,
                    animationState = MaskAnimationState.IDLE,
                    cardWidth = 210.dp
                )
            }

            // Guidance & Ready Action
            OccultGlassCard(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "SCRYING THE ETHEREAL VEIL",
                    color = MysticGold,
                    fontSize = 16.sp,
                    fontFamily = SerifFontFamily,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Clear your thoughts and tune your senses into the hidden card above. When your intuition awakens, step forward.",
                    color = MysticParchmentMuted,
                    fontSize = 13.sp,
                    fontFamily = SerifFontFamily,
                    textAlign = TextAlign.Center,
                    lineHeight = 19.sp
                )

                Spacer(modifier = Modifier.height(18.dp))

                OccultButton(
                    text = "I'M READY TO SELECT",
                    onClick = { onEvent(TarotUiEvent.ReadyToSelect) },
                    modifier = Modifier.fillMaxWidth(),
                    height = 50.dp,
                    fontSize = 16.sp,
                    isActive = true
                )
            }
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true, backgroundColor = 0xFF0D0805)
@Composable
private fun ScryingScreenPreview() {
    ElseaTarotTheme {
        MysticalBackground {
            ScryingScreen(
                state = TarotUiState(
                    targetCard = com.elseatarot.app.data.TarotCardDefinitions.ALL_CARDS.first()
                ),
                onEvent = {}
            )
        }
    }
}

