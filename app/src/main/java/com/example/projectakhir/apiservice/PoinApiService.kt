package com.example.projectakhir.apiservice

import retrofit2.http.Body
import retrofit2.http.GET

interface PoinApiService {

    @GET("poin")
    suspend fun postPoin(
        @Body dataPoin: DataPoin
    ): retrofit2.Response<Void>
}