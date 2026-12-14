package com.quickcards.app.feature.settings

import android.content.Intent
import android.net.Uri

/**
 * The "Send feedback" mail. It carries the app version and the phone model and nothing else:
 * no card data, holder, bank, note or setting ever goes into it.
 */
internal object FeedbackMail {

    fun phoneModel(manufacturer: String, model: String): String {
        val maker = manufacturer.trim()
        val name = model.trim()
        return when {
            maker.isEmpty() -> name
            name.startsWith(maker, ignoreCase = true) -> name
            else -> "${maker.replaceFirstChar { it.uppercase() }} $name"
        }
    }

    /** ACTION_SENDTO with a mailto: URI, so only mail apps answer it. */
    fun intent(address: String, subject: String, body: String): Intent =
        Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:")).apply {
            putExtra(Intent.EXTRA_EMAIL, arrayOf(address))
            putExtra(Intent.EXTRA_SUBJECT, subject)
            putExtra(Intent.EXTRA_TEXT, body)
        }
}
