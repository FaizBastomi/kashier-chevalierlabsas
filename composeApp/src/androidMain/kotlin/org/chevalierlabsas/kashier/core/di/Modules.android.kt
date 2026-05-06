package org.chevalierlabsas.kashier.core.di

import io.ktor.client.*
import io.ktor.client.engine.okhttp.*
import org.chevalierlabsas.kashier.core.network.HttpClientFactory
import org.chevalierlabsas.kashier.core.preferences.createDataStore
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.dsl.module

actual val platformModules: Module
    get() = module {
        single { createDataStore(androidContext()) }
        single<HttpClient> { HttpClientFactory.create(OkHttp.create()) }
        single { createDataStore(androidContext()) }
    }