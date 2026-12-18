package com.example

import com.example.ui.screens.AzkarBannerPeriod
import com.example.ui.screens.AzkarBannerSchedule
import org.junit.Assert.assertEquals
import org.junit.Test
import java.util.Calendar

class AzkarBannerScheduleTest {

    @Test
    fun `all 24 hours map to the expected time period`() {
        for (hour in 4..11) {
            assertEquals("Hour $hour", AzkarBannerPeriod.MORNING, AzkarBannerSchedule.getPeriodForHour(hour))
        }
        for (hour in 12..14) {
            assertEquals("Hour $hour", AzkarBannerPeriod.AFTER_PRAYER, AzkarBannerSchedule.getPeriodForHour(hour))
        }
        for (hour in 15..20) {
            assertEquals("Hour $hour", AzkarBannerPeriod.EVENING, AzkarBannerSchedule.getPeriodForHour(hour))
        }
        for (hour in listOf(21, 22, 23, 0, 1, 2, 3)) {
            assertEquals("Hour $hour", AzkarBannerPeriod.SLEEP, AzkarBannerSchedule.getPeriodForHour(hour))
        }
    }

    @Test
    fun `calendar instance resolves boundary minutes accurately`() {
        val cal = Calendar.getInstance()

        cal.set(Calendar.HOUR_OF_DAY, 3)
        cal.set(Calendar.MINUTE, 59)
        assertEquals(AzkarBannerPeriod.SLEEP, AzkarBannerSchedule.getCurrentPeriod(cal))

        cal.set(Calendar.HOUR_OF_DAY, 4)
        cal.set(Calendar.MINUTE, 0)
        assertEquals(AzkarBannerPeriod.MORNING, AzkarBannerSchedule.getCurrentPeriod(cal))

        cal.set(Calendar.HOUR_OF_DAY, 11)
        cal.set(Calendar.MINUTE, 59)
        assertEquals(AzkarBannerPeriod.MORNING, AzkarBannerSchedule.getCurrentPeriod(cal))

        cal.set(Calendar.HOUR_OF_DAY, 12)
        cal.set(Calendar.MINUTE, 0)
        assertEquals(AzkarBannerPeriod.AFTER_PRAYER, AzkarBannerSchedule.getCurrentPeriod(cal))

        cal.set(Calendar.HOUR_OF_DAY, 14)
        cal.set(Calendar.MINUTE, 59)
        assertEquals(AzkarBannerPeriod.AFTER_PRAYER, AzkarBannerSchedule.getCurrentPeriod(cal))

        cal.set(Calendar.HOUR_OF_DAY, 15)
        cal.set(Calendar.MINUTE, 0)
        assertEquals(AzkarBannerPeriod.EVENING, AzkarBannerSchedule.getCurrentPeriod(cal))

        cal.set(Calendar.HOUR_OF_DAY, 20)
        cal.set(Calendar.MINUTE, 59)
        assertEquals(AzkarBannerPeriod.EVENING, AzkarBannerSchedule.getCurrentPeriod(cal))

        cal.set(Calendar.HOUR_OF_DAY, 21)
        cal.set(Calendar.MINUTE, 0)
        assertEquals(AzkarBannerPeriod.SLEEP, AzkarBannerSchedule.getCurrentPeriod(cal))
    }

    @Test
    fun `ordered slides start with current period followed by circular daily order and static ruqyah 5th slide`() {
        assertEquals(
            listOf(
                AzkarBannerPeriod.MORNING,
                AzkarBannerPeriod.AFTER_PRAYER,
                AzkarBannerPeriod.EVENING,
                AzkarBannerPeriod.SLEEP,
                AzkarBannerPeriod.RUQYAH
            ),
            AzkarBannerSchedule.getOrderedSlidesForPeriod(AzkarBannerPeriod.MORNING).map { it.period }
        )

        assertEquals(
            listOf(
                AzkarBannerPeriod.AFTER_PRAYER,
                AzkarBannerPeriod.EVENING,
                AzkarBannerPeriod.SLEEP,
                AzkarBannerPeriod.MORNING,
                AzkarBannerPeriod.RUQYAH
            ),
            AzkarBannerSchedule.getOrderedSlidesForPeriod(AzkarBannerPeriod.AFTER_PRAYER).map { it.period }
        )

        assertEquals(
            listOf(
                AzkarBannerPeriod.EVENING,
                AzkarBannerPeriod.SLEEP,
                AzkarBannerPeriod.MORNING,
                AzkarBannerPeriod.AFTER_PRAYER,
                AzkarBannerPeriod.RUQYAH
            ),
            AzkarBannerSchedule.getOrderedSlidesForPeriod(AzkarBannerPeriod.EVENING).map { it.period }
        )

        val sleepSlides = AzkarBannerSchedule.getOrderedSlidesForPeriod(AzkarBannerPeriod.SLEEP)
        assertEquals(
            listOf(
                AzkarBannerPeriod.SLEEP,
                AzkarBannerPeriod.MORNING,
                AzkarBannerPeriod.AFTER_PRAYER,
                AzkarBannerPeriod.EVENING,
                AzkarBannerPeriod.RUQYAH
            ),
            sleepSlides.map { it.period }
        )

        val ruqyahSlide = sleepSlides.last()
        assertEquals("الرقية الشرعية", ruqyahSlide.title)
        assertEquals("احمِ نفسك في كل وقت", ruqyahSlide.subtitle)
    }
}
