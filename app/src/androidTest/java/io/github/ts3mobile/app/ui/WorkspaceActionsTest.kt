package io.github.ts3mobile.app.ui

import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import io.github.ts3mobile.app.R
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class WorkspaceActionsTest {
    @get:Rule
    val compose = createComposeRule()

    @Test
    fun shortcutsReleaseTalkBeforeNavigatingAndUnavailableFilesAreDisabled() {
        val events = mutableListOf<String>()
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        compose.setContent {
            WorkspaceActions(
                onNavigate = { events.add("release") },
                onBookmarks = { events.add("bookmarks") },
                onFiles = null,
                onIdentity = { events.add("identity") },
                onSettings = { events.add("settings") },
            )
        }

        compose.onNodeWithText(context.getString(R.string.workspace_files)).assertIsNotEnabled()
        compose.onNodeWithText(context.getString(R.string.workspace_bookmarks)).performClick()
        compose.onNodeWithText(context.getString(R.string.workspace_identity)).performClick()
        compose.onNodeWithText(context.getString(R.string.workspace_options)).performClick()
        compose.runOnIdle {
            assertEquals(listOf("release", "bookmarks", "release", "identity", "release", "settings"), events)
        }
    }
}
