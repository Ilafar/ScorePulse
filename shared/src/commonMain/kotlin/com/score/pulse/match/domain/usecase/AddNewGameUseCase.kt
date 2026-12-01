package com.score.pulse.match.domain.usecase

import com.score.pulse.core.domain.error.AppResult
import com.score.pulse.core.domain.error.DataError
import com.score.pulse.core.domain.usecase.BaseUseCase
import com.score.pulse.match.domain.gateway.MatchRosterGateway
import com.score.pulse.match.domain.model.Game
import com.score.pulse.match.domain.repository.GameRepository
import com.score.pulse.match.domain.repository.MatchPlayerRepository
import kotlin.time.Clock

class AddNewGameUseCase(
    private val gameRepository: GameRepository,
    private val matchPlayerRepository: MatchPlayerRepository,
    private val rosterGateway: MatchRosterGateway,
) : BaseUseCase<Game, Unit, DataError>() {

    override suspend fun invoke(params: Game): AppResult<Unit, DataError> {
        val roster = when (val result = rosterGateway.getAvailableRoster()) {
            is AppResult.Success -> result.data
            is AppResult.Error -> return result
        }

        val seedResult = matchPlayerRepository.seedActivePlayers(roster)
        if (seedResult is AppResult.Error) return seedResult

        val gameWithStartTime = if (params.createdAt <= 0L) {
            params.copy(createdAt = Clock.System.now().toEpochMilliseconds())
        } else {
            params
        }
        return gameRepository.startNewActiveGame(gameWithStartTime)
    }
}
