package com.example.uniapp.network

import com.example.uniapp.data.models.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    data class MessageResponse(val message: String)

    // Auth endpoints
    @POST("auth/signup")
    suspend fun signup(@Body request: SignupRequest): Response<MessageResponse>

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<JwtResponse>

    // Teacher Profile endpoints
    @GET("teacher/profile")
    suspend fun getTeacherProfile(): Response<TeacherProfileDTO>

    @PUT("teacher/profile")
    suspend fun updateTeacherProfile(@Body profile: TeacherProfileDTO): Response<TeacherProfileDTO>

    @DELETE("teacher/profile")
    suspend fun deleteTeacherProfile(): Response<String>

    // Student Profile endpoints
    @GET("student/profile")
    suspend fun getStudentProfile(): Response<StudentProfileDTO>

    @PUT("student/profile")
    suspend fun updateStudentProfile(@Body profile: StudentProfileDTO): Response<StudentProfileDTO>

    @DELETE("student/profile")
    suspend fun deleteStudentProfile(): Response<String>

    // Applications endpoints
    @POST("applications/submit")
    suspend fun submitApplication(@Body request: ApplicationRequest): Response<ApplicationDTO>

    @GET("applications/teacher")
    suspend fun getTeacherApplications(): Response<List<ApplicationDTO>>

    @GET("applications/student")
    suspend fun getStudentApplications(): Response<List<ApplicationDTO>>

    @PUT("applications/status")
    suspend fun updateApplicationStatus(@Body request: UpdateApplicationStatusRequest): Response<Unit>

    // Search endpoints
    @GET("search/teachers")
    suspend fun searchTeachers(): Response<List<TeacherProfileDTO>>

    @GET("search/teacher/{userId}")
    suspend fun getTeacherProfile(
        @Path("userId") userId: Long
    ): Response<TeacherProfileDTO>


    @GET("teacher/profile/{userId}")
    suspend fun getStudentProfile(@Path("userId") userId: Long): Response<StudentProfileDTO>

}