package com.esaudiaz.security.features.leakchecker.data.repositories

import com.esaudiaz.security.core.network.LeakInsightApi
import com.esaudiaz.security.features.leakchecker.data.datasources.remote.mapper.toDomain
import com.esaudiaz.security.features.leakchecker.domain.entities.Leak
import com.esaudiaz.security.features.leakchecker.domain.repositories.LeakCheckerRepository

class LeakCheckerRepositoryImpl(
    private val api: LeakInsightApi
) : LeakCheckerRepository {

    override suspend fun checkEmail(email: String): Leak {
        val response = api.checkEmail(email)
        return response.toDomain()
    }
}