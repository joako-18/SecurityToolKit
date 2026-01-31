package com.esaudiaz.security.features.leakchecker.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.esaudiaz.security.features.leakchecker.presentation.components.LeakCard
import com.esaudiaz.security.features.leakchecker.presentation.viewmodels.LeakCheckerViewModel
import com.esaudiaz.security.features.leakchecker.presentation.viewmodels.LeakCheckerViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LeakCheckerScreen(
    factory: LeakCheckerViewModelFactory
) {
    val viewModel: LeakCheckerViewModel = viewModel(factory = factory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Verificador de Filtraciones", fontWeight = FontWeight.Bold) }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = { viewModel.updateSearchQuery(it) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Email o usuario") },
                placeholder = { Text("ejemplo@correo.com") },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { viewModel.checkLeaks() },
                modifier = Modifier.fillMaxWidth(),
                enabled = !uiState.isLoading && uiState.searchQuery.isNotBlank()
            ) {
                Text(if (uiState.isLoading) "Buscando..." else "Verificar")
            }

            Spacer(modifier = Modifier.height(24.dp))

            Box(modifier = Modifier.fillMaxSize()) {
                when {
                    uiState.isLoading -> {
                        CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                    }
                    uiState.error != null -> {
                        Text(
                            text = uiState.error ?: "Error",
                            modifier = Modifier.align(Alignment.Center),
                            color = Color.Red
                        )
                    }
                    uiState.leak != null -> {
                        LeakCard(leak = uiState.leak!!)
                    }
                    uiState.hasSearched && uiState.leak == null -> {
                        Text(
                            text = "No se pudo verificar el email",
                            modifier = Modifier.align(Alignment.Center),
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }
        }
    }
}