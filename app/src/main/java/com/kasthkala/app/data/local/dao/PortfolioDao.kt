package com.kasthkala.app.data.local.dao

import androidx.room.*
import com.kasthkala.app.data.local.entities.PortfolioEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PortfolioDao {
    @Query("SELECT * FROM portfolio ORDER BY createdAt DESC")
    fun getAllItems(): Flow<List<PortfolioEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertItem(item: PortfolioEntity)

    @Query("DELETE FROM portfolio WHERE id = :id")
    suspend fun deleteById(id: Int)
}
