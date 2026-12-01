package com.score.pulse.match.domain.usecase

import com.score.pulse.match.domain.model.MatchRecord
import com.score.pulse.match.domain.repository.HistoryRepository
import kotlinx.coroutines.flow.Flow

class ObserveMatchHistoryUseCase(
    private val historyRepository: HistoryRepository,
) {
    operator fun invoke(): Flow<List<MatchRecord>> = historyRepository.observeMatchHistory()
}
