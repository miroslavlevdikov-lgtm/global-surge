package gbcorp.c242.globalsurge.hub.di

import gbcorp.c242.globalsurge.hub.data.repository.GLSRArticleRepository
import gbcorp.c242.globalsurge.hub.data.repository.GLSRPortfolioRepository
import gbcorp.c242.globalsurge.hub.ui.viewmodel.GLSRBookingViewModel
import gbcorp.c242.globalsurge.hub.ui.viewmodel.GLSRCheckoutViewModel
import gbcorp.c242.globalsurge.hub.ui.viewmodel.GLSROnboardingViewModel
import gbcorp.c242.globalsurge.hub.ui.viewmodel.GLSRPortfolioViewModel
import gbcorp.c242.globalsurge.hub.ui.viewmodel.GLSRServiceDetailsViewModel
import gbcorp.c242.globalsurge.hub.ui.viewmodel.GLSRServiceViewModel
import gbcorp.c242.globalsurge.hub.ui.viewmodel.GLSRSplashViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModule = module {
    single { GLSRArticleRepository() }
    single { GLSRPortfolioRepository() }

    viewModel {
        GLSRSplashViewModel(
            onboardingRepository = get()
        )
    }

    viewModel {
        GLSROnboardingViewModel(
            onboardingRepository = get()
        )
    }

    viewModel {
        GLSRPortfolioViewModel(
            portfolioRepository = get()
        )
    }

    viewModel {
        GLSRServiceViewModel(
            serviceRepository = get(),
            articleRepository = get()
        )
    }

    viewModel {
        GLSRServiceDetailsViewModel(
            serviceRepository = get()
        )
    }

    viewModel {
        GLSRBookingViewModel(
            bookingRepository = get(),
            serviceRepository = get(),
        )
    }

    viewModel {
        GLSRCheckoutViewModel(
            bookingRepository = get(),
            serviceRepository = get(),
        )
    }
}