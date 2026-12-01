package com.score.pulse.match.presentation.history.contract

import com.score.pulse.core.presentation.base.UiState
import com.score.pulse.match.domain.model.MatchRecord

data class HistoryState(
    val matchRecords: List<MatchRecord> = emptyList(),
) : UiState
