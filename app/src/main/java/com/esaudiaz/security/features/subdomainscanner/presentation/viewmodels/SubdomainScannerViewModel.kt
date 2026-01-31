package com.esaudiaz.security.features.subdomainscanner.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.esaudiaz.security.features.subdomainscanner.domain.usecases.ScanSubdomainsUseCase
import com.esaudiaz.security.features.subdomainscanner.presentation.screens.SubdomainScannerUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SubdomainScannerViewModel(
    private val scanSubdomainsUseCase: ScanSubdomainsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(SubdomainScannerUiState())
    val uiState = _uiState.asStateFlow()

    fun updateDomain(domain: String) {
        _uiState.update { it.copy(domain = domain) }
    }

    fun scanSubdomains() {
        val domain = _uiState.value.domain

        _uiState.update { it.copy(isLoading = true, error = null) }

        viewModelScope.launch {
            val result = scanSubdomainsUseCase(domain)
            _uiState.update { currentState ->
                result.fold(
                    onSuccess = { scanResult ->
                        currentState.copy(
                            isLoading = false,
                            scanResult = scanResult,
                            hasScanned = true
                        )
                    },
                    onFailure = { error ->
                        currentState.copy(
                            isLoading = false,
                            error = error.message ?: "Error al escanear subdominios",
                            hasScanned = true
                        )
                    }
                )
            }
        }
    }
}
