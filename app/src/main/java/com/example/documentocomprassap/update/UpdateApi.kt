package com.example.documentocomprassap.update

import retrofit2.http.GET

//Interface para uso do retrofit, buscar arquivo version.json
interface UpdateApi {

    @GET("PinangeMoratto/Documento-de-Compras/main/version.json")
    suspend fun getLatestVersion(): AppVersion

}