package com.score.pulse.player.domain.model

import com.score.pulse.core.domain.model.AccentColor
import com.score.pulse.core.domain.model.PlayerEmblem

data class Player(
    val id: Int = 0,
    val name: String,
    val emblem: PlayerEmblem,
    val accent: AccentColor,
    val totalScore: Int = 0,
    val wins: Int = 0,
    val losses: Int = 0,
)
