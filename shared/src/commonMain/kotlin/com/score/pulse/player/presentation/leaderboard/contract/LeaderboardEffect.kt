package com.score.pulse.player.presentation.leaderboard.contract

import com.score.pulse.core.presentation.base.UiEffect

sealed interface LeaderboardEffect : UiEffect {
    data object NavigateToMatch : LeaderboardEffect
    data object NavigateToAddPlayer : LeaderboardEffect
}
