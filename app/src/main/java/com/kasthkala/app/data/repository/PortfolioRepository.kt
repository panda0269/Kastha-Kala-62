package com.kasthkala.app.data.repository

import com.kasthkala.app.data.local.dao.PortfolioDao
import com.kasthkala.app.data.local.entities.PortfolioEntity
import kotlinx.coroutines.flow.Flow

class PortfolioRepository(private val dao: PortfolioDao) {
    fun getAllItems(): Flow<List<PortfolioEntity>> = dao.getAllItems()
    suspend fun addItem(item: PortfolioEntity) = dao.insertItem(item)
    suspend fun deleteById(id: Int) = dao.deleteById(id)
}
