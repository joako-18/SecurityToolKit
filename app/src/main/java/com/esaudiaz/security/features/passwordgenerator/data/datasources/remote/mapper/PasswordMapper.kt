package com.esaudiaz.security.features.passwordgenerator.data.datasources.remote.mapper

import com.esaudiaz.security.features.passwordgenerator.data.datasources.remote.model.PasswordResponse
import com.esaudiaz.security.features.passwordgenerator.domain.entities.GeneratedPassword

fun PasswordResponse.toDomain(): GeneratedPassword {
    return GeneratedPassword(
        password = this.data?.password ?: "",
        length = this.data?.password?.length ?: 0,
        strength = 0
    )
}