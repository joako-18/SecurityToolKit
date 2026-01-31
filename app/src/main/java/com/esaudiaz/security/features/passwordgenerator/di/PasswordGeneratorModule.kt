package com.esaudiaz.security.features.passwordgenerator.di

import com.esaudiaz.security.core.di.AppContainer
import com.esaudiaz.security.features.passwordgenerator.domain.usecases.GeneratePasswordUseCase
import com.esaudiaz.security.features.passwordgenerator.presentation.viewmodels.PasswordGeneratorViewModelFactory

class PasswordGeneratorModule(
    private val appContainer: AppContainer
) {

    private fun provideGeneratePasswordUseCase(): GeneratePasswordUseCase {
        return GeneratePasswordUseCase(appContainer.passwordGeneratorRepository)
    }

    fun providePasswordGeneratorViewModelFactory(): PasswordGeneratorViewModelFactory {
        return PasswordGeneratorViewModelFactory(
            generatePasswordUseCase = provideGeneratePasswordUseCase()
        )
    }
}
