package com.relaylab.common

import java.util.Calendar
import kotlin.test.Test
import kotlin.test.assertEquals

class DateUtilsTest {

    private fun calendarOf(year: Int, month: Int, day: Int, hour: Int, minute: Int): Calendar =
        Calendar.getInstance().apply {
            set(year, month, day, hour, minute, 0)
            set(Calendar.MILLISECOND, 0)
        }

    @Test
    fun dayStartHourが0なら通常の日付境界と一致する() {
        val input = calendarOf(2026, Calendar.AUGUST, 17, 15, 30)
        val expected = calendarOf(2026, Calendar.AUGUST, 17, 0, 0)
        assertEquals(expected.timeInMillis, DateUtils.startOfLogicalDay(input.timeInMillis, 0))
    }

    @Test
    fun 区切り4時なら深夜2時は前日の続きとして扱われる() {
        val input = calendarOf(2026, Calendar.AUGUST, 17, 2, 0)
        val expected = calendarOf(2026, Calendar.AUGUST, 16, 4, 0)
        assertEquals(expected.timeInMillis, DateUtils.startOfLogicalDay(input.timeInMillis, 4))
    }

    @Test
    fun 区切り4時で4時ちょうどはその日の開始として扱われる() {
        val input = calendarOf(2026, Calendar.AUGUST, 17, 4, 0)
        val expected = calendarOf(2026, Calendar.AUGUST, 17, 4, 0)
        assertEquals(expected.timeInMillis, DateUtils.startOfLogicalDay(input.timeInMillis, 4))
    }

    @Test
    fun 区切り4時で23時59分はその日のうちとして扱われる() {
        val input = calendarOf(2026, Calendar.AUGUST, 17, 23, 59)
        val expected = calendarOf(2026, Calendar.AUGUST, 17, 4, 0)
        assertEquals(expected.timeInMillis, DateUtils.startOfLogicalDay(input.timeInMillis, 4))
    }
}
