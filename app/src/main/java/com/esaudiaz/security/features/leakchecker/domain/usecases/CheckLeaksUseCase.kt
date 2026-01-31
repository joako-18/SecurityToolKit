package com.esaudiaz.security.features.leakchecker.domain.usecases

import com.esaudiaz.security.features.leakchecker.domain.entities.Leak
import com.esaudiaz.security.features.leakchecker.domain.repositories.LeakCheckerRepository


class CheckLeaksUseCase(
    private val repository: LeakCheckerRepository
) {

    suspend operator fun invoke(email: String): Result<Leak> {
        return try {
            if (email.isBlank()) {
                return Result.failure(Exception("El email no puede estar vacío"))
            }

            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                return Result.failure(Exception("El formato del email no es válido"))
            }

            val result = repository.checkEmail(email)

            Result.success(result)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}