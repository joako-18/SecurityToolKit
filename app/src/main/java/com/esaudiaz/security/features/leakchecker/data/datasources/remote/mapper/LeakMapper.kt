package com.esaudiaz.security.features.leakchecker.data.datasources.remote.mapper

import com.esaudiaz.security.features.leakchecker.data.datasources.remote.model.LeakResponse
import com.esaudiaz.security.features.leakchecker.domain.entities.Leak

fun LeakResponse.toDomain(): Leak {
    return Leak(
        email = this.email,
        isValid = this.validity,
        domain = this.domain,
        domainType = when (this.domainType.lowercase()) {
            "personal" -> "Personal"
            "professional" -> "Profesional"
            "disposable" -> "Desechable"
            else -> this.domainType
        },
        isDisposable = this.categorization.disposable,
        isPersonal = this.categorization.personal,
        isProfessional = this.categorization.professional
    )
}