package com.example.projectakhir.apiservice

import retrofit2.http.Body
import retrofit2.http.GET

interface RewardProductsApiService{
    @GET("reward")
    suspend fun postPoin(
        @Body dataRewardProductsApiService: DataReward
    ): retrofit2.Response<Void>
}