package com.example.reminder

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.SystemClock

object SalawatScheduler {

    const val PREFS_NAME = "salawat_reminder_prefs"
    const val KEY_ENABLED = "key_salawat_enabled"
    const val KEY_INTERVAL = "key_salawat_interval_minutes"
    const val KEY_DEFAULT_APPLIED = "salawat_default_applied"
    const val DEFAULT_INTERVAL_MINUTES = 30

    private const val REQUEST_CODE = 2001

    fun isFreshInstall(context: Context): Boolean {
        return try {
            val packageInfo = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                context.packageManager.getPackageInfo(
                    context.packageName,
                    PackageManager.PackageInfoFlags.of(0)
                )
            } else {
                @Suppress("DEPRECATION")
                context.packageManager.getPackageInfo(context.packageName, 0)
            }
            packageInfo.firstInstallTime == packageInfo.lastUpdateTime
        } catch (e: Exception) {
            false
        }
    }

    /**
     * يُفعّل تذكير الصلاة على النبي ﷺ تلقائياً (كل 30 دقيقة) عند التثبيت الجديد فقط
     * ولمرة واحدة عبر علامة salawat_default_applied، دون التأثير على المستخدمين الحاليين
     * عند التحديث أو إعادة التفعيل بعد تعطيل المستخدم له يدوياً.
     */
    fun initializeDefaultIfFreshInstall(
        context: Context,
        freshInstallCheck: () -> Boolean = { isFreshInstall(context) }
    ): Boolean {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        if (prefs.getBoolean(KEY_DEFAULT_APPLIED, false)) {
            return false
        }

        val shouldEnable = !prefs.contains(KEY_ENABLED) && freshInstallCheck()
        return if (shouldEnable) {
            val interval = prefs.getInt(KEY_INTERVAL, DEFAULT_INTERVAL_MINUTES)
            prefs.edit()
                .putBoolean(KEY_ENABLED, true)
                .putInt(KEY_INTERVAL, interval)
                .putBoolean(KEY_DEFAULT_APPLIED, true)
                .apply()
            scheduleNextAlarm(context, interval)
            true
        } else {
            prefs.edit()
                .putBoolean(KEY_DEFAULT_APPLIED, true)
                .apply()
            false
        }
    }

    fun isReminderEnabled(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean(KEY_ENABLED, false)
    }

    fun getIntervalMinutes(context: Context): Int {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getInt(KEY_INTERVAL, DEFAULT_INTERVAL_MINUTES)
    }

    fun saveIntervalMinutes(context: Context, intervalMinutes: Int) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putInt(KEY_INTERVAL, intervalMinutes).apply()
    }

    fun setReminderEnabled(context: Context, enabled: Boolean, intervalMinutes: Int) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit()
            .putBoolean(KEY_ENABLED, enabled)
            .putInt(KEY_INTERVAL, intervalMinutes)
            .putBoolean(KEY_DEFAULT_APPLIED, true)
            .apply()

        if (enabled) {
            scheduleNextAlarm(context, intervalMinutes)
        } else {
            cancelAlarm(context)
        }
    }

    fun scheduleNextAlarm(context: Context, intervalMinutes: Int) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
        val intent = Intent(context, SalawatReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            REQUEST_CODE,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val triggerTime = SystemClock.elapsedRealtime() + intervalMinutes * 60 * 1000L

        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                alarmManager.setAndAllowWhileIdle(
                    AlarmManager.ELAPSED_REALTIME_WAKEUP,
                    triggerTime,
                    pendingIntent
                )
            } else {
                alarmManager.set(
                    AlarmManager.ELAPSED_REALTIME_WAKEUP,
                    triggerTime,
                    pendingIntent
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun rescheduleIfEnabled(context: Context) {
        if (isReminderEnabled(context)) {
            val interval = getIntervalMinutes(context)
            scheduleNextAlarm(context, interval)
        }
    }

    fun cancelAlarm(context: Context) {
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
        val intent = Intent(context, SalawatReceiver::class.java)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            REQUEST_CODE,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        try {
            alarmManager.cancel(pendingIntent)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
