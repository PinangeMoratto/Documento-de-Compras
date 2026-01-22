package com.example.documentocomprassap

import androidx.room.Entity
import androidx.room.PrimaryKey

class PurchasingDocumentResponse(val d: PurchasingDocumentResults)

data class PurchasingDocumentResults(
    val results: List<PurchasingDocumentItem>
)

@Entity(tableName = "purchasing_document")
data class PurchasingDocumentItem(

    @PrimaryKey
    val PurchasingDocument: String,

    // Controle offline
    val alteradoLocalmente: Boolean = false,
    val pendenteSync: Boolean = false

)

