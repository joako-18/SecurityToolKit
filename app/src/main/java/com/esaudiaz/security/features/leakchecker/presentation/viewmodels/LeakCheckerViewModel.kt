package com.esaudiaz.security.features.leakchecker.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.esaudiaz.security.features.leakchecker.domain.usecases.CheckLeaksUseCase
import com.esaudiaz.security.features.leakchecker.presentation.screens.LeakCheckerUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LeakCheckerViewModel(
    private val checkLeaksUseCase: CheckLeaksUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(LeakCheckerUiState())
    val uiState = _uiState.asStateFlow()

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun checkLeaks() {
        val query = _uiState.value.searchQuery

        _uiState.update { it.copy(isLoading = true, error = null) }

        viewModelScope.launch {
            val result = checkLeaksUseCase(query)
            _uiState.update { currentState ->
                result.fold(
                    onSuccess = { leak ->
                        currentState.copy(
                            isLoading = false,
                            leak = leak,
                            hasSearched = true,
                            error = null
                        )
                    },
                    onFailure = { error ->
                        currentState.copy(
                            isLoading = false,
                            error = error.message ?: "Error desconocido",
                            hasSearched = true,
                            leak = null
                        )
                    }
                )
            }
        }
    }
}