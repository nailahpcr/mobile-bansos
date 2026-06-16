package com.example.doraapps.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface BansosDao {
    @Query("SELECT * FROM bansos_table")
    fun getAllBansos(): List<BansosEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertAll(bansos: List<BansosEntity>)

    @Delete
    fun deleteBansos(bansos: BansosEntity)
}

@Dao
interface AduanDao {
    @Query("SELECT * FROM aduan_table ORDER BY timestamp DESC")
    fun getAllAduan(): List<AduanEntity>

    @Insert
    fun insertAduan(aduan: AduanEntity)

    @Delete
    fun deleteAduan(aduan: AduanEntity)
}

@Dao
interface NoteDao {
    @Query("SELECT * FROM notes_table ORDER BY createdAt DESC")
    fun getAllNotes(): List<NoteEntity>

    @Insert
    fun insertNote(note: NoteEntity)

    @Delete
    fun deleteNote(note: NoteEntity)
}