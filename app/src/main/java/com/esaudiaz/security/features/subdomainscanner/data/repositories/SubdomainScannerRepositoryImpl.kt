package com.esaudiaz.security.features.subdomainscanner.data.repositories

import com.esaudiaz.security.core.network.SubdomainScannerApi
import com.esaudiaz.security.features.subdomainscanner.domain.entities.SubdomainScanResult
import com.esaudiaz.security.features.subdomainscanner.domain.repositories.SubdomainScannerRepository

class SubdomainScannerRepositoryImpl(
    private val api: SubdomainScannerApi
) : SubdomainScannerRepository {

    override suspend fun scanSubdomains(domain: String): SubdomainScanResult {
        val subdomains = api.scanSubdomains(domain)

        return SubdomainScanResult(
            domain = domain,
            subdomains = subdomains,
            total = subdomains.size
        )
    }
}