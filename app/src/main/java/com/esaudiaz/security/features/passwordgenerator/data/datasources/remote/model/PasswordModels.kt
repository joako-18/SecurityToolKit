package com.esaudiaz.security.features.passwordgenerator.data.datasources.remote.model

import com.google.gson.annotations.SerializedName

data class PasswordResponse(
    @SerializedName("code")
    val code: Int,
    @SerializedName("data")
    val data: PasswordData?,
    @SerializedName("message")
    val message: String?
)

data class PasswordData(
    @SerializedName("password")
    val password: String
)