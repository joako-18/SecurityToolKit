package com.esaudiaz.security.features.subdomainscanner.domain.usecases

import com.esaudiaz.security.features.subdomainscanner.domain.entities.SubdomainScanResult
import com.esaudiaz.security.features.subdomainscanner.domain.repositories.SubdomainScannerRepository

class ScanSubdomainsUseCase(
    private val repository: SubdomainScannerRepository
) {

    suspend operator fun invoke(domain: String): Result<SubdomainScanResult> {
        return try {
            if (domain.isBlank()) {
                return Result.failure(Exception("El dominio no puede estar vacío"))
            }

            val result = repository.scanSubdomains(domain)

            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
