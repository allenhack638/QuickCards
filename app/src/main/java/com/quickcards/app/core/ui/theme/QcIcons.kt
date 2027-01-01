package com.quickcards.app.core.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.unit.dp

private fun symbol(name: String, path: String): ImageVector =
    ImageVector.Builder(
        name = name,
        defaultWidth = 24.dp,
        defaultHeight = 24.dp,
        viewportWidth = 960f,
        viewportHeight = 960f
    ).addGroup(translationY = 960f)
        .addPath(pathData = addPathNodes(path), fill = SolidColor(Color.Black))
        .clearGroup()
        .build()

/**
 * Material Symbols Rounded, weight 400. Everything is outlined (FILL 0): rows, sheets, dialogs,
 * banners, pickers, bar actions and in-field icons (owner choice A, 1 Jan 2027). Filled glyphs are
 * kept only for state: the selected navigation item, the pinned mark, success and error marks.
 */
object QcIcons {
    val search: ImageVector by lazy { symbol("search", QcSymbolPaths.search) }
    val tune: ImageVector by lazy { symbol("tune", QcSymbolPaths.tune) }
    val filter: ImageVector by lazy { symbol("filter", QcSymbolPaths.tune) }
    val back: ImageVector by lazy { symbol("back", QcSymbolPaths.arrowBack) }
    val close: ImageVector by lazy { symbol("close", QcSymbolPaths.close) }
    val more: ImageVector by lazy { symbol("more", QcSymbolPaths.moreVert) }
    val add: ImageVector by lazy { symbol("add", QcSymbolPaths.add) }
    val check: ImageVector by lazy { symbol("check", QcSymbolPaths.check) }
    val dropDown: ImageVector by lazy { symbol("dropDown", QcSymbolPaths.expandMore) }
    val openExternal: ImageVector by lazy { symbol("openExternal", QcSymbolPaths.openInNew) }
    val visibility: ImageVector by lazy { symbol("visibility", QcSymbolPaths.visibility) }
    val visibilityOff: ImageVector by lazy { symbol("visibilityOff", QcSymbolPaths.visibilityOff) }
    val colorize: ImageVector by lazy { symbol("colorize", QcSymbolPaths.colorize) }
    val nfc: ImageVector by lazy { symbol("nfc", QcSymbolPaths.contactless) }
    val pin: ImageVector by lazy { symbol("pin", QcSymbolPaths.pushPin) }
    val offline: ImageVector by lazy { symbol("offline", QcSymbolPaths.cloudOff) }
    val warning: ImageVector by lazy { symbol("warning", QcSymbolPaths.warning) }
    val help: ImageVector by lazy { symbol("help", QcSymbolPaths.help) }
    val card: ImageVector by lazy { symbol("card", QcSymbolPaths.creditCard) }
    val manage: ImageVector by lazy { symbol("manage", QcSymbolPaths.category) }
    val settings: ImageVector by lazy { symbol("settings", QcSymbolPaths.settings) }

    val chevronRight: ImageVector by lazy { symbol("chevronRight", QcSymbolPaths.chevronRightFill) }
    val copy: ImageVector by lazy { symbol("copy", QcSymbolPaths.contentCopy) }
    val edit: ImageVector by lazy { symbol("edit", QcSymbolPaths.editOutline) }
    val delete: ImageVector by lazy { symbol("delete", QcSymbolPaths.deleteOutline) }
    val share: ImageVector by lazy { symbol("share", QcSymbolPaths.shareOutline) }
    val pinFilled: ImageVector by lazy { symbol("pinFilled", QcSymbolPaths.pushPinFill) }
    val lock: ImageVector by lazy { symbol("lock", QcSymbolPaths.lock) }
    val contrast: ImageVector by lazy { symbol("contrast", QcSymbolPaths.contrast) }
    val bell: ImageVector by lazy { symbol("bell", QcSymbolPaths.notifications) }
    val timer: ImageVector by lazy { symbol("timer", QcSymbolPaths.timer) }
    val payments: ImageVector by lazy { symbol("payments", QcSymbolPaths.payments) }
    val upload: ImageVector by lazy { symbol("upload", QcSymbolPaths.upload) }
    val download: ImageVector by lazy { symbol("download", QcSymbolPaths.download) }
    val info: ImageVector by lazy { symbol("info", QcSymbolPaths.info) }
    val mail: ImageVector by lazy { symbol("mail", QcSymbolPaths.mail) }

    val eventBusy: ImageVector by lazy { symbol("eventBusy", QcSymbolPaths.eventBusy) }
    val eventUpcoming: ImageVector by lazy { symbol("eventUpcoming", QcSymbolPaths.eventUpcoming) }
    val hourglassBottom: ImageVector by lazy { symbol("hourglassBottom", QcSymbolPaths.hourglassEmpty) }
    val notes: ImageVector by lazy { symbol("notes", QcSymbolPaths.notes) }
    val tag: ImageVector by lazy { symbol("tag", QcSymbolPaths.sell) }
    val person: ImageVector by lazy { symbol("person", QcSymbolPaths.person) }
    val bank: ImageVector by lazy { symbol("bank", QcSymbolPaths.accountBalance) }
    val network: ImageVector by lazy { symbol("network", QcSymbolPaths.creditCard) }
    val type: ImageVector by lazy { symbol("type", QcSymbolPaths.style) }
    val inventory2: ImageVector by lazy { symbol("inventory2", QcSymbolPaths.inventory2) }
    val unarchive: ImageVector by lazy { symbol("unarchive", QcSymbolPaths.unarchive) }
    val clipboard: ImageVector by lazy { symbol("clipboard", QcSymbolPaths.contentPasteOff) }
    val autofill: ImageVector by lazy { symbol("autofill", QcSymbolPaths.password) }
    val password: ImageVector by lazy { symbol("password", QcSymbolPaths.password) }
    val fingerprint: ImageVector by lazy { symbol("fingerprint", QcSymbolPaths.fingerprint) }
    val update: ImageVector by lazy { symbol("update", QcSymbolPaths.systemUpdate) }
    val file: ImageVector by lazy { symbol("file", QcSymbolPaths.description) }
    val table: ImageVector by lazy { symbol("table", QcSymbolPaths.tableChart) }
    val autoFixHigh: ImageVector by lazy { symbol("autoFixHigh", QcSymbolPaths.autoFixHigh) }
    val touchApp: ImageVector by lazy { symbol("touchApp", QcSymbolPaths.touchApp) }
    val lockClock: ImageVector by lazy { symbol("lockClock", QcSymbolPaths.lockClock) }
    val phonelinkLock: ImageVector by lazy { symbol("phonelinkLock", QcSymbolPaths.phonelinkLock) }
    val contactless: ImageVector by lazy { symbol("contactless", QcSymbolPaths.contactless) }
    val hideNumbers: ImageVector by lazy { symbol("hideNumbers", QcSymbolPaths.visibilityOff) }
    val error: ImageVector by lazy { symbol("error", QcSymbolPaths.errorFill) }
    val palette: ImageVector by lazy { symbol("palette", QcSymbolPaths.palette) }
    val checkCircle: ImageVector by lazy { symbol("checkCircle", QcSymbolPaths.checkCircleFill) }
    val encrypted: ImageVector by lazy { symbol("encrypted", QcSymbolPaths.encrypted) }
    val doneAll: ImageVector by lazy { symbol("doneAll", QcSymbolPaths.doneAll) }
    val folderOpen: ImageVector by lazy { symbol("folderOpen", QcSymbolPaths.folderOpen) }

    /** Navigation items when selected. */
    object Selected {
        val card: ImageVector by lazy { symbol("cardSelected", QcSymbolPaths.creditCardFill) }
        val manage: ImageVector by lazy { symbol("manageSelected", QcSymbolPaths.categoryFill) }
        val settings: ImageVector by lazy { symbol("settingsSelected", QcSymbolPaths.settingsFill) }
    }
}
