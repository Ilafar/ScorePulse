package com.score.pulse.match.presentation.history.contract

import com.score.pulse.core.presentation.base.UiEvent

sealed interface HistoryEvent : UiEvent {
    data object LaunchMatchClicked : HistoryEvent
    data object AddPlayerClicked : HistoryEvent
}
