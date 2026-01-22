package com.example.documentocomprassap

import retrofit2.http.GET

interface SapService {

    @GET("ZSMPCDS_C_PURCHASEDOCUMENT_CDS/ZSMPCDS_C_PURCHASEDOCUMENT")
    suspend fun getPurchasingDocuments(): PurchasingDocumentResponse

}