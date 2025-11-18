package com.example.navformcompose.data

data class User(
    val email: String?,
    val password: String?,
    var name: String?,
    var darkMode: Boolean = false,
    var fontScale: Float = 1f
)