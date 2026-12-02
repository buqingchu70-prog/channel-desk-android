package io.github.ts3mobile.app.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import io.github.ts3mobile.app.R

@Composable
internal fun WorkspaceActions(
    onNavigate: () -> Unit,
    onBookmarks: () -> Unit,
    onFiles: (() -> Unit)?,
    onIdentity: () -> Unit,
    onSettings: () -> Unit,
) {
    Surface(color = MaterialTheme.colorScheme.surfaceContainer) {
        Column(Modifier.windowInsetsPadding(WindowInsets.navigationBars)) {
            HorizontalDivider()
            Row(Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 2.dp)) {
                val actions =
                    listOf(
                        Triple(R.string.workspace_bookmarks, UiIcon.Bookmark, onBookmarks),
                        Triple(R.string.workspace_files, UiIcon.Folder, onFiles),
                        Triple(R.string.workspace_identity, UiIcon.Shield, onIdentity),
                        Triple(R.string.workspace_options, UiIcon.Settings, onSettings),
                    )
                actions.forEach { (label, icon, action) ->
                    TextButton(
                        onClick = {
                            onNavigate()
                            action?.invoke()
                        },
                        enabled = action != null,
                        modifier = Modifier.weight(1f),
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(2.dp),
                        ) {
                            AppIcon(icon, null)
                            Text(
                                stringResource(label),
                                style = MaterialTheme.typography.labelSmall,
                                textAlign = TextAlign.Center,
                            )
                        }
                    }
                }
            }
        }
    }
}
