package com.example.documentocomprassap

import okhttp3.Credentials
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val username = "SPINANGE"
        val password = "Lit@Samuel2023"

        val credential = Credentials.basic(username, password)

        val request = chain.request().newBuilder()
            .addHeader("Authorization", credential)
            .addHeader("Accept", "application/json")
            .build()

        return chain.proceed(request)
    }
}