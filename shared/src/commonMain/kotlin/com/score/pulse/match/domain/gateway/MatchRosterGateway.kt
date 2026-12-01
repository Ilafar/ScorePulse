package com.score.pulse.match.domain.gateway

import com.score.pulse.core.domain.error.AppResult
import com.score.pulse.core.domain.error.DataError
import com.score.pulse.core.domain.error.EmptyResult
import com.score.pulse.match.domain.model.MatchParticipant
import kotlinx.coroutines.flow.Flow

data class MatchOutcome(
    val playerId: Int,
    val scoreEarned: Int,
    val isWinner: Boolean,
)

interface MatchRosterGateway {
    fun observeAvailableRoster(): Flow<List<MatchParticipant>>
    suspend fun getAvailableRoster(): AppResult<List<MatchParticipant>, DataError>
    suspend fun recordMatchOutcome(outcomes: List<MatchOutcome>): EmptyResult<DataError>
}
