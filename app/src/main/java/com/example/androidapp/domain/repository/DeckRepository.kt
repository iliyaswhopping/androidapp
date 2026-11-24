package com.example.androidapp.domain.repository

import com.example.androidapp.domain.model.Deck
import kotlinx.coroutines.flow.StateFlow

interface DeckRepository {

    val favouriteIds: StateFlow<Set<Int>>

    suspend fun getDecks(): List<Deck>

    suspend fun getDeck(id: Int): Deck?

    fun toggleFavourite(deckId: Int)
}
