package com.elseatarot.app.domain.model

import androidx.annotation.DrawableRes

data class TarotCard(
    val id: String,
    val name: String,
    val numeral: String,
    val arcanaNumber: Int,
    val archetypeKeywords: String,
    val association: String,
    val esotericMeaning: String,
    @DrawableRes val classicDrawableRes: Int,
    @DrawableRes val enhancedDrawableRes: Int
) {
    fun getDrawableRes(deckType: TarotDeckType): Int = when (deckType) {
        TarotDeckType.CLASSIC -> classicDrawableRes
        TarotDeckType.ENHANCED -> enhancedDrawableRes
    }
}
