package com.example.simatsrenalcalculi.network

import com.google.gson.annotations.SerializedName

data class LoginResponse(
    @SerializedName("status") val status: String,
    @SerializedName("message") val message: String,
    @SerializedName("doctor_id") val doctorId: String? = null,
    @SerializedName("patient_id") val patientId: String? = null,
    @SerializedName("name") val name: String? = null
)

data class ReportRequest(
    @SerializedName("pid") val pid: String
)

data class StoneHistoryRecord(
    @SerializedName("id") val id: Int,
    @SerializedName("pid") val pid: String,
    @SerializedName("email") val email: String,
    @SerializedName("filename") val filename: String,
    @SerializedName("status") val status: String,
    @SerializedName("stone_count") val stoneCount: Int,
    @SerializedName("stone_sizes") val stoneSizes: List<String>,
    @SerializedName("stone_locations") val stoneLocations: List<String>,
    @SerializedName("annotated_image") val annotatedImage: String,
    @SerializedName("diagnosis_notes") val diagnosisNotes: String?,
    @SerializedName("diagnosis_confirmed") val diagnosisConfirmed: Int,
    @SerializedName("created_at") val createdAt: String
)

data class ReportResponse(
    @SerializedName("success") val success: Boolean,
    @SerializedName("history") val history: List<StoneHistoryRecord>?,
    @SerializedName("count") val count: Int?,
    @SerializedName("error") val error: String?
)
