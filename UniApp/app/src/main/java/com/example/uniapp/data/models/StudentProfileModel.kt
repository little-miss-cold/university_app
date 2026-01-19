package com.example.uniapp.data.models

import java.math.BigDecimal

data class StudentProfileDTO(
    var userId: Long? = null,
    var fullName: String? = null,
    var course: Int? = null,
    var department: String? = null,
    var groupName: String? = null,
    var averageGrade: BigDecimal? = null,
    var workExperience: String? = null,
    var extraCredits: String? = null,
    var mailAddress: String? = null,
    var tgTag: String? = null,
    var vkLink: String? = null
)
