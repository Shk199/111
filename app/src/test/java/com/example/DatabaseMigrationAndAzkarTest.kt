package com.example

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.local.AzkarCatalogMeta
import com.example.data.local.PrayerAzkarData
import com.example.data.local.TasbeehDatabase
import com.example.ui.screens.matchesArabicQuery
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class DatabaseMigrationAndAzkarTest {

    @Test
    fun `migration 1 to 2 preserves existing counts and inserts prayer azkar without overwrite`(): Unit = runBlocking {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val dbName = "test_migration_azkar.db"
        context.deleteDatabase(dbName)

        // 1. Create v1 schema manually and insert an existing user dhikr with counts
        val sqliteDb = context.openOrCreateDatabase(dbName, Context.MODE_PRIVATE, null)
        sqliteDb.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `azkar` (
                `id` INTEGER NOT NULL,
                `arabicText` TEXT NOT NULL,
                `virtue` TEXT NOT NULL,
                `targetCount` INTEGER NOT NULL,
                `todayCount` INTEGER NOT NULL,
                `totalCount` INTEGER NOT NULL,
                `lastUpdatedDate` TEXT NOT NULL,
                `orderIndex` INTEGER NOT NULL,
                PRIMARY KEY(`id`)
            )
            """.trimIndent()
        )
        sqliteDb.execSQL(
            """
            CREATE TABLE IF NOT EXISTS `daily_stats` (
                `date` TEXT NOT NULL,
                `totalCount` INTEGER NOT NULL,
                `dayName` TEXT NOT NULL,
                PRIMARY KEY(`date`)
            )
            """.trimIndent()
        )
        sqliteDb.execSQL(
            """
            INSERT INTO azkar (id, arabicText, virtue, targetCount, todayCount, totalCount, lastUpdatedDate, orderIndex)
            VALUES (1, 'سُبْحَانَ اللَّهِ وَبِحَمْدِهِ، سُبْحَانَ اللَّهِ الْعَظِيمِ', 'فضل', 100, 42, 350, '2026-12-17', 1)
            """.trimIndent()
        )
        sqliteDb.version = 1
        sqliteDb.close()

        // 2. Open with Room v2 + MIGRATION_1_2
        val roomDb = Room.databaseBuilder(context, TasbeehDatabase::class.java, dbName)
            .addMigrations(TasbeehDatabase.MIGRATION_1_2)
            .allowMainThreadQueries()
            .build()

        val dao = roomDb.tasbeehDao()
        dao.insertAllAzkar(TasbeehDatabase.INITIAL_AZKAR)

        val allAzkar = dao.getAllAzkar().first()
        val preserved = allAzkar.find { it.id == 1 }!!

        assertEquals(42, preserved.todayCount)
        assertEquals(350, preserved.totalCount)
        assertEquals("general", preserved.category)
        assertEquals("", preserved.chapter)
        assertFalse(preserved.isFavorite)

        // All 14 general + 56 prayer + 94 categories + 7 new ruqyah = 171 items with unique IDs
        assertEquals(171, TasbeehDatabase.INITIAL_AZKAR.size)
        assertEquals(TasbeehDatabase.INITIAL_AZKAR.size, TasbeehDatabase.INITIAL_AZKAR.map { it.id }.distinct().size)
        assertEquals(TasbeehDatabase.INITIAL_AZKAR.size, allAzkar.size)
        assertTrue(allAzkar.any { it.id == 1000 && it.category == "prayer" })
        assertTrue(allAzkar.any { it.id == 1055 && it.category == "prayer" })
        assertTrue(allAzkar.any { it.id == 1100 && it.category == "food" })
        assertTrue(allAzkar.any { it.id == 1193 && it.category == "social" })
        assertTrue(allAzkar.any { it.id == 1200 && it.category == "ruqyah" })
        assertTrue(allAzkar.any { it.id == 1206 && it.category == "ruqyah" })
        AzkarCatalogMeta.ALL_CATEGORIES.forEach { meta ->
            assertTrue("Missing items for category ${meta.key}", allAzkar.any { it.category == meta.key })
        }

        // Verify Ruqyah category builder combines 7 new DB items + 5 reused existing items = 12 distinct items
        val ruqyahViewItems = com.example.data.local.RuqyahAzkarData.buildRuqyahCategoryItems(allAzkar)
        assertEquals(12, ruqyahViewItems.size)
        assertEquals(12, ruqyahViewItems.map { it.id }.distinct().size)

        // Verify favorite toggle persists
        dao.setFavorite(1000, true)
        val favItem = dao.getDhikrById(1000).first()!!
        assertTrue(favItem.isFavorite)

        roomDb.close()
        context.deleteDatabase(dbName)
    }

    @Test
    fun `arabic search ignores diacritics and matches prayer chapters and texts`() {
        assertTrue(matchesArabicQuery("سُبْحَانَ رَبِّيَ الْعَظِيمِ", "سبحان ربي العظيم"))
        assertTrue(matchesArabicQuery("دعاء الاستفتاح", "الاستفتاح"))
        assertTrue(matchesArabicQuery("عند الأذان", "اذان"))
        assertFalse(matchesArabicQuery("سُبْحَانَ رَبِّيَ الْعَظِيمِ", "الحمد لله"))
    }
}
