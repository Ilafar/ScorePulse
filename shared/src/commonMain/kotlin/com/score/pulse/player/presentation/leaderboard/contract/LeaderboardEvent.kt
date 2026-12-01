package com.score.pulse.player.presentation.leaderboard.contract

import com.score.pulse.core.presentation.base.UiEvent

sealed interface LeaderboardEvent : UiEvent {
    data object StartMatchClicked : LeaderboardEvent
    data object AddPlayerClicked : LeaderboardEvent
}
