package com.score.pulse.match.presentation.history.contract

import com.score.pulse.core.presentation.base.UiEffect

sealed interface HistoryEffect : UiEffect {
    data object NavigateToMatch : HistoryEffect
    data object NavigateToAddPlayer : HistoryEffect
}
