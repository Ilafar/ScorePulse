package com.score.pulse.match.data.mapper

import com.score.pulse.core.domain.model.AccentColor
import com.score.pulse.core.domain.model.PlayerEmblem
import com.score.pulse.match.data.local.entity.ActiveMatchPlayerEntity
import com.score.pulse.match.domain.model.MatchParticipant

fun ActiveMatchPlayerEntity.toDomain(): MatchParticipant {
    return MatchParticipant(
        id = playerId,
        name = name,
        emblem = runCatching { PlayerEmblem.valueOf(emblem) }.getOrDefault(PlayerEmblem.Gamepad),
        accent = runCatching { AccentColor.valueOf(accent) }.getOrDefault(AccentColor.Emerald),
        score = score,
        rank = rank,
    )
}

fun MatchParticipant.toActiveMatchEntity(): ActiveMatchPlayerEntity {
    return ActiveMatchPlayerEntity(
        playerId = id,
        name = name,
        emblem = emblem.name,
        accent = accent.name,
        score = score,
        rank = rank,
    )
}

fun List<ActiveMatchPlayerEntity>.toDomain(): List<MatchParticipant> = map { it.toDomain() }

fun List<MatchParticipant>.toActiveMatchEntities(): List<ActiveMatchPlayerEntity> =
    map { it.toActiveMatchEntity() }
