package com.karuhundeveloper.template.engine

import org.junit.Assert.assertEquals
import org.junit.Test

class SampleEngineTest {
    @Test
    fun appMode_fromKey_defaultsToStandard() {
        assertEquals(AppMode.STANDARD, AppMode.fromKey(null))
        assertEquals(AppMode.STANDARD, AppMode.fromKey("unknown"))
        assertEquals(AppMode.COMPACT, AppMode.fromKey("compact"))
        assertEquals(AppMode.FOCUS, AppMode.fromKey("focus"))
    }

    @Test
    fun prependCapped_keepsNewestItemsWithinLimit() {
        val step1 = prependCapped(emptyList(), "a", maxEntries = 2)
        val step2 = prependCapped(step1, "b", maxEntries = 2)
        val step3 = prependCapped(step2, "c", maxEntries = 2)

        assertEquals(listOf("a"), step1)
        assertEquals(listOf("b", "a"), step2)
        assertEquals(listOf("c", "b"), step3)
    }

    @Test
    fun prependCapped_handlesZeroCapacity() {
        assertEquals(emptyList<String>(), prependCapped(listOf("a"), "b", maxEntries = 0))
    }
}
