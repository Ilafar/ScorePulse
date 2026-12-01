package com.score.pulse.match.presentation.active.contract

import com.score.pulse.core.presentation.base.UiEffect

sealed class MatchEffect : UiEffect {
    data object NavigateToAddPlayer : MatchEffect()
}
