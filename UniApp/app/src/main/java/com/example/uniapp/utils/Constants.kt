package com.example.uniapp.utils

object Constants {
    const val BASE_URL = "http://10.0.2.2:8080/api/"
    const val REQUEST_TIMEOUT = 30L

    object Preferences {
        const val PREF_NAME = "auth_prefs"
        const val TOKEN_KEY = "token"
        const val USER_ID_KEY = "user_id"
        const val USER_TYPE_KEY = "user_type"
    }

    object ApplicationStatus {
        const val WAITING = "ОЖИДАЕТ"
        const val ACCEPTED = "ПРИНЯТО"
        const val DENIED = "ОТКЛОНЕНО"
    }

    object UserTypes {
        const val TEACHER = "ПРЕПОДАВАТЕЛЬ"
        const val STUDENT = "СТУДЕНТ"
    }

    object TeacherLevels {
        const val TEACHER_ASSISTANT = "АССИСТЕНТ"
        const val TEACHER = "ПРЕПОДАВАТЕЛЬ"
        const val SENIOR_TEACHER = "СТАРШИЙ ПРЕПОДАВАТЕЛЬ"
        const val ASSOCIATE_PROFESSOR = "ДОЦЕНТ"
        const val PROFESSOR = "ПРОФЕССОР"
    }

    object Degrees {
        const val NONE = "-"
        const val PHD = "КТН"
        const val DOCTOR = "ДТН"
    }

    object Departments {
        val LIST = listOf(
            "Institute of Power Machinery and Mechanics",
            "Institute of Thermal and Nuclear Power Engineering",
            "Institute of Energy Efficiency and Hydrogen Technologies",
            "Institute of Electrical Engineering and Electrification",
            "Institute of Electrical Power Engineering",
            "Institute of Information Technologies and Computer Science"
        )
    }
}
