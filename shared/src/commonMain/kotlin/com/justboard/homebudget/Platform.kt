package com.justboard.homebudget

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform