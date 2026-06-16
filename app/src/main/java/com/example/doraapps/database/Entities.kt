package com.example.doraapps.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bansos_table")
data class BansosEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val imageUrl: String,
    val title: String,
    val description: String
)

@Entity(tableName = "aduan_table")
data class AduanEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val subject: String,
    val message: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "notes_table")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val content: String,
    val createdAt: Long = System.currentTimeMillis()
)