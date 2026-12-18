package com.example

import android.app.AlarmManager
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.AzkarCatalogMeta
import com.example.reminder.SalawatScheduler
import com.example.ui.screens.AzkarDetailTarget
import com.example.ui.screens.AzkarSegment
import com.example.util.AzkarReadingStateManager
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class SalawatAndAzkarStateTest {

    private lateinit var context: Context

    @Before
    fun setUp() {
        context = ApplicationProvider.getApplicationContext()
        context.getSharedPreferences(SalawatScheduler.PREFS_NAME, Context.MODE_PRIVATE)
            .edit().clear().commit()
        context.getSharedPreferences("azkar_reading_state", Context.MODE_PRIVATE)
            .edit().clear().commit()
    }

    @Test
    fun `fresh install enables salawat reminder once with 30 min interval and schedules alarm`() {
        val applied = SalawatScheduler.initializeDefaultIfFreshInstall(context) { true }

        assertTrue(applied)
        assertTrue(SalawatScheduler.isReminderEnabled(context))
        assertEquals(30, SalawatScheduler.getIntervalMinutes(context))

        val prefs = context.getSharedPreferences(SalawatScheduler.PREFS_NAME, Context.MODE_PRIVATE)
        assertTrue(prefs.getBoolean(SalawatScheduler.KEY_DEFAULT_APPLIED, false))

        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val shadowAlarm = Shadows.shadowOf(alarmManager)
        assertNotNull(shadowAlarm.nextScheduledAlarm)
    }

    @Test
    fun `after user disables salawat manually subsequent launches never re-enable it`() {
        assertTrue(SalawatScheduler.initializeDefaultIfFreshInstall(context) { true })
        SalawatScheduler.setReminderEnabled(context, false, 30)
        assertFalse(SalawatScheduler.isReminderEnabled(context))

        // Simulate app restart or update
        val secondRunApplied = SalawatScheduler.initializeDefaultIfFreshInstall(context) { true }
        assertFalse(secondRunApplied)
        assertFalse(SalawatScheduler.isReminderEnabled(context))
    }

    @Test
    fun `upgrade from older version does not auto-enable salawat`() {
        val applied = SalawatScheduler.initializeDefaultIfFreshInstall(context) { false }

        assertFalse(applied)
        assertFalse(SalawatScheduler.isReminderEnabled(context))

        val prefs = context.getSharedPreferences(SalawatScheduler.PREFS_NAME, Context.MODE_PRIVATE)
        assertTrue(prefs.getBoolean(SalawatScheduler.KEY_DEFAULT_APPLIED, false))
    }

    @Test
    fun `azkar reading state manager persists and restores scroll positions and active target`() {
        AzkarReadingStateManager.saveSelectedSegment(context, AzkarSegment.FAVORITES)
        AzkarReadingStateManager.saveShowAllCategories(context, true)
        AzkarReadingStateManager.saveMainScrollPosition(context, 18, 240)

        val ruqyahTarget = AzkarDetailTarget.Category(
            AzkarCatalogMeta.getCategoryMeta(AzkarCatalogMeta.CATEGORY_RUQYAH)
        )
        AzkarReadingStateManager.saveActiveTarget(context, ruqyahTarget)
        AzkarReadingStateManager.saveDetailScrollPosition(context, ruqyahTarget.storageKey, 5, 95)
        AzkarReadingStateManager.saveDetailChipScroll(context, ruqyahTarget.storageKey, 120)
        AzkarReadingStateManager.saveDetailChapterFilter(context, ruqyahTarget.storageKey, "الرقية من السنة النبوية")

        assertEquals(AzkarSegment.FAVORITES, AzkarReadingStateManager.getSelectedSegment(context))
        assertTrue(AzkarReadingStateManager.getShowAllCategories(context))
        assertEquals(18 to 240, AzkarReadingStateManager.getMainScrollPosition(context))

        val restoredTarget = AzkarReadingStateManager.getActiveTarget(context)
        assertTrue(restoredTarget is AzkarDetailTarget.Category)
        assertEquals(AzkarCatalogMeta.CATEGORY_RUQYAH, (restoredTarget as AzkarDetailTarget.Category).meta.key)
        assertEquals(5 to 95, AzkarReadingStateManager.getDetailScrollPosition(context, ruqyahTarget.storageKey))
        assertEquals(120, AzkarReadingStateManager.getDetailChipScroll(context, ruqyahTarget.storageKey))
        assertEquals("الرقية من السنة النبوية", AzkarReadingStateManager.getDetailChapterFilter(context, ruqyahTarget.storageKey))

        AzkarReadingStateManager.saveActiveTarget(context, null)
        assertNull(AzkarReadingStateManager.getActiveTarget(context))
    }
}
