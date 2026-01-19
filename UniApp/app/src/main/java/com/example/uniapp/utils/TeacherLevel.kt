package com.example.uniapp.utils

enum class TeacherLevel(val displayName: String) {
    TEACHER_ASSISTANT("АССИСТЕНТ"),
    TEACHER("ПРЕПОДАВАТЕЛЬ"),
    SENIOR_TEACHER("СТАРШИЙ ПРЕПОДАВАТЕЛЬ"),
    ASSOCIATE_PROFESSOR("ДОЦЕНТ"),
    PROFESSOR("ПРОФЕССОР");

    override fun toString(): String = displayName
}
