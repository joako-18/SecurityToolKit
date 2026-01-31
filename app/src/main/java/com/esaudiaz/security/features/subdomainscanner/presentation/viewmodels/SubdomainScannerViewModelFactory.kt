package com.esaudiaz.security.features.subdomainscanner.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.esaudiaz.security.features.subdomainscanner.domain.usecases.ScanSubdomainsUseCase

class SubdomainScannerViewModelFactory(
    private val scanSubdomainsUseCase: ScanSubdomainsUseCase
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SubdomainScannerViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return SubdomainScannerViewModel(scanSubdomainsUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
