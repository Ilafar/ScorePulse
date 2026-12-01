package com.score.pulse.player.domain.usecase

import com.score.pulse.player.domain.model.RankingEntry
import com.score.pulse.player.domain.model.toRankedEntries
import com.score.pulse.player.domain.repository.PlayerRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ObserveLeaderboardUseCase(
    private val playerRepository: PlayerRepository,
) {
    operator fun invoke(): Flow<List<RankingEntry>> {
        return playerRepository.observePlayers().map { players ->
            players.toRankedEntries()
        }
    }
}
