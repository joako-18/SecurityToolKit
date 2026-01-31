package com.esaudiaz.security.features.passwordgenerator.data.repositories

import com.esaudiaz.security.core.network.PasswordGeneratorApi
import com.esaudiaz.security.features.passwordgenerator.data.datasources.remote.mapper.toDomain
import com.esaudiaz.security.features.passwordgenerator.domain.entities.GeneratedPassword
import com.esaudiaz.security.features.passwordgenerator.domain.repositories.PasswordGeneratorRepository

class PasswordGeneratorRepositoryImpl(
    private val api: PasswordGeneratorApi
) : PasswordGeneratorRepository {

    override suspend fun generatePassword(length: Int, strength: Int): GeneratedPassword {
        val response = api.generatePassword(length, strength)
        val generatedPassword = response.toDomain()

        return generatedPassword.copy(
            length = length,
            strength = strength
        )
    }
}