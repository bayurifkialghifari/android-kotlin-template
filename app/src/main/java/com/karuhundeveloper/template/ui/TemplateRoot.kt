package com.karuhundeveloper.template.ui

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.karuhundeveloper.template.R
import com.karuhundeveloper.template.core.ActivityLog
import com.karuhundeveloper.template.core.AppState
import com.karuhundeveloper.template.core.Prefs
import com.karuhundeveloper.template.ui.theme.AppTheme

private enum class Screen {
    HOME,
    LOG,
}

@Composable
fun TemplateRoot(prefs: Prefs) {
    val palette = AppTheme.palette
    val context = LocalContext.current
    val uiState by AppState.uiState.collectAsStateWithLifecycle()
    val logEntries by ActivityLog.entries.collectAsStateWithLifecycle()

    var currentScreen by remember { mutableStateOf(Screen.HOME) }
    var showMenu by remember { mutableStateOf(false) }
    var showHelp by remember { mutableStateOf(false) }

    val openGitHub: () -> Unit = {
        val url = context.getString(R.string.github_url)
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
            .safeDrawingPadding(),
    ) {
        when (currentScreen) {
            Screen.HOME -> HomeScreen(
                uiState = uiState,
                logCount = logEntries.size,
                onSelectMode = { mode ->
                    prefs.mode = mode
                    AppState.setMode(mode)
                    ActivityLog.add(context.getString(R.string.log_event_mode, mode.key))
                },
                onPrimaryAction = {
                    ActivityLog.add(context.getString(R.string.log_event_primary))
                    currentScreen = Screen.LOG
                },
                onToggleSecondary = {
                    val next = !uiState.secondaryActive
                    prefs.secondaryActive = next
                    AppState.setSecondaryActive(next)
                    val msgRes = if (next) R.string.log_event_toggle_on else R.string.log_event_toggle_off
                    ActivityLog.add(context.getString(msgRes))
                },
                onOpenLog = { currentScreen = Screen.LOG },
                onOpenMenu = { showMenu = true },
                onOpenHelp = { showHelp = true },
                onOpenGitHub = openGitHub,
            )

            Screen.LOG -> LogScreen(
                entries = logEntries,
                onBack = { currentScreen = Screen.HOME },
                onClear = {
                    ActivityLog.clear()
                    ActivityLog.add(context.getString(R.string.log_event_cleared))
                },
            )
        }
    }

    if (showMenu) {
        MenuSheet(
            onDismiss = { showMenu = false },
            onOpenLog = { currentScreen = Screen.LOG },
            onOpenHelp = { showHelp = true },
            onOpenGitHub = openGitHub,
        )
    }

    if (showHelp) {
        HelpSheet(onDismiss = { showHelp = false })
    }
}
