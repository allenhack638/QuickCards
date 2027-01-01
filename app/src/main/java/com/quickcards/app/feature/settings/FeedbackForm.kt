package com.quickcards.app.feature.settings

import android.content.Intent
import android.net.Uri
import java.net.URLEncoder

/**
 * The "Send feedback" form: a Google Form opened in the browser, prefilled with the app version,
 * phone model, Android version and the source "In-app". Nothing else ever goes into the link:
 * no card data, holder, bank, note or setting. QuickCards makes no network call; the browser does.
 *
 * The App version, Android version and Source questions are dropdowns, so every prefilled value
 * must match an option exactly (see docs/PLAY_RELEASE.md: add each new version to the form).
 */
internal object FeedbackForm {

    const val ENTRY_APP_VERSION = "entry.954562541"
    const val ENTRY_PHONE = "entry.1052078165"
    const val ENTRY_ANDROID = "entry.1848677753"
    const val ENTRY_SOURCE = "entry.687591438"
    const val SOURCE_IN_APP = "In-app"

    fun phoneModel(manufacturer: String, model: String): String {
        val maker = manufacturer.trim()
        val name = model.trim()
        return when {
            maker.isEmpty() -> name
            name.startsWith(maker, ignoreCase = true) -> name
            else -> "${maker.replaceFirstChar { it.uppercase() }} $name"
        }
    }

    /** The form's Android version option for an API level; minSdk is 26. */
    fun androidVersion(sdkInt: Int): String = when {
        sdkInt <= 26 -> "Android 8.0"
        sdkInt == 27 -> "Android 8.1"
        sdkInt == 28 -> "Android 9"
        sdkInt == 29 -> "Android 10"
        sdkInt == 30 -> "Android 11"
        sdkInt == 31 -> "Android 12"
        sdkInt == 32 -> "Android 12L"
        sdkInt in 33..36 -> "Android ${sdkInt - 20}"
        else -> "Newer"
    }

    /** The prefilled form link: `usp=pp_url` plus the four entries, each URL-encoded. */
    fun url(formUrl: String, versionName: String, phone: String, android: String): String {
        val params = listOf(
            "usp" to "pp_url",
            ENTRY_APP_VERSION to versionName,
            ENTRY_PHONE to phone,
            ENTRY_ANDROID to android,
            ENTRY_SOURCE to SOURCE_IN_APP
        )
        return formUrl + "?" + params.joinToString("&") { (k, v) -> "$k=${URLEncoder.encode(v, "UTF-8")}" }
    }

    fun intent(url: String): Intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
}
