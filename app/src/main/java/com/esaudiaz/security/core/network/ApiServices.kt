package com.esaudiaz.security.core.network

import com.esaudiaz.security.features.leakchecker.data.datasources.remote.model.LeakResponse
import com.esaudiaz.security.features.passwordgenerator.data.datasources.remote.model.PasswordResponse
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface LeakInsightApi {
    @POST("/emailcheck/api/checkEmail")
    @FormUrlEncoded
    suspend fun checkEmail(
        @Field("email") email: String
    ): LeakResponse
}

interface PasswordGeneratorApi {
    @GET("/")
    suspend fun generatePassword(
        @Query("length") length: Int = 10,
        @Query("strength") strength: Int = 4
    ): PasswordResponse
}

interface SubdomainScannerApi {
    @GET("/")
    suspend fun scanSubdomains(
        @Query("domain") domain: String
    ): List<String>
}