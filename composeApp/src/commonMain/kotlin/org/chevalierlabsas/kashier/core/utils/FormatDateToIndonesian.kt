package org.chevalierlabsas.kashier.core.utils

import kotlinx.datetime.LocalDate
import kotlinx.datetime.Month

fun formatDateToIndonesian(date: String): String {
    val date = LocalDate.parse(date)
    val day = date.day
    val year = date.year
    val monthName = when (date.month) {
        Month.JANUARY -> "Januari"
        Month.FEBRUARY -> "Februari"
        Month.MARCH -> "Maret"
        Month.APRIL -> "April"
        Month.MAY -> "Mei"
        Month.JUNE -> "Juni"
        Month.JULY -> "Juli"
        Month.AUGUST -> "Agustus"
        Month.SEPTEMBER -> "September"
        Month.OCTOBER -> "Oktober"
        Month.NOVEMBER -> "November"
        Month.DECEMBER -> "Desember"
    }
    return "$day $monthName $year"
}

fun formatMonthToIndonesian(month: String): String {
    val monthName = when (month) {
        "January" -> "Januari"
        "February" -> "Februari"
        "March" -> "Maret"
        "April" -> "April"
        "May" -> "Mei"
        "June" -> "Juni"
        "July" -> "Juli"
        "August" -> "Agustus"
        "September" -> "September"
        "October" -> "Oktober"
        "November" -> "November"
        "December" -> "Desember"
        else -> month
    }
    return monthName
}