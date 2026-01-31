package com.esaudiaz.security.features.subdomainscanner.domain.repositories

import com.esaudiaz.security.features.subdomainscanner.domain.entities.SubdomainScanResult

interface SubdomainScannerRepository {
    suspend fun scanSubdomains(domain: String): SubdomainScanResult
}