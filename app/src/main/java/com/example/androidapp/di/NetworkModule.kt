package com.example.androidapp.di

import com.example.androidapp.data.remote.FlashDeckApi
import okhttp3.OkHttpClient
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val networkModule = module {
    single {
        OkHttpClient.Builder().build()
    }
    single {
        Retrofit.Builder()
            .baseUrl("https://raw.githubusercontent.com/iliyaswhopping/androidapp/main/")
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    single { get<Retrofit>().create(FlashDeckApi::class.java) }
}