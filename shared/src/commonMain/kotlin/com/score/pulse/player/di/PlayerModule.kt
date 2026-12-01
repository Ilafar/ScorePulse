package com.score.pulse.player.di

import com.score.pulse.player.data.repository.PlayerRepositoryImpl
import com.score.pulse.player.domain.repository.PlayerRepository
import com.score.pulse.player.domain.usecase.AddPlayerUseCase
import com.score.pulse.player.domain.usecase.ClearPlayersUseCase
import com.score.pulse.player.domain.usecase.DeletePlayerUseCase
import com.score.pulse.player.domain.usecase.ObserveLeaderboardUseCase
import com.score.pulse.player.domain.usecase.ObservePlayersUseCase
import com.score.pulse.player.presentation.leaderboard.viewmodel.LeaderboardViewModel
import com.score.pulse.player.presentation.roster.viewmodel.AddPlayerViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val playerModule = module {
    singleOf(::PlayerRepositoryImpl).bind<PlayerRepository>()

    factoryOf(::AddPlayerUseCase)
    factoryOf(::DeletePlayerUseCase)
    factoryOf(::ClearPlayersUseCase)
    factoryOf(::ObservePlayersUseCase)
    factoryOf(::ObserveLeaderboardUseCase)

    viewModelOf(::AddPlayerViewModel)
    viewModelOf(::LeaderboardViewModel)
}
