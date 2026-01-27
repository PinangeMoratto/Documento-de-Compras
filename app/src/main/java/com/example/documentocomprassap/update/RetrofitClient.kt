package com.example.documentocomprassap.update

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

//Classe responsável por fazer a conexão com a API github e trazer as informações do arquivo version.json
object RetrofitClient {

    private const val BASE_URL = "https://raw.githubusercontent.com/"

    val api: UpdateApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(UpdateApi::class.java)
    }

}