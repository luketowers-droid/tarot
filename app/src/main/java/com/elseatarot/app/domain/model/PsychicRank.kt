package com.elseatarot.app.domain.model

enum class PsychicRank(
    val title: String,
    val subtitle: String,
    val description: String,
    val stars: String,
    val icon: String
) {
    ORACLE(
        title = "Grand Oracle of the Veil",
        subtitle = "Transcendent Celestial Synchronization",
        description = "You perceive realities untethered by time or matter. The veil yields effortlessly before your inner sight.",
        stars = "★★★★★",
        icon = "👁️"
    ),
    HIGH_MYSTIC(
        title = "High Mystic Adept",
        subtitle = "Potent Clairvoyant Resonance",
        description = "Your spiritual antenna is tuned to celestial frequencies. The archetypes speak clearly to your intuition.",
        stars = "★★★★☆",
        icon = "✨"
    ),
    CLAIRVOYANT(
        title = "Awakened Clairvoyant",
        subtitle = "Emergent Sixth Sense",
        description = "You pierced through the cosmic fog several times. Your inner compass senses unseen currents.",
        stars = "★★★☆☆",
        icon = "🔮"
    ),
    APPRENTICE(
        title = "Occult Apprentice",
        subtitle = "Glimpses Beyond the Shroud",
        description = "Faint whispers reached your consciousness. With deeper scrying and stillness, your vision will sharpen.",
        stars = "★★☆☆☆",
        icon = "🕯️"
    ),
    NOVICE(
        title = "Seeker in the Fog",
        subtitle = "Veil Remained Opaque",
        description = "Shadows obscured the cards this session. Cleanse your mind, breathe deeply, and test the cosmic stream once more.",
        stars = "★☆☆☆☆",
        icon = "🌑"
    );

    companion object {
        fun fromScore(score: Int, totalRounds: Int = 5, difficulty: Difficulty = Difficulty.MEDIUM): PsychicRank {
            val percentage = (score.toFloat() / totalRounds.toFloat())
            return when {
                percentage >= 1.0f -> ORACLE
                percentage >= 0.8f -> if (difficulty == Difficulty.HARD) ORACLE else HIGH_MYSTIC
                percentage >= 0.6f -> if (difficulty == Difficulty.HARD) HIGH_MYSTIC else CLAIRVOYANT
                percentage >= 0.4f -> if (difficulty == Difficulty.HARD) CLAIRVOYANT else APPRENTICE
                percentage >= 0.2f -> APPRENTICE
                else -> NOVICE
            }
        }
    }
}
