package com.example.kmp_app

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform