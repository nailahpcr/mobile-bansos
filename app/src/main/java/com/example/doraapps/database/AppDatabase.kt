package com.example.doraapps.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [BansosEntity::class, NoteEntity::class, AduanEntity::class], version = 4, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun bansosDao(): BansosDao
    abstract fun noteDao(): NoteDao
    abstract fun aduanDao(): AduanDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "dora_database"
                )
                .fallbackToDestructiveMigration() // Menghapus data lama jika struktur tabel berubah (versi naik)
                .allowMainThreadQueries()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}