package org.chevalierlabsas.kashier.core.di

import org.chevalierlabsas.kashier.core.preferences.AppPreferences
import org.chevalierlabsas.kashier.history.data.HistoryRepositoryImpl
import org.chevalierlabsas.kashier.history.data.datasource.DummyHistoryDataSource
import org.chevalierlabsas.kashier.history.data.datasource.DummyHistoryDataSourceImpl
import org.chevalierlabsas.kashier.history.domain.repository.HistoryRepository
import org.chevalierlabsas.kashier.history.presentation.HistoryViewModel
import org.chevalierlabsas.kashier.home.data.HomeRepositoryImpl
import org.chevalierlabsas.kashier.home.data.datasource.DummyDataSource
import org.chevalierlabsas.kashier.home.data.datasource.DummyDataSourceImpl
import org.chevalierlabsas.kashier.home.data.datasource.UserLocalDataSource
import org.chevalierlabsas.kashier.home.data.datasource.UserLocalDataSourceImpl
import org.chevalierlabsas.kashier.home.domain.repository.HomeRepository
import org.chevalierlabsas.kashier.home.presentation.HomeViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect val platformModules: Module
val sharedModules = module {
    singleOf(::DummyDataSourceImpl).bind<DummyDataSource>()
    singleOf(::DummyHistoryDataSourceImpl).bind<DummyHistoryDataSource>()
    singleOf(::UserLocalDataSourceImpl).bind<UserLocalDataSource>()
    singleOf(::HomeRepositoryImpl).bind<HomeRepository>()
    singleOf(::HistoryRepositoryImpl).bind<HistoryRepository>()

    factory { AppPreferences(get()) }
    factory { HomeViewModel(get()) }
    factory { HistoryViewModel(get()) }
}