package com.example.uniapp.repository

import com.example.uniapp.data.models.TeacherProfileDTO
import com.example.uniapp.network.ApiService

class SearchRepository(private val apiService: ApiService) {
    suspend fun searchTeachers(): Result<List<TeacherProfileDTO>> {
        return try {
            val response = apiService.searchTeachers()
            if (response.isSuccessful) {
                Result.success(response.body() ?: emptyList())
            } else {
                Result.failure(Exception(response.message()))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getTeacherProfile(userId: Long): Result<TeacherProfileDTO> {
        return try {
            val response = apiService.getTeacherProfile(userId)
            if (response.isSuccessful) {
                Result.success(response.body() ?: TeacherProfileDTO())
            } else {
                Result.failure(Exception(response.message()))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
