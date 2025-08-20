package com.medprimetech.clean_noteapp.feature_note.domain.model

import androidx.compose.ui.graphics.Color
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.medprimetech.clean_noteapp.ui.theme.LightBlue
import com.medprimetech.clean_noteapp.ui.theme.LightGreen
import com.medprimetech.clean_noteapp.ui.theme.RedOrange
import com.medprimetech.clean_noteapp.ui.theme.RedPink
import com.medprimetech.clean_noteapp.ui.theme.Violet

@Entity(tableName = "note")
data class Note(
    val title : String,
    val content : String,
    val timestamp: Long,
    val color: Int,
    @PrimaryKey(autoGenerate = true) val id : Int
){
    companion object{
        val noteColors = listOf<Color>(RedOrange, LightBlue, LightGreen, RedPink, Violet)
    }
}