package com.esaudiaz.security.features.passwordgenerator.domain.repositories

import com.esaudiaz.security.features.passwordgenerator.domain.entities.GeneratedPassword

interface PasswordGeneratorRepository {
    suspend fun generatePassword(length: Int, strength: Int): GeneratedPassword
}
