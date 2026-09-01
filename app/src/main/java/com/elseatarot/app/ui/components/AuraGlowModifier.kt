package com.elseatarot.app.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.elseatarot.app.ui.theme.CorrectGlowGold
import com.elseatarot.app.ui.theme.MysticEmber
import com.elseatarot.app.ui.theme.WrongGlowCrimson

fun Modifier.auraGlow(
    isCorrect: Boolean?,
    isSelected: Boolean,
    cornerRadius: Dp = 8.dp
): Modifier = composed {
    if (!isSelected || isCorrect == null) {
        return@composed this
    }

    val infiniteTransition = rememberInfiniteTransition(label = "AuraPulse")
    val glowSpread by infiniteTransition.animateFloat(
        initialValue = 12f,
        targetValue = 28f,
        animationSpec = infiniteRepeatable(
            animation = tween(600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "GlowSpread"
    )

    val targetScale = if (isCorrect) 1.08f else 0.96f
    val animatedScale by animateFloatAsState(
        targetValue = targetScale,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "AuraScale"
    )

    val auraColor = if (isCorrect) CorrectGlowGold else WrongGlowCrimson

    this
        .scale(animatedScale)
        .drawBehind {
            drawIntoCanvas { canvas ->
                val paint = Paint().asFrameworkPaint().apply {
                    color = android.graphics.Color.TRANSPARENT
                    setShadowLayer(
                        glowSpread,
                        0f,
                        0f,
                        auraColor.copy(alpha = 0.9f).toArgb()
                    )
                }
                canvas.nativeCanvas.drawRoundRect(
                    0f,
                    0f,
                    size.width,
                    size.height,
                    cornerRadius.toPx(),
                    cornerRadius.toPx(),
                    paint
                )
            }
        }
        .border(
            width = 2.5.dp,
            color = auraColor,
            shape = RoundedCornerShape(cornerRadius)
        )
}
