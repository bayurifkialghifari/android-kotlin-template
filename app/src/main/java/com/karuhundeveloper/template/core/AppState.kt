package com.karuhundeveloper.template.core

import com.karuhundeveloper.template.engine.AppMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class UiState(
    val mode: AppMode = AppMode.STANDARD,
    val secondaryActive: Boolean = false,
)

/**
 * Process-global single source of truth shared across screens (and optional services/tiles).
 * Keep business logic in engine/ or dedicated controllers, not inside composables.
 */
object AppState {
    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    fun restore(mode: AppMode, active: Boolean) {
        _uiState.value = UiState(mode = mode, secondaryActive = active)
    }

    fun setMode(mode: AppMode) {
        _uiState.update { it.copy(mode = mode) }
    }

    fun setSecondaryActive(active: Boolean) {
        _uiState.update { it.copy(secondaryActive = active) }
    }
}
