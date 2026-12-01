package com.score.pulse.player.domain.repository

import com.score.pulse.core.domain.error.AppResult
import com.score.pulse.core.domain.error.DataError
import com.score.pulse.core.domain.error.EmptyResult
import com.score.pulse.player.domain.model.Player
import com.score.pulse.player.domain.model.PlayerMatchResult
import kotlinx.coroutines.flow.Flow

interface PlayerRepository {
    fun observePlayers(): Flow<List<Player>>
    suspend fun getPlayers(): AppResult<List<Player>, DataError>
    suspend fun addPlayer(player: Player): EmptyResult<DataError>
    suspend fun deletePlayer(playerId: Int): EmptyResult<DataError>
    suspend fun clearPlayers(): EmptyResult<DataError>
    suspend fun recordMatchResults(results: List<PlayerMatchResult>): EmptyResult<DataError>
}
