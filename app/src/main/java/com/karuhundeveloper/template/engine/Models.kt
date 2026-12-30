package com.karuhundeveloper.template.engine

// Pure Kotlin package: keep strictly ZERO Android imports here so it stays JVM unit-testable.

/** Example mode enum replacing screen-specific options. Adapt for your app's domain. */
enum class AppMode(val key: String) {
    STANDARD("standard"),
    COMPACT("compact"),
    FOCUS("focus");

    companion object {
        fun fromKey(key: String?): AppMode =
            entries.firstOrNull { it.key == key } ?: STANDARD
    }
}

/**
 * Pure-Kotlin in-memory ring buffer math helper.
 * Caps retained items to [maxEntries], newest first.
 */
fun <T> prependCapped(current: List<T>, item: T, maxEntries: Int): List<T> {
    if (maxEntries <= 0) return emptyList()
    val updated = ArrayList<T>(minOf(current.size + 1, maxEntries))
    updated.add(item)
    val copyCount = minOf(current.size, maxEntries - 1)
    for (i in 0 until copyCount) {
        updated.add(current[i])
    }
    return updated
}
