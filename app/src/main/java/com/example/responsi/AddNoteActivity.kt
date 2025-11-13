package com.example.responsi

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.responsi.R

class AddNoteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_note)

        val etTitle: EditText = findViewById(R.id.et_title)
        val etContent: EditText = findViewById(R.id.et_content)
        val rgPriority: RadioGroup = findViewById(R.id.rg_priority)
        val btnSave: Button = findViewById(R.id.btn_save)

        btnSave.setOnClickListener {
            val title = etTitle.text.toString()
            val content = etContent.text.toString()

            val selectedRadioId = rgPriority.checkedRadioButtonId
            val selectedRadioButton: RadioButton = findViewById(selectedRadioId)
            val priority = selectedRadioButton.text.toString()

            if (title.isEmpty() || content.isEmpty()) {
                Toast.makeText(this, getString(R.string.error_kosong), Toast.LENGTH_SHORT).show()
            } else {
                val newNote = Note(title, content, priority)
                NoteRepository.addNote(newNote)
                finish()
            }
        }
    }
}