package com.score.pulse.player.domain.model

data class PlayerMatchResult(
    val playerId: Int,
    val pointsEarned: Int,
    val isWinner: Boolean,
)
