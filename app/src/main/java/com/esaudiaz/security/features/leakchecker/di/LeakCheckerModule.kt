package com.esaudiaz.security.features.leakchecker.di

import com.esaudiaz.security.core.di.AppContainer
import com.esaudiaz.security.features.leakchecker.domain.usecases.CheckLeaksUseCase
import com.esaudiaz.security.features.leakchecker.presentation.viewmodels.LeakCheckerViewModelFactory

class LeakCheckerModule(
    private val appContainer: AppContainer
) {

    private fun provideCheckLeaksUseCase(): CheckLeaksUseCase {
        return CheckLeaksUseCase(appContainer.leakCheckerRepository)
    }

    fun provideLeakCheckerViewModelFactory(): LeakCheckerViewModelFactory {
        return LeakCheckerViewModelFactory(
            checkLeaksUseCase = provideCheckLeaksUseCase()
        )
    }
}
