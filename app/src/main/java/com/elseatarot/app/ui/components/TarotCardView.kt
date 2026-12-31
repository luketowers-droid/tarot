package com.elseatarot.app.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.elseatarot.app.domain.model.TarotCard
import com.elseatarot.app.domain.model.TarotDeckType
import com.elseatarot.app.ui.theme.*

@Composable
fun TarotCardView(
    card: TarotCard,
    deckType: TarotDeckType,
    modifier: Modifier = Modifier,
    isFaceUp: Boolean = true,
    isSelected: Boolean = false,
    isCorrect: Boolean? = null,
    showLabel: Boolean = false,
    cornerRadius: Dp = 8.dp,
    elevation: Dp = 6.dp,
    onClick: (() -> Unit)? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val pressScale by animateFloatAsState(
        targetValue = if (isPressed && onClick != null) 0.94f else 1.0f,
        animationSpec = tween(100),
        label = "CardPressScale"
    )

    val imageRes = if (isFaceUp) {
        card.getDrawableRes(deckType)
    } else {
        deckType.backDrawableRes
    }

    Column(
        modifier = modifier.scale(pressScale),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(0.58f)
                .auraGlow(
                    isCorrect = isCorrect,
                    isSelected = isSelected,
                    cornerRadius = cornerRadius
                )
                .shadow(
                    elevation = if (isSelected) 14.dp else elevation,
                    shape = RoundedCornerShape(cornerRadius),
                    ambientColor = Color.Black,
                    spotColor = if (isSelected) MysticGold else MysticBrown
                )
                .clip(RoundedCornerShape(cornerRadius))
                .background(MysticBrown)
                .border(
                    width = 1.dp,
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            MysticGold.copy(alpha = 0.6f),
                            MysticBorderBrown
                        )
                    ),
                    shape = RoundedCornerShape(cornerRadius)
                )
                .then(
                    if (onClick != null) {
                        Modifier.clickable(
                            interactionSource = interactionSource,
                            indication = null,
                            onClick = onClick
                        )
                    } else Modifier
                )
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = card.name,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }

        if (showLabel && isFaceUp) {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = card.name,
                color = MysticParchment,
                fontSize = 12.sp,
                fontFamily = SerifFontFamily,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
