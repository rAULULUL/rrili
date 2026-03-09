package com.example.callendar.utils

import org.junit.Test
import org.junit.Assert.*
import java.util.TimeZone

class TimeZoneUtilsTest {

    @Test
    fun testIdentifyTimeZoneByCode() {
        assertEquals("America/New_York", identifyTimeZoneByCode("EST"))
        assertEquals("America/New_York", identifyTimeZoneByCode("EDT"))
        assertEquals("Asia/Shanghai", identifyTimeZoneByCode("CHN"))
        assertEquals("Asia/Tokyo", identifyTimeZoneByCode("JST"))
    }

    @Test
    fun testOutputTimezoneOffsetString() {
        assertEquals("-0400", outputTimezoneOffsetString("EST"))
        assertEquals("+0800", outputTimezoneOffsetString("CHN"))
        assertEquals("+0900", outputTimezoneOffsetString("JST"))
    }
}