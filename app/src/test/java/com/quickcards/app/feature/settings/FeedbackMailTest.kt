package com.quickcards.app.feature.settings

import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FeedbackMailTest {

    @Test
    fun `phone model adds the maker once`() {
        assertEquals("Google Pixel 8", FeedbackMail.phoneModel("Google", "Pixel 8"))
        assertEquals("Samsung SM-S918B", FeedbackMail.phoneModel("samsung", "SM-S918B"))
        assertEquals("OnePlus CPH2581", FeedbackMail.phoneModel("OnePlus", "OnePlus CPH2581"))
        assertEquals("Pixel 8", FeedbackMail.phoneModel("", "Pixel 8"))
    }

    @Test
    fun `feedback mail body carries only the version and phone model`() {
        val xml = File("src/main/res/values/strings_settings.xml").readText()
        val body = Regex("""name="settings_feedback_body">([^<]*)<""").find(xml)!!.groupValues[1]
        val placeholders = Regex("%\\d\\\$s").findAll(body).map { it.value }.toList()
        assertEquals(listOf("%1\$s", "%2\$s"), placeholders)
        val source = File("src/main/java/com/quickcards/app/feature/settings/SettingsScreen.kt").readText()
        val call = source.substringAfter("R.string.settings_feedback_body,").substringBefore("\n    )")
        assertTrue(call.contains("version"))
        assertTrue(call.contains("FeedbackMail.phoneModel"))
        for (banned in listOf("card", "holder", "bank", "note", "settings.")) {
            assertFalse("feedback body must not include $banned", call.contains(banned, ignoreCase = true))
        }
    }
}
