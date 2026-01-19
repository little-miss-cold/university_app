package com.example.uniapp.repository

import com.example.uniapp.data.models.ApplicationDTO
import com.example.uniapp.data.models.StudentProfileDTO
import com.example.uniapp.data.models.TeacherProfileDTO
import com.example.uniapp.data.models.UpdateApplicationStatusRequest
import com.example.uniapp.network.ApiService
import retrofit2.Response


class TeacherRepository(private val apiService: ApiService) {
    suspend fun getProfile(): Result<TeacherProfileDTO> {
        return try {
            val response = apiService.getTeacherProfile()
            if (response.isSuccessful) {
                Result.success(response.body() ?: TeacherProfileDTO())
            } else {
                Result.failure(Exception(response.message()))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateProfile(profile: TeacherProfileDTO): Result<TeacherProfileDTO> {
        return try {
            val response = apiService.updateTeacherProfile(profile)
            if (response.isSuccessful) {
                Result.success(response.body() ?: profile)
            } else {
                Result.failure(Exception(response.message()))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun deleteProfile(): Result<String> {
        return try {
            val response = apiService.deleteTeacherProfile()
            if (response.isSuccessful) {
                Result.success(response.body() ?: "Deleted successfully")
            } else {
                Result.failure(Exception(response.message()))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getTeacherApplications(): Response<List<ApplicationDTO>> {
        return apiService.getTeacherApplications()
    }

    /**
     * Returns full profile for a student by their userId.
     * Used in StudentDetailFragment when teacher opens an application.
     */
    suspend fun getStudentProfile(studentId: Long): Response<StudentProfileDTO> {
        return apiService.getStudentProfile(studentId)
    }

    /**
     * Updates status of an application (ACCEPTED / DENIED).
     */
    suspend fun updateApplicationStatus(
        applicationId: Long,
        newStatus: String
    ): Response<Unit> {
        val body = UpdateApplicationStatusRequest(
            applicationId = applicationId,
            newStatus = newStatus
        )
        return apiService.updateApplicationStatus(body)
    }
}
