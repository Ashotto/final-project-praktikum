package com.example.playlist_maker_android_gedievkarim.data.network

import com.example.playlist_maker_android_gedievkarim.data.NetworkClient
import com.example.playlist_maker_android_gedievkarim.data.dto.BaseResponse
import com.example.playlist_maker_android_gedievkarim.data.dto.TracksSearchResponse

class RetrofitNetworkClient : NetworkClient {
    override fun doRequest(dto: Any): BaseResponse {
        return TracksSearchResponse(listOf())
    }
}