package com.medprimetech.clean_noteapp.feature_note.domain.usecase

import com.medprimetech.clean_noteapp.feature_note.domain.model.Note
import com.medprimetech.clean_noteapp.feature_note.domain.repository.NoteRepository

class DeleteNote(
    val repository: NoteRepository
) {

    suspend operator fun invoke(note: Note){
        repository.deleteNote(note)
    }
}