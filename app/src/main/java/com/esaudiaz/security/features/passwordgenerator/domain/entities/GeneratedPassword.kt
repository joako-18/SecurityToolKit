package com.esaudiaz.security.features.passwordgenerator.domain.entities

data class GeneratedPassword(
    val password: String,
    val length: Int,
    val strength: Int
)
