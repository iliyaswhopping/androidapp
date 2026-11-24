package com.example.androidapp.di

import com.example.androidapp.Reminder.ReminderViewModel
import com.example.androidapp.data.repository.DeckRepositoryImpl
import com.example.androidapp.domain.repository.DeckRepository
import com.example.androidapp.presentation.decklist.DeckListViewModel
import com.example.androidapp.presentation.detail.DeckDetailViewModel
import com.example.androidapp.presentation.favourites.FavouritesViewModel
import org.koin.android.ext.koin.androidApplication
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single<DeckRepository> { DeckRepositoryImpl(get()) }

    viewModel { DeckListViewModel(get()) }
    viewModel { DeckDetailViewModel(savedStateHandle = get(), repository = get()) }
    viewModel { FavouritesViewModel(get()) }
    viewModel { ReminderViewModel(androidApplication()) }
}