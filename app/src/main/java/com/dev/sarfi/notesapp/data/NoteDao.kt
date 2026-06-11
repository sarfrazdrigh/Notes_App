package com.dev.sarfi.notesapp.data



import androidx.room.*
import com.dev.sarfi.notesapp.model.Note
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(note: Note)

    @Update
    suspend fun update(note: Note)

    @Delete
    suspend fun delete(note: Note)

    @Query("SELECT * FROM notes_table ORDER BY timestamp DESC")
    fun getAllNotes(): Flow<List<Note>> // Flow real-time updates deta hai jab data change ho


    @Query("SELECT * FROM notes_table WHERE title LIKE :searchQuery OR content LIKE :searchQuery ORDER BY timestamp DESC")
    fun searchNotes(searchQuery: String): Flow<List<Note>>
}

