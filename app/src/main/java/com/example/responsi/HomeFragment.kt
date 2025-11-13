package com.example.responsi

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.responsi.R
import com.google.android.material.floatingactionbutton.FloatingActionButton

class HomeFragment : Fragment() {

    private lateinit var rvNotes: RecyclerView
    private lateinit var adapter: NoteAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvNotes = view.findViewById(R.id.rv_notes)
        val fabAddNote: FloatingActionButton = view.findViewById(R.id.fab_add_note)


        setupRecyclerView()


        fabAddNote.setOnClickListener {
            startActivity(Intent(activity, AddNoteActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()

        adapter.notifyDataSetChanged()
    }

    private fun setupRecyclerView() {
        val noteList = NoteRepository.getAllNotes()
        adapter = NoteAdapter(noteList) { note ->

            val intent = Intent(activity, DetailActivity::class.java)

            intent.putExtra("EXTRA_TITLE", note.title)
            intent.putExtra("EXTRA_CONTENT", note.content)
            intent.putExtra("EXTRA_PRIORITY", note.priority)
            startActivity(intent)
        }

        rvNotes.layoutManager = LinearLayoutManager(activity)
        rvNotes.adapter = adapter
    }
}