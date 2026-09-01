package com.elseatarot.app.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.elseatarot.app.ui.theme.*

@Composable
fun OccultButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isActive: Boolean = false,
    fontSize: TextUnit = 16.sp,
    height: Dp = 50.dp,
    icon: (@Composable () -> Unit)? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.95f else 1.0f,
        animationSpec = tween(120),
        label = "ButtonPressScale"
    )

    val backgroundColor by animateColorAsState(
        targetValue = when {
            !enabled -> Color(0xFF1E140F).copy(alpha = 0.5f)
            isActive -> MysticEmber.copy(alpha = 0.85f)
            isPressed -> MysticEmber.copy(alpha = 0.95f)
            else -> MysticBrown.copy(alpha = 0.9f)
        },
        animationSpec = tween(150),
        label = "ButtonBgColor"
    )

    val textColor by animateColorAsState(
        targetValue = when {
            !enabled -> MysticParchmentMuted.copy(alpha = 0.4f)
            isActive -> Color(0xFF1A0E05)
            isPressed -> Color(0xFF1A0E05)
            else -> MysticParchment
        },
        animationSpec = tween(150),
        label = "ButtonTextColor"
    )

    val borderColor by animateColorAsState(
        targetValue = when {
            !enabled -> MysticBorderBrown.copy(alpha = 0.3f)
            isActive -> MysticGold
            isPressed -> MysticGold
            else -> MysticBorderAccent
        },
        animationSpec = tween(150),
        label = "ButtonBorderColor"
    )

    Box(
        modifier = modifier
            .scale(scale)
            .height(height)
            .shadow(
                elevation = if (isActive || isPressed) 10.dp else 4.dp,
                shape = RoundedCornerShape(10.dp),
                ambientColor = MysticEmber.copy(alpha = 0.5f),
                spotColor = MysticGold.copy(alpha = 0.6f)
            )
            .clip(RoundedCornerShape(10.dp))
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        backgroundColor,
                        backgroundColor.copy(alpha = 0.75f)
                    )
                )
            )
            .border(
                width = if (isActive) 2.dp else 1.2.dp,
                color = borderColor,
                shape = RoundedCornerShape(10.dp)
            )
            .clickable(
                enabled = enabled,
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = 18.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (icon != null) {
                icon()
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(
                text = text,
                color = textColor,
                fontSize = fontSize,
                fontFamily = SerifFontFamily,
                fontWeight = if (isActive) FontWeight.Bold else FontWeight.SemiBold,
                textAlign = TextAlign.Center,
                letterSpacing = 0.8.sp
            )
        }
    }
}
