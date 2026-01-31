package com.esaudiaz.security.features.subdomainscanner.domain.entities

data class SubdomainScanResult(
    val domain: String,
    val subdomains: List<String>,
    val total: Int
)