package com.example.responsi

import java.io.Serializable

data class Note(
    val title: String,
    val content: String,
    val priority: String
) : Serializable