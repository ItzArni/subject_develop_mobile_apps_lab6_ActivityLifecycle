package ru.kemsu.mobile.lab6.lifecycle

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import org.junit.Rule
import org.junit.Test
import org.junit.Assert.*

class LifecycleUITest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()
    @Test fun recreationCallsCallbacksAndRestoresCounter() {
        rule.onNodeWithTag("counter").performClick()
        rule.activityRule.scenario.recreate()
        rule.onNodeWithTag("counter").assertTextEquals("Счетчик: 1")
        val log = LifecycleTrace.events.value
        assertTrue(log.any { it.endsWith("onPause") })
        assertTrue(log.any { it.endsWith("onStop") })
        assertTrue(log.any { it.contains("onDestroy changingConfiguration=true") })
        assertEquals("onResume", log.last().substringAfter(": "))
    }
}
