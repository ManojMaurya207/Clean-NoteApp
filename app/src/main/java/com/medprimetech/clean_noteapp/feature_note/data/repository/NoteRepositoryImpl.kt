package com.medprimetech.clean_noteapp.feature_note.data.repository

import com.medprimetech.clean_noteapp.feature_note.data.data_source.NoteDao
import com.medprimetech.clean_noteapp.feature_note.domain.model.Note
import com.medprimetech.clean_noteapp.feature_note.domain.repository.NoteRepository
import kotlinx.coroutines.flow.Flow
import org.w3c.dom.Node

class NoteRepositoryImpl(
    private  val dao: NoteDao
): NoteRepository {
    override fun getNodes(): Flow<List<Note>> {
        return dao.getNotes()
    }

    override suspend fun getNoteById(id: Int): Note? {
        return dao.getNoteById(id)
    }

    override suspend fun insertNote(note: Note) {
        return dao.insertNote(note)
    }

    override suspend fun deleteNote(note: Note) {
        return dao.deleteNote(note)
    }
}