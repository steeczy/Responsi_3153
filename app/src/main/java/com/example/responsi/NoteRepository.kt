package com.example.responsi

object NoteRepository {

    private val noteList = ArrayList<Note>()

    fun addNote(note: Note) {
        noteList.add(note)
    }

    fun getAllNotes(): List<Note> {
        return noteList
    }


    fun getNoteByIndex(index: Int): Note? {
        if (index < 0 || index >= noteList.size) {
            return null
        }
        return noteList[index]
    }
}