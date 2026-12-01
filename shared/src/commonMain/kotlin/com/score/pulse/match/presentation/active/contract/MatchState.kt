package com.score.pulse.match.presentation.active.contract

import com.score.pulse.core.presentation.base.UiState
import com.score.pulse.match.domain.model.Game
import com.score.pulse.match.domain.model.MatchParticipant
import com.score.pulse.match.domain.model.MatchRecord

data class MatchState(
    val game: Game? = null,
    val players: List<MatchParticipant> = emptyList(),
    val editingPlayerId: Int? = null,
    val isLockRoundConfirmationVisible: Boolean = false,
    val completedMatch: MatchRecord? = null,
    val isStartGameDialogVisible: Boolean = false,
) : UiState {
    val isGameStarted: Boolean get() = game.isStarted()
    val isFinalRound: Boolean get() = game.isFinalRound()
    val roundLabel: String get() = game.roundLabel()
    val hasMinimumPlayers: Boolean get() = players.size >= 2
    val editingPlayer: MatchParticipant? get() = players.firstOrNull { it.id == editingPlayerId }
    val isGameResultVisible: Boolean get() = completedMatch != null
}

private fun Game?.isStarted(): Boolean =
    this != null

private fun Game?.isFinalRound(): Boolean =
    this != null && maxRounds > 0 && currentRound >= maxRounds

private fun Game?.roundLabel(): String =
    if (this != null && maxRounds > 0) "Round $currentRound/$maxRounds" else ""
