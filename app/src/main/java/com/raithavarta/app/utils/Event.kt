package com.raithavarta.app.utils

class Event<out T>(private val content: T) {
    private var consumed = false

    fun get(): T? = if (consumed) null else {
        consumed = true
        content
    }
}
