package com.esaudiaz.security.features.passwordgenerator.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.esaudiaz.security.features.passwordgenerator.domain.usecases.GeneratePasswordUseCase
import com.esaudiaz.security.features.passwordgenerator.presentation.screens.PasswordGeneratorUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PasswordGeneratorViewModel(
    private val generatePasswordUseCase: GeneratePasswordUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(PasswordGeneratorUiState())
    val uiState = _uiState.asStateFlow()

    fun updateLength(length: Int) {
        _uiState.update { it.copy(length = length) }
    }

    fun updateStrength(strength: Int) {
        _uiState.update { it.copy(strength = strength) }
    }

    fun generatePassword() {
        val length = _uiState.value.length
        val strength = _uiState.value.strength

        _uiState.update { it.copy(isLoading = true, error = null) }

        viewModelScope.launch {
            val result = generatePasswordUseCase(length, strength)
            _uiState.update { currentState ->
                result.fold(
                    onSuccess = { password ->
                        currentState.copy(
                            isLoading = false,
                            generatedPassword = password
                        )
                    },
                    onFailure = { error ->
                        currentState.copy(
                            isLoading = false,
                            error = error.message ?: "Error al generar contraseña"
                        )
                    }
                )
            }
        }
    }
}
