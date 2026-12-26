package com.example.playlist_maker_android_gedievkarim.domain.api

import com.example.playlist_maker_android_gedievkarim.domain.model.Track

interface TrackSearchInteractor {
    fun searchTracks(expression: String): List<Track>
    suspend fun loadSomeData(): List<Track>
}