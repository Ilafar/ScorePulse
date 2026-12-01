package com.score.pulse.match.domain.usecase

import com.score.pulse.core.domain.error.AppResult
import com.score.pulse.core.domain.error.DataError
import com.score.pulse.core.domain.usecase.BaseUseCase
import com.score.pulse.match.domain.repository.GameRepository
import com.score.pulse.match.domain.repository.MatchPlayerRepository

class LockRoundUseCase(
    private val gameRepository: GameRepository,
    private val matchPlayerRepository: MatchPlayerRepository,
) : BaseUseCase<LockRoundUseCase.Params, Unit, DataError>() {
    override suspend fun invoke(params: Params): AppResult<Unit, DataError> {
        if (params.resetScores) {
            val resetResult = matchPlayerRepository.resetScores()
            if (resetResult is AppResult.Error) return resetResult
        }
        return gameRepository.lockRound()
    }

    data class Params(
        val resetScores: Boolean,
    )
}
