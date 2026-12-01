package com.score.pulse.player.presentation.roster.contract

import com.score.pulse.core.domain.model.AccentColor
import com.score.pulse.core.domain.model.PlayerEmblem
import com.score.pulse.core.presentation.base.UiEvent

sealed class AddPlayerEvent : UiEvent {
    data class OnNameChange(val name: String) : AddPlayerEvent()
    data class OnEmblemChange(val emblem: PlayerEmblem) : AddPlayerEvent()
    data class OnAccentChange(val accent: AccentColor) : AddPlayerEvent()
    data class PlayerRemoveClick(val playerId: Int) : AddPlayerEvent()

    data object AddPlayerClick : AddPlayerEvent()
    data object ClearAllPlayersClick : AddPlayerEvent()
    data object ClearNameClick : AddPlayerEvent()
}
