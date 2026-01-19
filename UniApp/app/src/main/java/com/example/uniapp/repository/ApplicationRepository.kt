package com.example.uniapp.repository

import com.example.uniapp.data.models.ApplicationDTO
import com.example.uniapp.data.models.ApplicationRequest
import com.example.uniapp.data.models.StudentProfileDTO
import com.example.uniapp.data.models.UpdateApplicationStatusRequest
import com.example.uniapp.network.ApiService
import retrofit2.Response

class ApplicationRepository(private val apiService: ApiService) {
    suspend fun submitApplication(teacherId: Long, comment: String?): Result<ApplicationDTO> {
        return try {
            val request = ApplicationRequest(teacherId, comment)
            val response = apiService.submitApplication(request)
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception(response.message()))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getTeacherApplications(): Result<List<ApplicationDTO>> {
        return try {
            val response = apiService.getTeacherApplications()
            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception(response.message()))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getStudentApplications(): Result<List<ApplicationDTO>> {
        return try {
            val response = apiService.getStudentApplications()
            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception(response.message()))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getStudentProfile(studentId: Long): Response<StudentProfileDTO> {
        return apiService.getStudentProfile(studentId)
    }

    suspend fun updateApplicationStatus(applicationId: Long, newStatus: String): Result<Unit> {
        return try {
            val request = UpdateApplicationStatusRequest(applicationId, newStatus)
            val response = apiService.updateApplicationStatus(request)
            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception(response.message()))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
