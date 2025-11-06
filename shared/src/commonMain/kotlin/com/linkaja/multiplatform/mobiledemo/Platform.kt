package com.linkaja.multiplatform.mobiledemo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform