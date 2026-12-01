package com.score.pulse.match.data.mapper

import com.score.pulse.match.data.local.entity.ActiveGameEntity
import com.score.pulse.match.domain.model.Game

fun ActiveGameEntity.toDomain(): Game {
    return Game(
        id = id,
        name = name,
        currentRound = currentRound,
        maxRounds = maxRounds,
        createdAt = createdAt,
    )
}

fun Game.toActiveEntity(): ActiveGameEntity {
    return ActiveGameEntity(
        id = 1,
        name = name,
        currentRound = currentRound,
        maxRounds = maxRounds,
        createdAt = createdAt,
    )
}
