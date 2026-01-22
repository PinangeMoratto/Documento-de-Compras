package com.example.documentocomprassap

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface PurchasingDocumentDao {

    @Query("SELECT * FROM purchasing_document")
    suspend fun getAll(): List<PurchasingDocumentItem>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(list: List<PurchasingDocumentItem>)

    @Update
    suspend fun update(item: PurchasingDocumentItem)

    @Query("SELECT * FROM purchasing_document WHERE pendenteSync = 1")
    suspend fun getPendentesSync(): List<PurchasingDocumentItem>

}