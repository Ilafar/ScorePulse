package com.score.pulse.app.di

import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.score.pulse.app.bridge.MatchRosterGatewayImpl
import com.score.pulse.app.local.AppDatabase
import com.score.pulse.app.local.DatabaseFactory
import com.score.pulse.match.domain.gateway.MatchRosterGateway
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect val platformModule: Module

val appModule = module {
    single {
        get<DatabaseFactory>().create()
            .setDriver(BundledSQLiteDriver())
            .build()
    }

    single { get<AppDatabase>().playerDao() }
    single { get<AppDatabase>().gameDao() }
    single { get<AppDatabase>().activeMatchPlayerDao() }
    single { get<AppDatabase>().historyDao() }

    singleOf(::MatchRosterGatewayImpl).bind<MatchRosterGateway>()
}
