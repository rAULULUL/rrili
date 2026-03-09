package com.example.callendar.utils

import java.util.TimeZone
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun identifyTimeZoneByCode(timezone: String): String {
    return when (timezone) {
        "EST", "EDT" -> "America/New_York"
        "PST", "PDT" -> "America/Los_Angeles"
        "CET", "CEST" -> "Europe/Amsterdam"
        "CST", "CDT" -> "America/Chicago"
        "MST" -> "America/Phoenix"
        "CHN" -> "Asia/Shanghai"
        "JST" -> "Asia/Tokyo"
        "HKT" -> "Asia/Hong_Kong"
        else -> "America/New_York"
    }
}

fun outputTimezoneOffsetString(timezone: String): String {
    return when (timezone) {
        "EST", "EDT" -> "-0400"
        "PST", "PDT" -> "-0700"
        "CET", "CEST" -> "+0200"
        "CST", "CDT" -> "-0500"
        "MST" -> "-0600"
        "CHN" -> "+0800"
        "JST" -> "+0900"
        "HKT" -> "+0800"
        else -> "+0000"
    }
}

val timeZoneAbbr = listOf("CDT", "CET", "CEST", "CST", "EDT", "EST", "HKT", "JST", "MST", "PDT", "PST")

fun convertToChinaTime(date: Date): Date {
    val chinaTimeZone = TimeZone.getTimeZone("Asia/Hong_Kong")
    val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
    dateFormat.timeZone = chinaTimeZone
    val formatted = dateFormat.format(date)
    return dateFormat.parse(formatted) ?: date
}

fun hourAndMinutesToString(date: Date): String {
    val format = SimpleDateFormat("HH:mm", Locale.getDefault())
    return format.format(date)
}

fun monthAndDateToString(date: Date): String {
    val format = SimpleDateFormat("MM-dd", Locale.getDefault())
    return format.format(date)
}

fun formatDateTime(date: Date, pattern: String = "yyyy-MM-dd HH:mm"): String {
    val format = SimpleDateFormat(pattern, Locale.getDefault())
    return format.format(date)
}