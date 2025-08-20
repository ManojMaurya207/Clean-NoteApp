package com.medprimetech.clean_noteapp.feature_note.domain.usecase

import com.medprimetech.clean_noteapp.feature_note.domain.model.Note
import com.medprimetech.clean_noteapp.feature_note.domain.repository.NoteRepository
import com.medprimetech.clean_noteapp.feature_note.domain.util.NoteOrder
import com.medprimetech.clean_noteapp.feature_note.domain.util.OrderType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetNote(
    private val repository: NoteRepository
) {
    operator fun invoke(
        noteOrder: NoteOrder = NoteOrder.Date(orderType = OrderType.Descending)
    ): Flow<List<Note>>{
        return repository.getNodes().map { notes ->
            when(noteOrder.orderType){
                OrderType.Ascending -> {
                    when(noteOrder){
                        is NoteOrder.Date ->{
                            notes.sortedBy { it.timestamp}
                        }
                        is NoteOrder.Title -> {
                            notes.sortedBy { it.title.lowercase()}
                        }
                    }
                }
                OrderType.Descending -> {
                    when(noteOrder){
                        is NoteOrder.Date ->{
                            notes.sortedByDescending { it.timestamp}
                        }
                        is NoteOrder.Title -> {
                            notes.sortedByDescending { it.title.lowercase()}
                        }
                    }
                }
            }
        }
    }
}