package com.example.projectakhir.apiservice

import retrofit2.http.Body
import retrofit2.http.GET

interface SleepLogsApiService{
    @GET("sleeplogs")
    suspend fun postSleepLogs(
        @Body postSleepLogs: DataSleepLogs
    ): retrofit2.Response<Void>
}