package com.elseatarot.app.data

import com.elseatarot.app.R
import com.elseatarot.app.domain.model.TarotCard

object TarotCardDefinitions {

    val ALL_CARDS: List<TarotCard> = listOf(
        TarotCard(
            id = "the_fool",
            name = "The Fool",
            numeral = "0",
            arcanaNumber = 0,
            archetypeKeywords = "New Beginnings • Innocence • Spontaneity • Leap of Faith",
            association = "Air / Uranus",
            esotericMeaning = "The spark of infinite unmanifest potential. A soul embarking upon the cosmic pilgrimage with open heart and unburdened spirit.",
            classicDrawableRes = R.drawable.the_fool_classic,
            enhancedDrawableRes = R.drawable.the_fool
        ),
        TarotCard(
            id = "the_magician",
            name = "The Magician",
            numeral = "I",
            arcanaNumber = 1,
            archetypeKeywords = "Manifestation • Willpower • Resourcefulness • Alchemy",
            association = "Mercury / Air & Earth",
            esotericMeaning = "As above, so below. The conscious conduit channeling divine cosmic fire through the four sacred elements into physical reality.",
            classicDrawableRes = R.drawable.the_magician_classic,
            enhancedDrawableRes = R.drawable.the_magician
        ),
        TarotCard(
            id = "the_high_priestess",
            name = "The High Priestess",
            numeral = "II",
            arcanaNumber = 2,
            archetypeKeywords = "Intuition • Sacred Mysteries • Subconscious • The Veil",
            association = "Moon / Water",
            esotericMeaning = "Guardian of the esoteric portal between visible and invisible worlds. Wisdom whispered from the deep ocean of psychic intuition.",
            classicDrawableRes = R.drawable.the_high_priestess_classic,
            enhancedDrawableRes = R.drawable.the_high_priestess
        ),
        TarotCard(
            id = "the_empress",
            name = "The Empress",
            numeral = "III",
            arcanaNumber = 3,
            archetypeKeywords = "Abundance • Fertility • Nature • Maternal Grace",
            association = "Venus / Earth",
            esotericMeaning = "The bountiful womb of creation and sensory celebration. Nature in full bloom, nourishing all life with unconditional love.",
            classicDrawableRes = R.drawable.the_empress_classic,
            enhancedDrawableRes = R.drawable.the_empress
        ),
        TarotCard(
            id = "the_emperor",
            name = "The Emperor",
            numeral = "IV",
            arcanaNumber = 4,
            archetypeKeywords = "Authority • Structure • Protection • Sovereign Order",
            association = "Aries / Fire",
            esotericMeaning = "The masculine pillar of cosmic law and temporal architecture. Foundation, discipline, and the sovereign builder of empires.",
            classicDrawableRes = R.drawable.the_emperor_classic,
            enhancedDrawableRes = R.drawable.the_emperor
        ),
        TarotCard(
            id = "the_hierophant",
            name = "The Hierophant",
            numeral = "V",
            arcanaNumber = 5,
            archetypeKeywords = "Spiritual Wisdom • Tradition • Lineage • Sacred Keys",
            association = "Taurus / Earth",
            esotericMeaning = "Bridge keeper of sacred lineage and ancestral doctrine. Initiating seekers into ancient esoteric mysteries and divine law.",
            classicDrawableRes = R.drawable.the_hierophant_classic,
            enhancedDrawableRes = R.drawable.the_hierophant
        ),
        TarotCard(
            id = "the_lovers",
            name = "The Lovers",
            numeral = "VI",
            arcanaNumber = 6,
            archetypeKeywords = "Divine Union • Harmony • Choice • Soul Alignment",
            association = "Gemini / Air",
            esotericMeaning = "The sacred alchemical marriage of opposites within the self. Soul-level communion guided by angel Raphael's blessing.",
            classicDrawableRes = R.drawable.the_lovers_classic,
            enhancedDrawableRes = R.drawable.the_lovers
        ),
        TarotCard(
            id = "the_chariot",
            name = "The Chariot",
            numeral = "VII",
            arcanaNumber = 7,
            archetypeKeywords = "Triumph • Willpower • Direction • Mastery of Forces",
            association = "Cancer / Water",
            esotericMeaning = "Victory forged through unwavering focus. Steering contrasting black and white sphinxes with the harness of spiritual discipline.",
            classicDrawableRes = R.drawable.the_chariot_classic,
            enhancedDrawableRes = R.drawable.the_chariot
        ),
        TarotCard(
            id = "strength",
            name = "Strength",
            numeral = "VIII",
            arcanaNumber = 8,
            archetypeKeywords = "Courage • Gentle Power • Compassion • Lion Taming",
            association = "Leo / Fire",
            esotericMeaning = "True dominance achieved through softness, love, and patience. Subduing primal ferocious beasts with the crown of infinity.",
            classicDrawableRes = R.drawable.strength_classic,
            enhancedDrawableRes = R.drawable.strength
        ),
        TarotCard(
            id = "the_hermit",
            name = "The Hermit",
            numeral = "IX",
            arcanaNumber = 9,
            archetypeKeywords = "Inner Lantern • Solitude • Soul Searching • Mentorship",
            association = "Virgo / Earth",
            esotericMeaning = "The solitary seeker atop snow-capped summits. Holding aloft the six-pointed star of Solomon to illuminate the path for others.",
            classicDrawableRes = R.drawable.the_hermit_classic,
            enhancedDrawableRes = R.drawable.the_hermit
        ),
        TarotCard(
            id = "wheel_of_fortune",
            name = "Wheel of Fortune",
            numeral = "X",
            arcanaNumber = 10,
            archetypeKeywords = "Cycles • Karma • Cosmic Turning • Serendipity",
            association = "Jupiter / Fire",
            esotericMeaning = "The perpetual spinning wheel of destiny. Recognizing that every rise and fall is part of an orchestrated celestial dance.",
            classicDrawableRes = R.drawable.wheel_of_fortune_classic,
            enhancedDrawableRes = R.drawable.wheel_of_fortune
        ),
        TarotCard(
            id = "justice",
            name = "Justice",
            numeral = "XI",
            arcanaNumber = 11,
            archetypeKeywords = "Truth • Cosmic Balance • Cause & Effect • Clarity",
            association = "Libra / Air",
            esotericMeaning = "The double-edged sword of unvarnished truth paired with golden scales. Clear judgment unswayed by illusion or ego.",
            classicDrawableRes = R.drawable.justice_classic,
            enhancedDrawableRes = R.drawable.justice
        ),
        TarotCard(
            id = "the_hanged_man",
            name = "The Hanged Man",
            numeral = "XII",
            arcanaNumber = 12,
            archetypeKeywords = "Surrender • Inversion • Enlightenment • Sacred Pause",
            association = "Neptune / Water",
            esotericMeaning = "Suspended by choice from the living World Tree. Transcending mundane perception to receive radiant halo enlightenment.",
            classicDrawableRes = R.drawable.the_hanged_man_classic,
            enhancedDrawableRes = R.drawable.the_hanged_man
        ),
        TarotCard(
            id = "death",
            name = "Death",
            numeral = "XIII",
            arcanaNumber = 13,
            archetypeKeywords = "Metamorphosis • Endings • Rebirth • Shedding the Old",
            association = "Scorpio / Water",
            esotericMeaning = "The mystical scythe cutting away dead wood to birth new life. The dark soil from which the white rose of immortality springs.",
            classicDrawableRes = R.drawable.death_classic,
            enhancedDrawableRes = R.drawable.death
        ),
        TarotCard(
            id = "temperance",
            name = "Temperance",
            numeral = "XIV",
            arcanaNumber = 14,
            archetypeKeywords = "Alchemy • Balance • Flow • Divine Moderation",
            association = "Sagittarius / Fire & Water",
            esotericMeaning = "The winged angel pouring the water of life between gold and silver chalices. Continuous synthesis and psychic equilibrium.",
            classicDrawableRes = R.drawable.temperance_classic,
            enhancedDrawableRes = R.drawable.temperance
        ),
        TarotCard(
            id = "the_devil",
            name = "The Devil",
            numeral = "XV",
            arcanaNumber = 15,
            archetypeKeywords = "Shadow Self • Attachment • Illusion • Liberating Chains",
            association = "Capricorn / Earth",
            esotericMeaning = "The illusion of entrapment by material desires and fear. Realizing that the chains around the neck are loose enough to remove anytime.",
            classicDrawableRes = R.drawable.the_devil_classic,
            enhancedDrawableRes = R.drawable.the_devil
        ),
        TarotCard(
            id = "the_tower",
            name = "The Tower",
            numeral = "XVI",
            arcanaNumber = 16,
            archetypeKeywords = "Sudden Revelation • Breakthrough • Shattering Illusions",
            association = "Mars / Fire",
            esotericMeaning = "The flash of divine lightning shattering false ego-fortresses. Sudden awakening that clears the ground for genuine truth.",
            classicDrawableRes = R.drawable.the_tower_classic,
            enhancedDrawableRes = R.drawable.the_tower
        ),
        TarotCard(
            id = "the_star",
            name = "The Star",
            numeral = "XVII",
            arcanaNumber = 17,
            archetypeKeywords = "Hope • Celestial Guidance • Inspiration • Renewal",
            association = "Aquarius / Air",
            esotericMeaning = "Pouring crystalline waters under the eight-pointed cosmic star. Peace, renewed faith, and crystal-clear spiritual illumination.",
            classicDrawableRes = R.drawable.the_star_classic,
            enhancedDrawableRes = R.drawable.the_star
        ),
        TarotCard(
            id = "the_moon",
            name = "The Moon",
            numeral = "XVIII",
            arcanaNumber = 18,
            archetypeKeywords = "Shadow Realm • Dreams • Illusion • Deep Instincts",
            association = "Pisces / Water",
            esotericMeaning = "Walking between the twin towers of darkness and light. The crayfish emerging from the watery abyss into intuitive dreamscapes.",
            classicDrawableRes = R.drawable.the_moon_classic,
            enhancedDrawableRes = R.drawable.the_moon
        ),
        TarotCard(
            id = "the_sun",
            name = "The Sun",
            numeral = "XIX",
            arcanaNumber = 19,
            archetypeKeywords = "Radiance • Joy • Clarity • Vitality • Rebirth",
            association = "Sun / Fire",
            esotericMeaning = "Pure solar illumination, vitality, and child-like wonder. Dancing beneath sunflowers upon the white steed of truth.",
            classicDrawableRes = R.drawable.the_sun_classic,
            enhancedDrawableRes = R.drawable.the_sun
        ),
        TarotCard(
            id = "judgement",
            name = "Judgement",
            numeral = "XX",
            arcanaNumber = 20,
            archetypeKeywords = "Awakening • Higher Calling • Reckoning • Rebirth",
            association = "Pluto / Fire & Water",
            esotericMeaning = "The archangel Gabriel sounding the cosmic trumpet. Rising from the crypt of limited consciousness into eternal spiritual wakefulness.",
            classicDrawableRes = R.drawable.judgement_classic,
            enhancedDrawableRes = R.drawable.judgement
        ),
        TarotCard(
            id = "the_world",
            name = "The World",
            numeral = "XXI",
            arcanaNumber = 21,
            archetypeKeywords = "Completion • Cosmic Wholeness • Integration • Mastery",
            association = "Saturn / Earth & Universe",
            esotericMeaning = "The final dancer in the green laurel wreath surrounded by the four cosmic cherubim. The triumphant union with the All.",
            classicDrawableRes = R.drawable.the_world_classic,
            enhancedDrawableRes = R.drawable.the_world
        )
    )
}
