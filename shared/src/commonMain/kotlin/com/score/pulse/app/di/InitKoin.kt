package com.score.pulse.app.di

import com.score.pulse.match.di.matchModule
import com.score.pulse.player.di.playerModule
import io.github.aakira.napier.DebugAntilog
import io.github.aakira.napier.Napier
import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

fun initKoin(config: KoinAppDeclaration? = null) {
    Napier.base(DebugAntilog())
    startKoin {
        config?.invoke(this)
        modules(
            appModule,
            playerModule,
            matchModule,
            platformModule,
        )
    }
}
