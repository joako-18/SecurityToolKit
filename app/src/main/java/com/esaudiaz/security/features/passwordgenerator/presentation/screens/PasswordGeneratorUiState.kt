package com.esaudiaz.security.features.passwordgenerator.presentation.screens

import com.esaudiaz.security.features.passwordgenerator.domain.entities.GeneratedPassword

data class PasswordGeneratorUiState(
    val isLoading: Boolean = false,
    val generatedPassword: GeneratedPassword? = null,
    val error: String? = null,
    val length: Int = 8,
    val strength: Int = 3
)