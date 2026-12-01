package com.score.pulse.match.domain.model

import com.score.pulse.core.domain.model.AccentColor
import com.score.pulse.core.domain.model.PlayerEmblem

data class MatchParticipant(
    val id: Int = 0,
    val name: String,
    val emblem: PlayerEmblem,
    val accent: AccentColor,
    val score: Int = 0,
    val rank: Int = 0,
)

fun List<MatchParticipant>.calculateRanks(): List<MatchParticipant> {
    return sortedByDescending { it.score }
        .mapIndexed { index, participant -> participant.copy(rank = index + 1) }
}
