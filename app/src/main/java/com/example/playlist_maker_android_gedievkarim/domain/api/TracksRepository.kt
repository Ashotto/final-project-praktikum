package com.example.playlist_maker_android_gedievkarim.domain.api

import com.example.playlist_maker_android_gedievkarim.domain.model.Track

interface TracksRepository {
    fun searchTracks(expression: String): List<Track>
    suspend fun searchTracksContains(expression: String): List<Track>
    suspend fun loadSomeData(): List<Track>
    suspend fun loadTrackDetail(trackId: Long): Track
}