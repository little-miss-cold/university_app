package com.example.uniapp.utils

enum class Degrees(val displayName: String) {
    NONE("-"),
    PHD("КТН"),
    DOCTOR("ДТН");

    override fun toString(): String = displayName
}
