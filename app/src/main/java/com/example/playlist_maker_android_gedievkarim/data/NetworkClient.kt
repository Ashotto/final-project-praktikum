package com.example.playlist_maker_android_gedievkarim.data

import com.example.playlist_maker_android_gedievkarim.data.dto.BaseResponse

interface NetworkClient {
    fun doRequest(dto: Any): BaseResponse
}