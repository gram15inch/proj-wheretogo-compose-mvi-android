package com.wheretogo.data.datasourceimpl.service

import com.wheretogo.data.model.firebase.DataResponse
import com.wheretogo.data.model.report.ReportCreateContent
import com.wheretogo.data.model.report.ReportResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ReportApiService {
    @GET("report/{id}")
    suspend fun getReport(
        @Path("id") reportId: String
    ): Response<DataResponse<ReportResponse>>

    @POST("report/")
    suspend fun addReport(
        @Body content: ReportCreateContent
    ): Response<DataResponse<String>>
}