package com.dev.sarfi.notesapp.viewmodel



import android.app.Application
import androidx.lifecycle.*
import com.dev.sarfi.notesapp.data.NoteDatabase
import com.dev.sarfi.notesapp.model.Note
import com.dev.sarfi.notesapp.repository.NoteRepository
import kotlinx.coroutines.launch

class NoteViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: NoteRepository
    val allNotes: LiveData<List<Note>>

    init {
        val dao = NoteDatabase.getDatabase(application).getNoteDao()
        repository = NoteRepository(dao)
        allNotes = repository.allNotes.asLiveData() // Flow ko LiveData mein convert kia
    }

    fun insert(note: Note) = viewModelScope.launch { repository.insert(note) }
    fun update(note: Note) = viewModelScope.launch { repository.update(note) }
    fun delete(note: Note) = viewModelScope.launch { repository.delete(note) }


    fun searchNotes(query: String): LiveData<List<Note>> {
        // Android SQL mein % wildcard ka kaam karta hai (e.g., "%apple%" se 'apple' wali saari notes milengi)
        val searchQuery = "%$query%"
        return repository.searchNotes(searchQuery).asLiveData()
    }
}