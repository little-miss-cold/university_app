package com.example.uniapp.repository

import com.example.uniapp.data.models.StudentProfileDTO
import com.example.uniapp.network.ApiService

class StudentRepository(private val apiService: ApiService) {
    suspend fun getProfile(): Result<StudentProfileDTO> {
        return try {
            val response = apiService.getStudentProfile()
            if (response.isSuccessful) {
                Result.success(response.body() ?: StudentProfileDTO())
            } else {
                Result.failure(Exception(response.message()))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun updateProfile(profile: StudentProfileDTO): Result<StudentProfileDTO> {
        return try {
            val response = apiService.updateStudentProfile(profile)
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
            val response = apiService.deleteStudentProfile()
            if (response.isSuccessful) {
                Result.success(response.body() ?: "Deleted successfully")
            } else {
                Result.failure(Exception(response.message()))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
