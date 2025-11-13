package com.example.responsi

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.responsi.R

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val tvTitle: TextView = findViewById(R.id.tv_detail_title)
        val tvPriority: TextView = findViewById(R.id.tv_detail_priority)
        val tvContent: TextView = findViewById(R.id.tv_detail_content)

        val title = intent.getStringExtra("EXTRA_TITLE")
        val content = intent.getStringExtra("EXTRA_CONTENT")
        val priority = intent.getStringExtra("EXTRA_PRIORITY")

        tvTitle.text = title
        tvContent.text = content
        tvPriority.text = getString(R.string.label_prioritas_detail, priority)
    }
}