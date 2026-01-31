package com.esaudiaz.security.features.leakchecker.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.esaudiaz.security.features.leakchecker.domain.entities.Leak

@Composable
fun LeakCard(
    leak: Leak,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (leak.isValid && !leak.isDisposable)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.errorContainer
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (leak.isValid) "✅ Email Válido" else "❌ Email Inválido",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = if (leak.isValid) Color(0xFF2E7D32) else MaterialTheme.colorScheme.error
                )

                Icon(
                    imageVector = if (leak.isValid) Icons.Default.CheckCircle else Icons.Default.Warning,
                    contentDescription = null,
                    tint = if (leak.isValid) Color(0xFF2E7D32) else MaterialTheme.colorScheme.error,
                    modifier = Modifier.size(32.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Divider()

            Spacer(modifier = Modifier.height(12.dp))

            InfoRow(label = "Email", value = leak.email)

            Spacer(modifier = Modifier.height(8.dp))

            InfoRow(label = "Dominio", value = leak.domain)

            Spacer(modifier = Modifier.height(8.dp))

            InfoRow(label = "Tipo", value = leak.domainType)

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "Categorización:",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CategoryChip(
                    label = "Personal",
                    isActive = leak.isPersonal,
                    color = Color(0xFF1976D2)
                )
                CategoryChip(
                    label = "Profesional",
                    isActive = leak.isProfessional,
                    color = Color(0xFF388E3C)
                )
                CategoryChip(
                    label = "Desechable",
                    isActive = leak.isDisposable,
                    color = Color(0xFFD32F2F)
                )
            }
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row {
        Text(
            text = "$label: ",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
private fun CategoryChip(
    label: String,
    isActive: Boolean,
    color: Color
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = if (isActive) color.copy(alpha = 0.2f) else Color.Gray.copy(alpha = 0.1f),
        border = if (isActive) androidx.compose.foundation.BorderStroke(1.dp, color) else null
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            style = MaterialTheme.typography.bodySmall,
            fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal,
            color = if (isActive) color else Color.Gray
        )
    }
}