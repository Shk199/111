package com.example.util

import android.content.Context
import android.content.SharedPreferences
import com.example.data.local.AzkarCatalogMeta
import com.example.ui.screens.AzkarDetailTarget
import com.example.ui.screens.AzkarSegment

/**
 * يحفظ ويسترجع حالة التصفح ومواضع التمرير في قسم الأذكار فقط
 * لضمان البقاء عند نفس الباب والموضع عند التنقل بين الشاشات أو إعادة تشغيل التطبيق.
 */
object AzkarReadingStateManager {

    private const val PREFS_NAME = "azkar_reading_state"

    private const val KEY_SELECTED_SEGMENT = "selected_segment"
    private const val KEY_SHOW_ALL_CATEGORIES = "show_all_categories"
    private const val KEY_MAIN_SCROLL_INDEX = "main_scroll_index"
    private const val KEY_MAIN_SCROLL_OFFSET = "main_scroll_offset"

    private const val KEY_ACTIVE_TARGET_TYPE = "active_target_type"
    private const val KEY_ACTIVE_TARGET_CATEGORY_KEY = "active_target_category_key"
    private const val KEY_ACTIVE_TARGET_CHAPTER_TITLE = "active_target_chapter_title"
    private const val KEY_ACTIVE_TARGET_EMOJI = "active_target_emoji"

    private const val TARGET_TYPE_NONE = ""
    private const val TARGET_TYPE_CATEGORY = "category"
    private const val TARGET_TYPE_CHAPTER = "chapter"

    private fun prefs(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    }

    fun getSelectedSegment(context: Context): AzkarSegment {
        val raw = prefs(context).getString(KEY_SELECTED_SEGMENT, AzkarSegment.CATEGORIES.name)
        return AzkarSegment.entries.find { it.name == raw } ?: AzkarSegment.CATEGORIES
    }

    fun saveSelectedSegment(context: Context, segment: AzkarSegment) {
        prefs(context).edit().putString(KEY_SELECTED_SEGMENT, segment.name).apply()
    }

    fun getShowAllCategories(context: Context): Boolean {
        return prefs(context).getBoolean(KEY_SHOW_ALL_CATEGORIES, false)
    }

    fun saveShowAllCategories(context: Context, showAll: Boolean) {
        prefs(context).edit().putBoolean(KEY_SHOW_ALL_CATEGORIES, showAll).apply()
    }

    fun getMainScrollPosition(context: Context): Pair<Int, Int> {
        val p = prefs(context)
        val index = p.getInt(KEY_MAIN_SCROLL_INDEX, 0).coerceAtLeast(0)
        val offset = p.getInt(KEY_MAIN_SCROLL_OFFSET, 0).coerceAtLeast(0)
        return index to offset
    }

    fun saveMainScrollPosition(context: Context, index: Int, offset: Int) {
        prefs(context).edit()
            .putInt(KEY_MAIN_SCROLL_INDEX, index.coerceAtLeast(0))
            .putInt(KEY_MAIN_SCROLL_OFFSET, offset.coerceAtLeast(0))
            .apply()
    }

    fun getActiveTarget(context: Context): AzkarDetailTarget? {
        val p = prefs(context)
        return when (p.getString(KEY_ACTIVE_TARGET_TYPE, TARGET_TYPE_NONE)) {
            TARGET_TYPE_CATEGORY -> {
                val categoryKey = p.getString(KEY_ACTIVE_TARGET_CATEGORY_KEY, "") ?: ""
                if (categoryKey.isBlank()) null
                else AzkarDetailTarget.Category(AzkarCatalogMeta.getCategoryMeta(categoryKey))
            }
            TARGET_TYPE_CHAPTER -> {
                val title = p.getString(KEY_ACTIVE_TARGET_CHAPTER_TITLE, "") ?: ""
                if (title.isBlank()) null
                else {
                    val categoryKey = p.getString(KEY_ACTIVE_TARGET_CATEGORY_KEY, AzkarCatalogMeta.CATEGORY_GENERAL)
                        ?: AzkarCatalogMeta.CATEGORY_GENERAL
                    val emoji = p.getString(KEY_ACTIVE_TARGET_EMOJI, null)
                        ?: AzkarCatalogMeta.getChapterEmoji(categoryKey, title)
                    AzkarDetailTarget.Chapter(title = title, categoryKey = categoryKey, emoji = emoji)
                }
            }
            else -> null
        }
    }

    fun saveActiveTarget(context: Context, target: AzkarDetailTarget?) {
        val editor = prefs(context).edit()
        when (target) {
            null -> {
                editor.putString(KEY_ACTIVE_TARGET_TYPE, TARGET_TYPE_NONE)
                    .remove(KEY_ACTIVE_TARGET_CATEGORY_KEY)
                    .remove(KEY_ACTIVE_TARGET_CHAPTER_TITLE)
                    .remove(KEY_ACTIVE_TARGET_EMOJI)
            }
            is AzkarDetailTarget.Category -> {
                editor.putString(KEY_ACTIVE_TARGET_TYPE, TARGET_TYPE_CATEGORY)
                    .putString(KEY_ACTIVE_TARGET_CATEGORY_KEY, target.meta.key)
                    .remove(KEY_ACTIVE_TARGET_CHAPTER_TITLE)
                    .remove(KEY_ACTIVE_TARGET_EMOJI)
            }
            is AzkarDetailTarget.Chapter -> {
                editor.putString(KEY_ACTIVE_TARGET_TYPE, TARGET_TYPE_CHAPTER)
                    .putString(KEY_ACTIVE_TARGET_CATEGORY_KEY, target.categoryKey)
                    .putString(KEY_ACTIVE_TARGET_CHAPTER_TITLE, target.title)
                    .putString(KEY_ACTIVE_TARGET_EMOJI, target.emoji)
            }
        }
        editor.apply()
    }

    fun getDetailScrollPosition(context: Context, targetKey: String): Pair<Int, Int> {
        val p = prefs(context)
        val index = p.getInt("detail_scroll_index_$targetKey", 0).coerceAtLeast(0)
        val offset = p.getInt("detail_scroll_offset_$targetKey", 0).coerceAtLeast(0)
        return index to offset
    }

    fun saveDetailScrollPosition(context: Context, targetKey: String, index: Int, offset: Int) {
        prefs(context).edit()
            .putInt("detail_scroll_index_$targetKey", index.coerceAtLeast(0))
            .putInt("detail_scroll_offset_$targetKey", offset.coerceAtLeast(0))
            .apply()
    }

    fun getDetailChipScroll(context: Context, targetKey: String): Int {
        return prefs(context).getInt("detail_chip_scroll_$targetKey", 0).coerceAtLeast(0)
    }

    fun saveDetailChipScroll(context: Context, targetKey: String, scrollOffset: Int) {
        prefs(context).edit()
            .putInt("detail_chip_scroll_$targetKey", scrollOffset.coerceAtLeast(0))
            .apply()
    }

    fun getDetailChapterFilter(context: Context, targetKey: String): String? {
        val value = prefs(context).getString("detail_chapter_filter_$targetKey", null)
        return value?.takeIf { it.isNotBlank() }
    }

    fun saveDetailChapterFilter(context: Context, targetKey: String, chapterFilter: String?) {
        val editor = prefs(context).edit()
        if (chapterFilter.isNullOrBlank()) {
            editor.remove("detail_chapter_filter_$targetKey")
        } else {
            editor.putString("detail_chapter_filter_$targetKey", chapterFilter)
        }
        editor.apply()
    }
}
