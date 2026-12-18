package com.example.ui.screens

import java.util.Calendar

enum class AzkarBannerPeriod(
    val id: String,
    val emoji: String,
    val title: String,
    val subtitle: String
) {
    MORNING(
        id = "morning",
        emoji = "☀️",
        title = "أذكار الصباح",
        subtitle = "ابدأ يومك بذكر الله"
    ),
    AFTER_PRAYER(
        id = "after_prayer",
        emoji = "🕌",
        title = "أذكار بعد الصلاة",
        subtitle = "ازدد ثواباً بعد كل صلاة"
    ),
    EVENING(
        id = "evening",
        emoji = "🌇",
        title = "أذكار المساء",
        subtitle = "اختم يومك بذكر الله • الأفضل قبل المغرب"
    ),
    SLEEP(
        id = "sleep",
        emoji = "🌙",
        title = "أذكار النوم",
        subtitle = "ادعُ الله قبل النوم"
    ),
    RUQYAH(
        id = "ruqyah",
        emoji = "🛡️",
        title = "الرقية الشرعية",
        subtitle = "احمِ نفسك في كل وقت"
    )
}

/**
 * ثوابت ومواعيد التبديل التلقائي لبانر صفحة الأذكار حسب التوقيت المحلي للجهاز.
 * التعديل على الساعات هنا ينعكس تلقائياً على حساب الشريحة الحالية وترتيبها الدائري،
 * مع بقاء شريحة الرقية الشرعية ثابتة كشريحة خامسة غير مرتبطة بوقت.
 */
object AzkarBannerSchedule {
    const val MORNING_START_HOUR = 4        // 04:00 - 11:59
    const val MORNING_END_HOUR = 11

    const val AFTER_PRAYER_START_HOUR = 12  // 12:00 - 14:59
    const val AFTER_PRAYER_END_HOUR = 14

    const val EVENING_START_HOUR = 15       // 15:00 - 20:59
    const val EVENING_END_HOUR = 20

    const val SLEEP_START_HOUR = 21         // 21:00 - 03:59
    const val SLEEP_END_HOUR = 3

    const val AUTO_REFRESH_INTERVAL_MS = 60_000L

    private val DAILY_CYCLE = listOf(
        AzkarBannerPeriod.MORNING,
        AzkarBannerPeriod.AFTER_PRAYER,
        AzkarBannerPeriod.EVENING,
        AzkarBannerPeriod.SLEEP
    )

    fun getCurrentPeriod(calendar: Calendar = Calendar.getInstance()): AzkarBannerPeriod {
        val hourOfDay = calendar.get(Calendar.HOUR_OF_DAY)
        return getPeriodForHour(hourOfDay)
    }

    fun getPeriodForHour(hourOfDay: Int): AzkarBannerPeriod {
        val normalizedHour = ((hourOfDay % 24) + 24) % 24
        return when {
            isHourInRange(normalizedHour, MORNING_START_HOUR, MORNING_END_HOUR) -> AzkarBannerPeriod.MORNING
            isHourInRange(normalizedHour, AFTER_PRAYER_START_HOUR, AFTER_PRAYER_END_HOUR) -> AzkarBannerPeriod.AFTER_PRAYER
            isHourInRange(normalizedHour, EVENING_START_HOUR, EVENING_END_HOUR) -> AzkarBannerPeriod.EVENING
            isHourInRange(normalizedHour, SLEEP_START_HOUR, SLEEP_END_HOUR) -> AzkarBannerPeriod.SLEEP
            else -> AzkarBannerPeriod.SLEEP
        }
    }

    fun getOrderedSlidesForPeriod(currentPeriod: AzkarBannerPeriod): List<AzkarBannerSlide> {
        val startIndex = DAILY_CYCLE.indexOf(currentPeriod).coerceAtLeast(0)
        val timedSlides = List(DAILY_CYCLE.size) { offset ->
            val period = DAILY_CYCLE[(startIndex + offset) % DAILY_CYCLE.size]
            AzkarBannerSlide(
                id = period.id,
                period = period,
                emoji = period.emoji,
                title = period.title,
                subtitle = period.subtitle
            )
        }
        val staticRuqyahSlide = AzkarBannerSlide(
            id = AzkarBannerPeriod.RUQYAH.id,
            period = AzkarBannerPeriod.RUQYAH,
            emoji = AzkarBannerPeriod.RUQYAH.emoji,
            title = AzkarBannerPeriod.RUQYAH.title,
            subtitle = AzkarBannerPeriod.RUQYAH.subtitle
        )
        return timedSlides + staticRuqyahSlide
    }

    fun millisUntilNextMinute(calendar: Calendar = Calendar.getInstance()): Long {
        val seconds = calendar.get(Calendar.SECOND)
        val millis = calendar.get(Calendar.MILLISECOND)
        val elapsedInMinute = seconds * 1000L + millis
        return (AUTO_REFRESH_INTERVAL_MS - elapsedInMinute).coerceIn(1_000L, AUTO_REFRESH_INTERVAL_MS)
    }

    private fun isHourInRange(hour: Int, startHour: Int, endHour: Int): Boolean {
        return if (startHour <= endHour) {
            hour in startHour..endHour
        } else {
            hour >= startHour || hour <= endHour
        }
    }
}
