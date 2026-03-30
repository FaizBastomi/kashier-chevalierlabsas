package org.chevalierlabsas.kashier.core.utils

import java.text.NumberFormat
import java.util.Locale

actual fun formatCurrency(price: Double, currencyCode: String): String {
    val localeID = Locale(currencyCode.lowercase().substring(2), currencyCode.lowercase().substring(2))
    val currencyFormat = NumberFormat.getCurrencyInstance(localeID)
    return currencyFormat.format(price).replace(",00", "")
}