package com.esaudiaz.security.features.passwordgenerator.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.esaudiaz.security.features.passwordgenerator.domain.usecases.GeneratePasswordUseCase

class PasswordGeneratorViewModelFactory(
    private val generatePasswordUseCase: GeneratePasswordUseCase
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PasswordGeneratorViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PasswordGeneratorViewModel(generatePasswordUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
