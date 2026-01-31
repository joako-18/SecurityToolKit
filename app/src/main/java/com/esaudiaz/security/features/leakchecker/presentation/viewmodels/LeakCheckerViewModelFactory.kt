package com.esaudiaz.security.features.leakchecker.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.esaudiaz.security.features.leakchecker.domain.usecases.CheckLeaksUseCase

class LeakCheckerViewModelFactory(
    private val checkLeaksUseCase: CheckLeaksUseCase
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LeakCheckerViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return LeakCheckerViewModel(checkLeaksUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
