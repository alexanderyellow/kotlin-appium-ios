package com.planner5d.utils

inline fun <reified T : Enum<T>> valueOfOrNull(name: String): T? {
    return try {
        java.lang.Enum.valueOf(T::class.java, name)
    } catch (e: IllegalArgumentException) {
        null
    }
}