package com.linkaja.multiplatform.mobiledemo

class Greeting {
    private val platform: Platform = getPlatform()

    fun greet(): String {
        return "Hello boy, ${platform.name}!"
    }
}