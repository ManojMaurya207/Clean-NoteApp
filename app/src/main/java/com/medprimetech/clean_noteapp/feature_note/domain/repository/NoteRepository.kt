package com.medprimetech.clean_noteapp.feature_note.domain.repository

import com.medprimetech.clean_noteapp.feature_note.domain.model.Note
import kotlinx.coroutines.flow.Flow
import org.w3c.dom.Node

interface NoteRepository {

    fun getNodes(): Flow<List<Note>>

    suspend fun getNoteById(id : Int) : Note?

    suspend fun insertNote(note: Note)

    suspend fun deleteNote(note: Note)
}