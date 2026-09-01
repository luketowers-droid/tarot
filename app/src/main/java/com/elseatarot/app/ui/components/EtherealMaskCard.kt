package com.elseatarot.app.ui.components

import android.graphics.RenderEffect
import android.graphics.Shader
import android.os.Build
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.elseatarot.app.domain.model.TarotCard
import com.elseatarot.app.domain.model.TarotDeckType
import com.elseatarot.app.ui.theme.*

enum class MaskAnimationState {
    IDLE,
    WOBBLE,
    DISSOLVE,
    REVEALED
}

@Composable
fun EtherealMaskCard(
    targetCard: TarotCard?,
    deckType: TarotDeckType,
    animationState: MaskAnimationState,
    modifier: Modifier = Modifier,
    cardWidth: Dp = 190.dp,
    cornerRadius: Dp = 12.dp
) {
    // 1. Wobble Rotation Animation
    val wobbleTransition = rememberInfiniteTransition(label = "CardWobble")
    val wobbleRotation by wobbleTransition.animateFloat(
        initialValue = -4.5f,
        targetValue = 4.5f,
        animationSpec = infiniteRepeatable(
            animation = tween(180, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "WobbleRotation"
    )

    // 2. Smoke Dissolve Animations
    val dissolveProgress = remember { Animatable(0f) }

    LaunchedEffect(animationState) {
        when (animationState) {
            MaskAnimationState.IDLE, MaskAnimationState.WOBBLE -> {
                dissolveProgress.snapTo(0f)
            }
            MaskAnimationState.DISSOLVE -> {
                dissolveProgress.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(
                        durationMillis = 2000,
                        easing = FastOutSlowInEasing
                    )
                )
            }
            MaskAnimationState.REVEALED -> {
                dissolveProgress.snapTo(1f)
            }
        }
    }

    val progress = dissolveProgress.value
    val maskAlpha = (1f - progress).coerceIn(0f, 1f)
    val maskScale = 1f + (progress * 0.25f)
    val maskTranslateY = -progress * 45f // Dp equivalent
    val blurRadius = progress * 32f

    val currentRotation = if (animationState == MaskAnimationState.WOBBLE) wobbleRotation else 0f

    Box(
        modifier = modifier
            .width(cardWidth)
            .aspectRatio(0.58f),
        contentAlignment = Alignment.Center
    ) {
        // Target Card (Lying beneath the veil)
        if (targetCard != null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .shadow(
                        elevation = 12.dp,
                        shape = RoundedCornerShape(cornerRadius),
                        ambientColor = Color.Black,
                        spotColor = MysticGold
                    )
                    .clip(RoundedCornerShape(cornerRadius))
                    .background(MysticBrown)
                    .border(
                        width = 1.5.dp,
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                MysticGold.copy(alpha = 0.8f),
                                MysticBorderBrown
                            )
                        ),
                        shape = RoundedCornerShape(cornerRadius)
                    )
            ) {
                Image(
                    painter = painterResource(id = targetCard.getDrawableRes(deckType)),
                    contentDescription = targetCard.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
        }

        // Deck Back Veil Mask (Floating and Dissolving with Ethereal Smoke)
        if (maskAlpha > 0.01f) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        rotationZ = currentRotation
                        scaleX = maskScale
                        scaleY = maskScale
                        translationY = maskTranslateY * density
                        alpha = maskAlpha

                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && blurRadius > 0.5f) {
                            renderEffect = RenderEffect.createBlurEffect(
                                blurRadius,
                                blurRadius,
                                Shader.TileMode.CLAMP
                            ).asComposeRenderEffect()
                        }
                    }
                    .shadow(
                        elevation = 16.dp,
                        shape = RoundedCornerShape(cornerRadius),
                        ambientColor = Color.Black,
                        spotColor = MysticEmber
                    )
                    .clip(RoundedCornerShape(cornerRadius))
                    .background(MysticBrown)
                    .border(
                        width = 1.5.dp,
                        color = MysticBorderAccent.copy(alpha = maskAlpha),
                        shape = RoundedCornerShape(cornerRadius)
                    )
            ) {
                Image(
                    painter = painterResource(id = deckType.backDrawableRes),
                    contentDescription = "Veil Mask",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
        }
    }
}
