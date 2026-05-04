package gbcorp.c242.globalsurge.hub.di

import gbcorp.c242.globalsurge.hub.data.datastore.OnboardingDataStoreManager
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val dataStoreModule = module {
    single { OnboardingDataStoreManager(androidContext()) }
}