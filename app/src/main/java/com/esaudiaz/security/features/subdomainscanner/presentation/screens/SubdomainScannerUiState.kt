package com.esaudiaz.security.features.subdomainscanner.presentation.screens

import com.esaudiaz.security.features.subdomainscanner.domain.entities.SubdomainScanResult

data class SubdomainScannerUiState(
    val isLoading: Boolean = false,
    val scanResult: SubdomainScanResult? = null,
    val error: String? = null,
    val domain: String = "",
    val hasScanned: Boolean = false
)
