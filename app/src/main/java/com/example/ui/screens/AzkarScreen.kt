package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.data.local.AzkarCatalogMeta
import com.example.data.local.PrayerAzkarData
import com.example.data.model.DhikrItem
import com.example.data.model.MorningEveningCategory
import kotlinx.coroutines.delay
import com.example.ui.theme.AccentGold
import com.example.ui.theme.AppBackground
import com.example.ui.theme.CardBackground
import com.example.ui.theme.CardBorder
import com.example.ui.theme.MutedPurple
import com.example.ui.theme.PrimaryPurple
import com.example.ui.theme.PrimaryPurpleLight
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

private enum class AzkarSegment {
    CATEGORIES,
    FAVORITES
}

@Composable
fun AzkarScreen(
    azkarList: List<DhikrItem>,
    onSelectForTasbeeh: (DhikrItem) -> Unit,
    onToggleFavorite: (DhikrItem) -> Unit = {},
    onOpenMorningEvening: (MorningEveningCategory) -> Unit = {},
    onOpenMorningEveningReminderSettings: () -> Unit = {},
    onOpenSalawatReminderSettings: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedSegment by remember { mutableStateOf(AzkarSegment.CATEGORIES) }
    var showAllCategories by remember { mutableStateOf(false) }
    var activeDetailTarget by remember { mutableStateOf<AzkarDetailTarget?>(null) }
    var showReminderPicker by remember { mutableStateOf(false) }

    val detailTarget = activeDetailTarget
    if (detailTarget != null) {
        AzkarDetailsView(
            target = detailTarget,
            allAzkar = azkarList,
            onBack = { activeDetailTarget = null },
            onSelectForTasbeeh = onSelectForTasbeeh,
            onToggleFavorite = onToggleFavorite,
            modifier = modifier
        )
        return
    }

    var currentPeriod by remember { mutableStateOf(AzkarBannerSchedule.getCurrentPeriod()) }
    val bannerSlides = remember { AzkarBannerSchedule.getOrderedSlidesForPeriod(currentPeriod) }

    // تحديث الحساب كل دقيقة أثناء بقاء الصفحة مفتوحة
    LaunchedEffect(Unit) {
        delay(AzkarBannerSchedule.millisUntilNextMinute())
        while (true) {
            val latestPeriod = AzkarBannerSchedule.getCurrentPeriod()
            if (latestPeriod != currentPeriod) {
                currentPeriod = latestPeriod
            }
            delay(AzkarBannerSchedule.AUTO_REFRESH_INTERVAL_MS)
        }
    }

    // تحديث الحساب عند العودة للتطبيق (ON_RESUME)
    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                val latestPeriod = AzkarBannerSchedule.getCurrentPeriod()
                if (latestPeriod != currentPeriod) {
                    currentPeriod = latestPeriod
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    // Group all azkar into ordered chapters
    val chapterSummaries = remember(azkarList) {
        val grouped = linkedMapOf<String, MutableList<DhikrItem>>()
        azkarList.forEach { item ->
            val chapterTitle = item.chapter.ifBlank { AzkarCatalogMeta.DEFAULT_GENERAL_CHAPTER }
            grouped.getOrPut(chapterTitle) { mutableListOf() }.add(item)
        }
        grouped.map { (title, items) ->
            val categoryKey = items.firstOrNull()?.category ?: AzkarCatalogMeta.CATEGORY_GENERAL
            AzkarChapterSummary(
                title = title,
                categoryKey = categoryKey,
                emoji = AzkarCatalogMeta.getChapterEmoji(categoryKey, title),
                count = items.size
            )
        }
    }

    val favoriteAzkar = remember(azkarList) {
        azkarList.filter { it.isFavorite }
    }

    val isSearching = searchQuery.isNotBlank()
    val matchingChapters = remember(searchQuery, chapterSummaries) {
        if (!isSearching) emptyList()
        else chapterSummaries.filter { matchesArabicQuery(it.title, searchQuery) }
    }
    val matchingAzkar = remember(searchQuery, azkarList) {
        if (!isSearching) emptyList()
        else azkarList.filter { matchesArabicQuery(it.arabicText, searchQuery) }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(AppBackground)
            .testTag("azkar_screen"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1) Header: "الأذكار" on the right + Circular Bell button on the left
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "الأذكار",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 26.sp
                    )
                )

                IconButton(
                    onClick = { showReminderPicker = true },
                    modifier = Modifier.testTag("azkar_bell_button")
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(42.dp)
                            .clip(CircleShape)
                            .background(CardBackground)
                            .border(1.dp, CardBorder, CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "إعدادات التذكير",
                            tint = PrimaryPurpleLight,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }
        }

        // 2) Search bar: Rounded corners, CardBackground, "بحث", diacritic-insensitive
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(CardBackground)
                    .border(1.dp, CardBorder, RoundedCornerShape(16.dp))
                    .padding(horizontal = 14.dp, vertical = 6.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "بحث",
                    tint = TextSecondary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    if (searchQuery.isEmpty()) {
                        Text(
                            text = "بحث",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = TextSecondary
                            )
                        )
                    }
                    BasicTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        singleLine = true,
                        textStyle = MaterialTheme.typography.bodyMedium.copy(
                            color = TextPrimary
                        ),
                        cursorBrush = SolidColor(PrimaryPurple),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("azkar_search_input")
                    )
                }
                if (searchQuery.isNotEmpty()) {
                    IconButton(
                        onClick = { searchQuery = "" },
                        modifier = Modifier.testTag("azkar_search_clear")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "مسح البحث",
                            tint = TextSecondary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }

        if (isSearching) {
            if (matchingChapters.isEmpty() && matchingAzkar.isEmpty()) {
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = CardBackground),
                        border = BorderStroke(1.dp, CardBorder),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 12.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(text = "🔍", fontSize = 32.sp)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "لا توجد نتائج مطابقة للبحث",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    color = TextPrimary,
                                    fontWeight = FontWeight.Bold
                                ),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            } else {
                if (matchingChapters.isNotEmpty()) {
                    item {
                        Text(
                            text = "الأبواب المطابقة (${matchingChapters.size})",
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = PrimaryPurpleLight,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                    items(matchingChapters, key = { "search_ch_${it.title}" }) { chapter ->
                        AzkarChapterRow(
                            chapter = chapter,
                            onClick = {
                                activeDetailTarget = AzkarDetailTarget.Chapter(
                                    title = chapter.title,
                                    categoryKey = chapter.categoryKey,
                                    emoji = chapter.emoji
                                )
                            }
                        )
                    }
                }

                if (matchingAzkar.isNotEmpty()) {
                    item {
                        Text(
                            text = "الأذكار المطابقة (${matchingAzkar.size})",
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = PrimaryPurpleLight,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                    itemsIndexed(matchingAzkar, key = { _, item -> "search_dhikr_${item.id}" }) { index, dhikr ->
                        DhikrCardItem(
                            index = index + 1,
                            dhikr = dhikr,
                            onTasbeehClick = { onSelectForTasbeeh(dhikr) },
                            onToggleFavorite = { onToggleFavorite(dhikr) }
                        )
                    }
                }
            }
        } else {
            // 3) Small subtitle: "اقرأ أذكارك اليومية"
            item {
                Text(
                    text = "اقرأ أذكارك اليومية",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = TextSecondary,
                        fontSize = 13.sp
                    )
                )
            }

            // 4) HorizontalPager Banner Carousel (4 slides - time-based order)
            item {
                AzkarBannerCarousel(
                    slides = bannerSlides,
                    activePeriod = currentPeriod,
                    onSlideStartClick = { slide ->
                        when (slide.period) {
                            AzkarBannerPeriod.MORNING -> onOpenMorningEvening(MorningEveningCategory.MORNING)
                            AzkarBannerPeriod.EVENING -> onOpenMorningEvening(MorningEveningCategory.EVENING)
                            AzkarBannerPeriod.AFTER_PRAYER -> activeDetailTarget = AzkarDetailTarget.Chapter(
                                title = PrayerAzkarData.CHAPTER_AFTER_SALAM,
                                categoryKey = AzkarCatalogMeta.CATEGORY_PRAYER,
                                emoji = "🕌"
                            )
                            AzkarBannerPeriod.SLEEP -> activeDetailTarget = AzkarDetailTarget.Category(
                                AzkarCatalogMeta.getCategoryMeta(AzkarCatalogMeta.CATEGORY_SLEEP)
                            )
                        }
                    }
                )
            }

            // 5) Segmented Tabs: "الفئات" (default) and "المفضلة"
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(CardBackground)
                        .border(1.dp, CardBorder, RoundedCornerShape(16.dp))
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    val isCategoriesSelected = selectedSegment == AzkarSegment.CATEGORIES
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (isCategoriesSelected) PrimaryPurple else Color.Transparent)
                            .clickable { selectedSegment = AzkarSegment.CATEGORIES }
                            .padding(vertical = 10.dp)
                            .testTag("azkar_tab_categories")
                    ) {
                        Text(
                            text = "الفئات",
                            style = MaterialTheme.typography.labelLarge.copy(
                                color = if (isCategoriesSelected) Color.White else TextSecondary,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }

                    val isFavoritesSelected = selectedSegment == AzkarSegment.FAVORITES
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (isFavoritesSelected) PrimaryPurple else Color.Transparent)
                            .clickable { selectedSegment = AzkarSegment.FAVORITES }
                            .padding(vertical = 10.dp)
                            .testTag("azkar_tab_favorites")
                    ) {
                        Text(
                            text = "المفضلة",
                            style = MaterialTheme.typography.labelLarge.copy(
                                color = if (isFavoritesSelected) Color.White else TextSecondary,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }
            }

            if (selectedSegment == AzkarSegment.CATEGORIES) {
                // 6) Categories 3-column grid
                item {
                    AzkarCategoryGrid(
                        showAllCategories = showAllCategories,
                        onToggleShowAll = { showAllCategories = !showAllCategories },
                        onCategoryClick = { meta ->
                            activeDetailTarget = AzkarDetailTarget.Category(meta)
                        }
                    )
                }

                // 7) "كل الأذكار" header + Chapters list
                item {
                    Text(
                        text = "كل الأذكار",
                        style = MaterialTheme.typography.titleLarge.copy(
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold,
                            fontSize = 19.sp
                        ),
                        modifier = Modifier.padding(top = 6.dp)
                    )
                }

                items(chapterSummaries, key = { it.title }) { chapter ->
                    AzkarChapterRow(
                        chapter = chapter,
                        onClick = {
                            activeDetailTarget = AzkarDetailTarget.Chapter(
                                title = chapter.title,
                                categoryKey = chapter.categoryKey,
                                emoji = chapter.emoji
                            )
                        }
                    )
                }
            } else {
                // 9) Favorites Tab
                if (favoriteAzkar.isEmpty()) {
                    item {
                        Card(
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = CardBackground),
                            border = BorderStroke(1.dp, CardBorder),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 8.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(32.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.StarBorder,
                                    contentDescription = null,
                                    tint = AccentGold,
                                    modifier = Modifier.size(44.dp)
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                Text(
                                    text = "لم تضف أي ذكر للمفضلة بعد",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        color = TextPrimary,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "اضغط على أيقونة النجمة في أي بطاقة ذكر لحفظه هنا",
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        color = TextSecondary
                                    ),
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                } else {
                    itemsIndexed(favoriteAzkar, key = { _, item -> "fav_${item.id}" }) { index, dhikr ->
                        DhikrCardItem(
                            index = index + 1,
                            dhikr = dhikr,
                            onTasbeehClick = { onSelectForTasbeeh(dhikr) },
                            onToggleFavorite = { onToggleFavorite(dhikr) }
                        )
                    }
                }
            }
        }
    }

    if (showReminderPicker) {
        ReminderSettingsPickerDialog(
            onDismiss = { showReminderPicker = false },
            onOpenMorningEveningReminder = onOpenMorningEveningReminderSettings,
            onOpenSalawatReminder = onOpenSalawatReminderSettings
        )
    }
}
