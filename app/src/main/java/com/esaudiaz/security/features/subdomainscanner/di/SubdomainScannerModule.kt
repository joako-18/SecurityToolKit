package com.esaudiaz.security.features.subdomainscanner.di

import com.esaudiaz.security.core.di.AppContainer
import com.esaudiaz.security.features.subdomainscanner.domain.usecases.ScanSubdomainsUseCase
import com.esaudiaz.security.features.subdomainscanner.presentation.viewmodels.SubdomainScannerViewModelFactory

class SubdomainScannerModule(
    private val appContainer: AppContainer
) {

    private fun provideScanSubdomainsUseCase(): ScanSubdomainsUseCase {
        return ScanSubdomainsUseCase(appContainer.subdomainScannerRepository)
    }

    fun provideSubdomainScannerViewModelFactory(): SubdomainScannerViewModelFactory {
        return SubdomainScannerViewModelFactory(
            scanSubdomainsUseCase = provideScanSubdomainsUseCase()
        )
    }
}
