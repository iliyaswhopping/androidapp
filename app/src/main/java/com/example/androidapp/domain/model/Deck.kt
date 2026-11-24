package com.example.androidapp.domain.model

data class Flashcard(
    val front: String,
    val back: String
)

data class Deck(
    val id: Int,
    val title: String,
    val category: String,
    val emoji: String,
    val description: String,
    val cards: List<Flashcard>
)
