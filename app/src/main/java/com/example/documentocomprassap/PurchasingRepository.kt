package com.example.documentocomprassap

class PurchasingRepository(
    private val dao: PurchasingDocumentDao,
    private val api: SapService
) {

    suspend fun carregarDocumentos(): List<PurchasingDocumentItem> {

        return try {
            //Busca no SAP
            val response = api.getPurchasingDocuments()
            val lista = response.d.results

            //Salva no banco local
            dao.insertAll(lista)

            //Retorna a lista
            lista
        } catch (e: Exception) {
            // Se falhar (offline), busca local
            dao.getAll()
        }

    }

    suspend fun atualizarDocumento(item: PurchasingDocumentItem) {
        dao.update(
            item.copy(
                alteradoLocalmente = true,
                pendenteSync = true
            )
        )
    }

}