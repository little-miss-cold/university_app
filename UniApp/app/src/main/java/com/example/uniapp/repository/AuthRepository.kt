package com.example.uniapp.repository

import android.content.Context
import android.util.Log
import com.example.uniapp.data.models.JwtResponse
import com.example.uniapp.data.models.LoginRequest
import com.example.uniapp.data.models.SignupRequest
import com.example.uniapp.data.preferences.TokenManager
import com.example.uniapp.network.ApiService

data class SignupRequest(
    val email: String,
    val password: String,
    val userType: String // or UserType if you use enum on Android too
)

data class MessageResponse(
    val message: String
)
class AuthRepository(
    private val apiService: ApiService,
    private val context: Context
) {
    suspend fun signup(email: String, password: String, userType: String): Result<String> {
        return try {
            val request = SignupRequest(email, password, userType)
            val response = apiService.signup(request)
            if (response.isSuccessful) {
                val body = response.body()
                Result.success(body?.message ?: "User registered successfully")
            } else {
                val errorText = response.errorBody()?.string()
                Result.failure(Exception(errorText ?: "Signup failed with code ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun login(email: String, password: String): Result<JwtResponse> {
        return try {
            val request = LoginRequest(email, password)
            val response = apiService.login(request)
            if (response.isSuccessful) {
                val jwtResponse = response.body()!!
                TokenManager.saveToken(
                    context,
                    jwtResponse.token,
                    jwtResponse.userId,
                    jwtResponse.userType,
                    jwtResponse.email
                )
                Result.success(jwtResponse)
            } else {
                val code = response.code()
                val errText = response.errorBody()?.string()
                Log.e("Login", "code=$code error=$errText")
                Result.failure(Exception(response.message()))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun logout() {
        TokenManager.logout(context)
    }
}
