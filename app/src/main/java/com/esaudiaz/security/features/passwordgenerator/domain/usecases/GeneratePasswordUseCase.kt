package com.esaudiaz.security.features.passwordgenerator.domain.usecases

import com.esaudiaz.security.features.passwordgenerator.domain.entities.GeneratedPassword
import com.esaudiaz.security.features.passwordgenerator.domain.repositories.PasswordGeneratorRepository

class GeneratePasswordUseCase(
    private val repository: PasswordGeneratorRepository
) {

    suspend operator fun invoke(length: Int = 8, strength: Int = 3): Result<GeneratedPassword> {
        return try {
            val validLength = when {
                length < 6 -> 6
                length > 32 -> 32
                else -> length
            }

            val validStrength = when {
                strength < 0 -> 0
                strength > 4 -> 3
                else -> strength
            }

            val password = repository.generatePassword(validLength, validStrength)

            if (password.password.isBlank()) {
                Result.failure(Exception("No se pudo generar la contraseña"))
            } else {
                Result.success(password)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}