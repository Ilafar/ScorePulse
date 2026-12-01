package com.score.pulse.match.domain.usecase

import com.score.pulse.match.domain.model.Game
import com.score.pulse.match.domain.repository.GameRepository
import kotlinx.coroutines.flow.Flow

class ObserveActiveGameUseCase(
    private val gameRepository: GameRepository,
) {
    operator fun invoke(): Flow<Game?> = gameRepository.observeActiveGame()
}
