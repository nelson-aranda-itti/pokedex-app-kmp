package com.nelsonitti.mapapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform