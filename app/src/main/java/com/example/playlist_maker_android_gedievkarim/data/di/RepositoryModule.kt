package com.example.playlist_maker_android_gedievkarim.data.di

import com.example.playlist_maker_android_gedievkarim.data.NetworkClient
import com.example.playlist_maker_android_gedievkarim.data.network.RetrofitNetworkClient
import com.example.playlist_maker_android_gedievkarim.data.network.TracksRepositoryImpl
import com.example.playlist_maker_android_gedievkarim.domain.api.TracksRepository
import org.koin.dsl.module

val repositoryModule = module {
    factory<NetworkClient> {
        RetrofitNetworkClient()
    }
    factory<TracksRepository> {
        TracksRepositoryImpl(get())
    }
}