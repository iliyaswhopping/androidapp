package com.example.androidapp.presentation

import java.io.IOException
fun Throwable.toUserMessage(): String = when (this) {
    is IOException -> "No internet connection. Check Wi-Fi and try again."
    else -> "Could not load decks (${message ?: "unknown error"})."
}
