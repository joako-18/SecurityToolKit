package com.esaudiaz.security.features.leakchecker.domain.repositories

import com.esaudiaz.security.features.leakchecker.domain.entities.Leak

interface LeakCheckerRepository {
    suspend fun checkEmail(email: String): Leak
}