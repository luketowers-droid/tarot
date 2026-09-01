package com.elseatarot.app.domain.model

import androidx.annotation.DrawableRes
import com.elseatarot.app.R

enum class TarotDeckType(
    val title: String,
    val subtitle: String,
    @DrawableRes val backDrawableRes: Int
) {
    CLASSIC(
        title = "Classic Deck",
        subtitle = "Traditional 1909 Rider-Waite-Smith Archetypes",
        backDrawableRes = R.drawable.classic_deck_back
    ),
    ENHANCED(
        title = "Enhanced Deck",
        subtitle = "Rich Occult Darko Esoteric Illustrations",
        backDrawableRes = R.drawable.darko_deck_back
    )
}
