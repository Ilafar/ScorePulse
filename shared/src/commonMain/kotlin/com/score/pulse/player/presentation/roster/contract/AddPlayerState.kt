package com.score.pulse.player.presentation.roster.contract

import com.score.pulse.core.domain.model.AccentColor
import com.score.pulse.core.domain.model.PlayerEmblem
import com.score.pulse.core.presentation.base.UiState
import com.score.pulse.core.presentation.util.UiText
import com.score.pulse.player.domain.model.Player

data class AddPlayerState(
    val name: String = "",
    val nameError: UiText? = null,
    val emblem: PlayerEmblem = PlayerEmblem.Gamepad,
    val accent: AccentColor = AccentColor.Emerald,
    val roster: List<Player> = emptyList(),
) : UiState {
    val isRosterEmpty: Boolean get() = roster.isEmpty()
    val isRosterFull: Boolean get() = roster.size == 10
}
