package com.example.playlist_maker_android_gedievkarim

import com.example.playlist_maker_android_gedievkarim.data.network.RetrofitNetworkClient
import com.example.playlist_maker_android_gedievkarim.data.network.TracksRepositoryImpl
import com.example.playlist_maker_android_gedievkarim.domain.api.TrackSearchInteractor
import com.example.playlist_maker_android_gedievkarim.domain.api.TracksRepository
import com.example.playlist_maker_android_gedievkarim.domain.impl.TrackSearchInteractorImpl

object Creator {
    private fun getTracksRepository(): TracksRepository {
        return TracksRepositoryImpl(RetrofitNetworkClient())
    }

    fun provideTrackSearchInteractor(): TrackSearchInteractor {
        return TrackSearchInteractorImpl(getTracksRepository())
    }
}