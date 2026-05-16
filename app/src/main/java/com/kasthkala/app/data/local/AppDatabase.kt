package com.kasthkala.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.kasthkala.app.data.local.dao.PortfolioDao
import com.kasthkala.app.data.local.dao.QuoteDao
import com.kasthkala.app.data.local.entities.PortfolioEntity
import com.kasthkala.app.data.local.entities.QuoteEntity

@Database(
    entities = [QuoteEntity::class, PortfolioEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun quoteDao(): QuoteDao
    abstract fun portfolioDao(): PortfolioDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "kasthkala_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
