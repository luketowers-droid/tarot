package com.elseatarot.app.domain.model

enum class Difficulty(
    val cardCount: Int,
    val title: String,
    val description: String,
    val badge: String
) {
    EASY(
        cardCount = 2,
        title = "Easy (2 Cards)",
        description = "Dualistic focus. High probability of psychic alignment.",
        badge = "2 Cards"
    ),
    MEDIUM(
        cardCount = 5,
        title = "Medium (5 Cards)",
        description = "Elemental quintessence. Distinguishes genuine intuition from chance.",
        badge = "5 Cards"
    ),
    HARD(
        cardCount = 22,
        title = "Hard (22 Cards)",
        description = "Full Major Arcana. True clairvoyance across the entire cosmos.",
        badge = "Full 22 Arcana"
    )
}
