package com.quickcards.app.feature.settings

import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class FeedbackFormTest {

    private val form = "https://docs.google.com/forms/d/e/FORM/viewform"

    @Test
    fun `phone model adds the maker once`() {
        assertEquals("Google Pixel 8", FeedbackForm.phoneModel("Google", "Pixel 8"))
        assertEquals("Samsung SM-S918B", FeedbackForm.phoneModel("samsung", "SM-S918B"))
        assertEquals("OnePlus CPH2581", FeedbackForm.phoneModel("OnePlus", "OnePlus CPH2581"))
        assertEquals("Pixel 8", FeedbackForm.phoneModel("", "Pixel 8"))
    }

    @Test
    fun `android version matches the form's dropdown options`() {
        // The options as typed in the Google Form (1 Jan 2027).
        val expected = mapOf(
            26 to "Android 8.0", 27 to "Android 8.1", 28 to "Android 9", 29 to "Android 10",
            30 to "Android 11", 31 to "Android 12", 32 to "Android 12L", 33 to "Android 13",
            34 to "Android 14", 35 to "Android 15", 36 to "Android 16", 37 to "Newer", 40 to "Newer"
        )
        expected.forEach { (sdk, label) -> assertEquals("API $sdk", label, FeedbackForm.androidVersion(sdk)) }
    }

    @Test
    fun `link carries exactly the four prefilled fields, encoded`() {
        val url = FeedbackForm.url(form, "2.8.1", "Google Pixel 8", "Android 16")
        assertEquals(
            "$form?usp=pp_url&entry.954562541=2.8.1&entry.1052078165=Google+Pixel+8" +
                "&entry.1848677753=Android+16&entry.687591438=In-app",
            url
        )
        val odd = FeedbackForm.url(form, "2.8.1", "A&B=C #1", "Android 12L")
        assertEquals(5, odd.substringAfter('?').split('&').size)
    }

    @Test
    fun `settings passes only version, phone and android version into the link`() {
        val source = File("src/main/java/com/quickcards/app/feature/settings/SettingsScreen.kt").readText()
        val call = source.substringAfter("FeedbackForm.url(").substringBefore("\n    )")
        for (needed in listOf("BuildConfig.VERSION_NAME", "FeedbackForm.phoneModel", "FeedbackForm.androidVersion")) {
            assert(call.contains(needed)) { "feedback link must use $needed" }
        }
        for (banned in listOf("card", "holder", "bank", "note", "settings.")) {
            assertFalse("feedback link must not include $banned", call.contains(banned, ignoreCase = true))
        }
    }
}
