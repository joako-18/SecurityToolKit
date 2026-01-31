package com.esaudiaz.security.features.leakchecker.domain.entities

data class Leak(
    val email: String,
    val isValid: Boolean,
    val domain: String,
    val domainType: String,
    val isDisposable: Boolean,
    val isPersonal: Boolean,
    val isProfessional: Boolean
)