package gbcorp.c242.globalsurge.hub.di

import gbcorp.c242.globalsurge.hub.data.repository.GLSRBookingRepository
import gbcorp.c242.globalsurge.hub.data.repository.GLSROnboardingRepository
import gbcorp.c242.globalsurge.hub.data.repository.GLSRServiceRepository
import org.koin.core.qualifier.named
import org.koin.dsl.module

val dataModule = module {
    includes(databaseModule, dataStoreModule)

    single {
        GLSROnboardingRepository(
            onboardingDataStoreManager = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }

    single { GLSRServiceRepository() }

    single {
        GLSRBookingRepository(
            bookingDao = get(),
            coroutineDispatcher = get(named("IO"))
        )
    }
}