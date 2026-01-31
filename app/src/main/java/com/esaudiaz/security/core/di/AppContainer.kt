package com.esaudiaz.security.core.di

import android.content.Context
import com.esaudiaz.security.core.network.LeakInsightApi
import com.esaudiaz.security.core.network.PasswordGeneratorApi
import com.esaudiaz.security.core.network.RapidApiInterceptor
import com.esaudiaz.security.core.network.SubdomainScannerApi
import com.esaudiaz.security.features.leakchecker.data.repositories.LeakCheckerRepositoryImpl
import com.esaudiaz.security.features.leakchecker.domain.repositories.LeakCheckerRepository
import com.esaudiaz.security.features.passwordgenerator.data.repositories.PasswordGeneratorRepositoryImpl
import com.esaudiaz.security.features.passwordgenerator.domain.repositories.PasswordGeneratorRepository
import com.esaudiaz.security.features.subdomainscanner.data.repositories.SubdomainScannerRepositoryImpl
import com.esaudiaz.security.features.subdomainscanner.domain.repositories.SubdomainScannerRepository
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

class AppContainer(context: Context) {

    private val rapidApiKey = "db8af02df2msh5167fd49df45659p192ea3jsn5409560d9dcf"

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val retryInterceptor = Interceptor { chain ->
        var request = chain.request()
        var response = chain.proceed(request)
        var tryCount = 0
        val maxRetries = 3

        while (!response.isSuccessful && response.code == 429 && tryCount < maxRetries) {
            tryCount++
            response.close()

            Thread.sleep((1000 * tryCount * 2).toLong())

            response = chain.proceed(request)
        }

        response
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(retryInterceptor)
        .addInterceptor(RapidApiInterceptor(rapidApiKey))
        .addInterceptor(loggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

    private val leakInsightRetrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://email-checker23.p.rapidapi.com/")
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val leakInsightApi: LeakInsightApi by lazy {
        leakInsightRetrofit.create(LeakInsightApi::class.java)
    }

    val leakCheckerRepository: LeakCheckerRepository by lazy {
        LeakCheckerRepositoryImpl(leakInsightApi)
    }

    private val passwordGeneratorRetrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://random-password-generator6.p.rapidapi.com/")
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val passwordGeneratorApi: PasswordGeneratorApi by lazy {
        passwordGeneratorRetrofit.create(PasswordGeneratorApi::class.java)
    }

    val passwordGeneratorRepository: PasswordGeneratorRepository by lazy {
        PasswordGeneratorRepositoryImpl(passwordGeneratorApi)
    }

    private val subdomainScannerRetrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://subdomain-scan1.p.rapidapi.com/")
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val subdomainScannerApi: SubdomainScannerApi by lazy {
        subdomainScannerRetrofit.create(SubdomainScannerApi::class.java)
    }

    val subdomainScannerRepository: SubdomainScannerRepository by lazy {
        SubdomainScannerRepositoryImpl(subdomainScannerApi)
    }
}