package com.example.uniapp.data.models

data class TeacherProfileDTO(
    var userId: Long? = null,
    var fullName: String? = null,
    var teacherLevel: String? = null,
    var degree: String? = null,
    var availability: Int? = null,
    var interests: String? = null,
    var projects: String? = null,
    var mailAddress: String? = null,
    var averageResponseTime: String? = null,
    var interviewLink: String? = null,
    var tgTag: String? = null,
    var vkLink: String? = null
)