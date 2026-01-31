package com.esaudiaz.security.features.leakchecker.presentation.screens

import com.esaudiaz.security.features.leakchecker.domain.entities.Leak

data class LeakCheckerUiState(
    val isLoading: Boolean = false,
    val leak: Leak? = null,
    val error: String? = null,
    val searchQuery: String = "",
    val hasSearched: Boolean = false
)