package com.example.androidapp.presentation.decklist

import com.example.androidapp.domain.model.Deck

const val ALL_CATEGORIES = "All"

data class DeckListUiState(
    val loadState: DeckListLoadState = DeckListLoadState.Loading, // starts as Loading
    val searchQuery: String = "",
    val selectedCategory: String = ALL_CATEGORIES,
    val categories: List<String> = listOf(ALL_CATEGORIES),
    val favouriteIds: Set<Int> = emptySet()
)
sealed interface DeckListLoadState {
    data object Loading : DeckListLoadState
    data class Success(val decks: List<Deck>) : DeckListLoadState
    data class Error(val message: String) : DeckListLoadState
}
