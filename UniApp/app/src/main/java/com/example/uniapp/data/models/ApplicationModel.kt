package com.example.uniapp.data.models

data class ApplicationDTO(
    val applicationId: Long,
    val studentId: Long,
    val teacherId: Long,
    val studentName: String,
    val teacherName: String,
    val appComment: String?,
    val appStatus: String
)

data class ApplicationRequest(
    val teacherId: Long,
    val appComment: String?
)

data class UpdateApplicationStatusRequest(
    val applicationId: Long,
    val newStatus: String
)
