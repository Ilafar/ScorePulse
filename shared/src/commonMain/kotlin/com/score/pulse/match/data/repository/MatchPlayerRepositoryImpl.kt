package com.score.pulse.match.data.repository

import com.score.pulse.core.data.local.safeDbCall
import com.score.pulse.core.domain.error.AppResult
import com.score.pulse.core.domain.error.DataError
import com.score.pulse.core.domain.error.EmptyResult
import com.score.pulse.core.domain.error.asEmptyDataResult
import com.score.pulse.match.data.local.dao.ActiveMatchPlayerDao
import com.score.pulse.match.data.mapper.toActiveMatchEntities
import com.score.pulse.match.data.mapper.toDomain
import com.score.pulse.match.domain.model.MatchParticipant
import com.score.pulse.match.domain.repository.MatchPlayerRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MatchPlayerRepositoryImpl(
    private val activeMatchPlayerDao: ActiveMatchPlayerDao,
) : MatchPlayerRepository {

    override fun observeActivePlayers(): Flow<List<MatchParticipant>> {
        return activeMatchPlayerDao.observeAll().map { entities -> entities.toDomain() }
    }

    override suspend fun getActivePlayers(): AppResult<List<MatchParticipant>, DataError> {
        return safeDbCall {
            activeMatchPlayerDao.getAll().toDomain()
        }
    }

    override suspend fun seedActivePlayers(players: List<MatchParticipant>): EmptyResult<DataError> {
        return safeDbCall {
            val resetPlayers = players.map { it.copy(score = 0, rank = 0) }
            activeMatchPlayerDao.replaceAll(resetPlayers.toActiveMatchEntities())
        }.asEmptyDataResult()
    }

    override suspend fun adjustPlayerScore(
        playerId: Int,
        delta: Int,
    ): EmptyResult<DataError> {
        return safeDbCall {
            activeMatchPlayerDao.adjustScore(playerId, delta)
        }.asEmptyDataResult()
    }

    override suspend fun resetScores(): EmptyResult<DataError> {
        return safeDbCall {
            activeMatchPlayerDao.resetScores()
        }.asEmptyDataResult()
    }

    override suspend fun clearActivePlayers(): EmptyResult<DataError> {
        return safeDbCall {
            activeMatchPlayerDao.clearAll()
        }.asEmptyDataResult()
    }
}
