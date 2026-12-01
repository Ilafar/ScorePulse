package com.score.pulse.match.di

import com.score.pulse.match.data.repository.GameRepositoryImpl
import com.score.pulse.match.data.repository.HistoryRepositoryImpl
import com.score.pulse.match.data.repository.MatchPlayerRepositoryImpl
import com.score.pulse.match.domain.repository.GameRepository
import com.score.pulse.match.domain.repository.HistoryRepository
import com.score.pulse.match.domain.repository.MatchPlayerRepository
import com.score.pulse.match.domain.usecase.AddNewGameUseCase
import com.score.pulse.match.domain.usecase.AdjustScoreUseCase
import com.score.pulse.match.domain.usecase.CompleteActiveGameUseCase
import com.score.pulse.match.domain.usecase.LockRoundUseCase
import com.score.pulse.match.domain.usecase.ObserveActiveGameUseCase
import com.score.pulse.match.domain.usecase.ObserveMatchHistoryUseCase
import com.score.pulse.match.domain.usecase.ObserveMatchPlayersUseCase
import com.score.pulse.match.presentation.active.viewmodel.MatchViewModel
import com.score.pulse.match.presentation.history.viewmodel.HistoryViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val matchModule = module {
    singleOf(::GameRepositoryImpl).bind<GameRepository>()
    singleOf(::MatchPlayerRepositoryImpl).bind<MatchPlayerRepository>()
    singleOf(::HistoryRepositoryImpl).bind<HistoryRepository>()

    factoryOf(::AddNewGameUseCase)
    factoryOf(::AdjustScoreUseCase)
    factoryOf(::LockRoundUseCase)
    factoryOf(::CompleteActiveGameUseCase)
    factoryOf(::ObserveActiveGameUseCase)
    factoryOf(::ObserveMatchPlayersUseCase)
    factoryOf(::ObserveMatchHistoryUseCase)

    viewModelOf(::MatchViewModel)
    viewModelOf(::HistoryViewModel)
}
