
package com.example.projectakhir.apiservice

import com.example.projectakhir.modeldata.RedemptionRequest
import com.example.projectakhir.modeldata.RedemptionResponse
import com.example.projectakhir.modeldata.UpdateRedemptionStatusRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface RedemptionApiService {

    // User melakukan penukaran poin
    @POST("redemptions")
    suspend fun postRedemption(
        @Body dataRedemption: RedemptionRequest
    ): Response<Void>

    // User mengambil riwayat penukaran miliknya
    @GET("redemptions/history")
    suspend fun getRedemptionHistory(): Response<RedemptionResponse>

    // Admin mengambil seluruh transaksi
    @GET("redemptions")
    suspend fun getRedemption(): Response<RedemptionResponse>

}
