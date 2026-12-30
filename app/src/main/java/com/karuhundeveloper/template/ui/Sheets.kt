package com.karuhundeveloper.template.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.OpenInNew
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.karuhundeveloper.template.BuildConfig
import com.karuhundeveloper.template.R
import com.karuhundeveloper.template.ui.theme.AppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuSheet(
    onDismiss: () -> Unit,
    onOpenLog: () -> Unit,
    onOpenHelp: () -> Unit,
    onOpenGitHub: () -> Unit,
) {
    val palette = AppTheme.palette
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = palette.surface,
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp)) {
            Text(
                text = stringResource(R.string.menu_title),
                style = MaterialTheme.typography.titleLarge,
                color = palette.text,
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp),
            )
            SheetMenuItem(
                icon = Icons.Outlined.History,
                title = stringResource(R.string.menu_log),
                subtitle = stringResource(R.string.menu_log_desc),
                onClick = {
                    onDismiss()
                    onOpenLog()
                },
            )
            SheetMenuItem(
                icon = Icons.Outlined.Info,
                title = stringResource(R.string.menu_help),
                subtitle = stringResource(R.string.menu_help_desc),
                onClick = {
                    onDismiss()
                    onOpenHelp()
                },
            )
            HorizontalDivider(
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 4.dp),
                color = palette.divider,
            )
            SheetMenuItem(
                icon = Icons.AutoMirrored.Outlined.OpenInNew,
                title = stringResource(R.string.menu_github),
                subtitle = stringResource(R.string.menu_github_desc),
                onClick = {
                    onDismiss()
                    onOpenGitHub()
                },
            )
        }
    }
}

@Composable
private fun SheetMenuItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
) {
    val palette = AppTheme.palette
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 24.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = palette.accentText,
            modifier = Modifier.size(22.dp),
        )
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = palette.text,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = palette.muted,
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HelpSheet(onDismiss: () -> Unit) {
    val palette = AppTheme.palette
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = palette.surface,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 28.dp),
        ) {
            Text(
                text = stringResource(R.string.help_title),
                style = MaterialTheme.typography.headlineSmall,
                color = palette.text,
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = stringResource(R.string.help_body_1),
                style = MaterialTheme.typography.bodyMedium,
                color = palette.text,
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = stringResource(R.string.help_body_2),
                style = MaterialTheme.typography.bodyMedium,
                color = palette.muted,
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = stringResource(R.string.help_body_3),
                style = MaterialTheme.typography.bodyMedium,
                color = palette.muted,
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.help_version, BuildConfig.VERSION_NAME),
                style = MaterialTheme.typography.labelMedium,
                color = palette.accentText,
            )
        }
    }
}
