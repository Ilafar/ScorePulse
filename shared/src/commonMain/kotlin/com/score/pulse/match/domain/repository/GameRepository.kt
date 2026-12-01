package com.score.pulse.match.domain.repository

import com.score.pulse.core.domain.error.AppResult
import com.score.pulse.core.domain.error.DataError
import com.score.pulse.core.domain.error.EmptyResult
import com.score.pulse.match.domain.model.Game
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    fun observeActiveGame(): Flow<Game?>
    suspend fun getActiveGame(): AppResult<Game?, DataError>
    suspend fun startNewActiveGame(game: Game): EmptyResult<DataError>
    suspend fun lockRound(): EmptyResult<DataError>
    suspend fun clearActiveGame(): EmptyResult<DataError>
}
