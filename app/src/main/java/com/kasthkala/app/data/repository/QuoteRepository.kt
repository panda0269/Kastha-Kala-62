package com.kasthkala.app.data.repository

import com.kasthkala.app.data.local.dao.QuoteDao
import com.kasthkala.app.data.local.entities.QuoteEntity
import kotlinx.coroutines.flow.Flow

class QuoteRepository(private val dao: QuoteDao) {
    fun getAllQuotes(): Flow<List<QuoteEntity>> = dao.getAllQuotes()
    suspend fun saveQuote(quote: QuoteEntity) = dao.insertQuote(quote)
    suspend fun deleteById(id: Int) = dao.deleteById(id)
}
