package com.example.uniapp.data.models

import com.google.gson.annotations.SerializedName

data class SignupRequest(
    val email: String,
    val password: String,
    val userType: String // "TEACHER" or "STUDENT"
)

data class LoginRequest(
    val email: String,
    val password: String
)

data class JwtResponse(
    val token: String,
    val type: String = "Bearer",
    val userId: Long,
    val email: String,
    val userType: String
)

