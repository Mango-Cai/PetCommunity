package com.example.petcommunity.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.petcommunity.data.local.dao.PostDao
import com.example.petcommunity.data.local.dao.UserDao
import com.example.petcommunity.data.local.dao.ProductDao
import com.example.petcommunity.data.local.entities.PostEntity
import com.example.petcommunity.data.local.entities.UserEntity
import com.example.petcommunity.data.local.entities.ProductEntity

@Database(
    entities = [PostEntity::class, UserEntity::class, ProductEntity::class],
    version = 1,
    exportSchema = false
)
abstract class PetDatabase : RoomDatabase() {
    abstract fun postDao(): PostDao
    abstract fun userDao(): UserDao
    abstract fun productDao(): ProductDao

    companion object {
        @Volatile
        private var INSTANCE: PetDatabase? = null

        fun getDatabase(context: Context): PetDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    PetDatabase::class.java,
                    "pet_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}