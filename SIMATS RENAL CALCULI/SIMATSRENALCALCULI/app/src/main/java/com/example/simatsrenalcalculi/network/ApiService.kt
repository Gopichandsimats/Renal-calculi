package com.example.simatsrenalcalculi.network

import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface ApiService {
    @FormUrlEncoded
    @POST("dlogin.php")
    suspend fun doctorLogin(
        @Field("email") email: String,
        @Field("password") password: String
    ): LoginResponse

    @FormUrlEncoded
    @POST("psignup.php")
    suspend fun patientSignup(
        @Field("name") name: String,
        @Field("age") age: String,
        @Field("gender") gender: String,
        @Field("phone") phone: String,
        @Field("email") email: String,
        @Field("address") address: String,
        @Field("work") work: String,
        @Field("password") password: String
    ): LoginResponse

    @FormUrlEncoded
    @POST("plogin.php")
    suspend fun patientLogin(
        @Field("email") email: String,
        @Field("phone") phone: String,
        @Field("password") password: String
    ): LoginResponse

    @POST("report.php")
    suspend fun patientReports(
        @retrofit2.http.Body request: ReportRequest
    ): ReportResponse
}
