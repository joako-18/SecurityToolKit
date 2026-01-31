package com.esaudiaz.security.core.network

import okhttp3.Interceptor
import okhttp3.Response

class RapidApiInterceptor(private val apiKey: String) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val original = chain.request()
        val host = original.url.host
        
        val request = original.newBuilder()
            .addHeader("x-rapidapi-key", apiKey)
            .addHeader("x-rapidapi-host", host)
            .build()
        
        return chain.proceed(request)
    }
}
