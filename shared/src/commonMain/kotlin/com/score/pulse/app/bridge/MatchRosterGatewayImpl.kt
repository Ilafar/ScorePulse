package com.score.pulse.app.bridge

import com.score.pulse.core.domain.error.AppResult
import com.score.pulse.core.domain.error.DataError
import com.score.pulse.core.domain.error.EmptyResult
import com.score.pulse.core.domain.error.map
import com.score.pulse.match.domain.gateway.MatchOutcome
import com.score.pulse.match.domain.gateway.MatchRosterGateway
import com.score.pulse.match.domain.model.MatchParticipant
import com.score.pulse.player.domain.model.Player
import com.score.pulse.player.domain.model.PlayerMatchResult
import com.score.pulse.player.domain.repository.PlayerRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MatchRosterGatewayImpl(
    private val playerRepository: PlayerRepository,
) : MatchRosterGateway {

    override fun observeAvailableRoster(): Flow<List<MatchParticipant>> {
        return playerRepository.observePlayers().map { players ->
            players.map { it.toMatchParticipant() }
        }
    }

    override suspend fun getAvailableRoster(): AppResult<List<MatchParticipant>, DataError> {
        return playerRepository.getPlayers().map { players ->
            players.map { it.toMatchParticipant() }
        }
    }

    override suspend fun recordMatchOutcome(
        outcomes: List<MatchOutcome>,
    ): EmptyResult<DataError> {
        return playerRepository.recordMatchResults(
            outcomes.map { outcome ->
                PlayerMatchResult(
                    playerId = outcome.playerId,
                    pointsEarned = outcome.scoreEarned,
                    isWinner = outcome.isWinner,
                )
            }
        )
    }

    private fun Player.toMatchParticipant(): MatchParticipant = MatchParticipant(
        id = id,
        name = name,
        emblem = emblem,
        accent = accent,
        score = 0,
        rank = 0,
    )
}
