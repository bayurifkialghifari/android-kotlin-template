package com.karuhundeveloper.template.core

import com.karuhundeveloper.template.engine.prependCapped
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.concurrent.atomic.AtomicLong

data class LogEntry(
    val id: Long,
    val timestampMs: Long,
    val message: String,
)

/**
 * Memory-only session event ring buffer (never persisted to disk).
 * Mirrors the privacy-first pattern used in CameraTranslate (TranslationLog) and TeddyGuard (QueryLog).
 */
object ActivityLog {
    private const val MAX_ENTRIES = 100
    private val nextId = AtomicLong(1L)
    private val _entries = MutableStateFlow<List<LogEntry>>(emptyList())
    val entries: StateFlow<List<LogEntry>> = _entries.asStateFlow()

    fun add(message: String, timestampMs: Long = System.currentTimeMillis()) {
        val entry = LogEntry(
            id = nextId.getAndIncrement(),
            timestampMs = timestampMs,
            message = message,
        )
        _entries.update { current -> prependCapped(current, entry, MAX_ENTRIES) }
    }

    fun clear() {
        _entries.value = emptyList()
    }
}
