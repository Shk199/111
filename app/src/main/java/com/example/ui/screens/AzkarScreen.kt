package com.example.ui.screens

import android.content.Context
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ScrollState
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
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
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
import com.example.ui.theme.AccentGold
import com.example.ui.theme.AppBackground
import com.example.ui.theme.CardBackground
import com.example.ui.theme.CardBorder
import com.example.ui.theme.PrimaryPurple
import com.example.ui.theme.PrimaryPurpleLight
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.util.AzkarReadingStateManager
import kotlinx.coroutines.delay

@Stable
class AzkarReadingUiState(
    private val appContext: Context,
    initialSegment: AzkarSegment,
    initialShowAllCategories: Boolean,
    initialActiveTarget: AzkarDetailTarget?,
    val mainListState: LazyListState
) {
    var searchQuery by mutableStateOf("")
    var selectedSegment by mutableStateOf(initialSegment)
        private set
    var showAllCategories by mutableStateOf(initialShowAllCategories)
        private set
    var activeDetailTarget by mutableStateOf(initialActiveTarget)
        private set
    var hasRestoredMainScroll by mutableStateOf(false)

    private val detailListStates = mutableMapOf<String, LazyListState>()
    private val detailChipScrollStates = mutableMapOf<String, ScrollState>()
    private val detailFilters = mutableStateMapOf<String, String?>()
    private val restoredDetailKeys = mutableStateMapOf<String, Boolean>()

    fun updateSelectedSegment(segment: AzkarSegment) {
        selectedSegment = segment
        AzkarReadingStateManager.saveSelectedSegment(appContext, segment)
    }

    fun toggleShowAllCategories() {
        val next = !showAllCategories
        showAllCategories = next
        AzkarReadingStateManager.saveShowAllCategories(appContext, next)
    }

    fun openDetailTarget(target: AzkarDetailTarget) {
        activeDetailTarget = target
        AzkarReadingStateManager.saveActiveTarget(appContext, target)
    }

    fun closeDetailTarget() {
        activeDetailTarget = null
        AzkarReadingStateManager.saveActiveTarget(appContext, null)
    }

    fun getDetailListState(targetKey: String): LazyListState {
        return detailListStates.getOrPut(targetKey) { LazyListState() }
    }

    fun getDetailChipScrollState(targetKey: String): ScrollState {
        return detailChipScrollStates.getOrPut(targetKey) { ScrollState(initial = 0) }
    }

    fun getDetailChapterFilter(targetKey: String): String? {
        if (!detailFilters.containsKey(targetKey)) {
            detailFilters[targetKey] = AzkarReadingStateManager.getDetailChapterFilter(appContext, targetKey)
        }
        return detailFilters[targetKey]
    }

    fun setDetailChapterFilter(targetKey: String, chapterFilter: String?) {
        detailFilters[targetKey] = chapterFilter
        AzkarReadingStateManager.saveDetailChapterFilter(appContext, targetKey, chapterFilter)
    }

    fun shouldRestoreDetailScroll(targetKey: String): Boolean {
        return restoredDetailKeys[targetKey] != true
    }

    fun markDetailScrollRestored(targetKey: String) {
        restoredDetailKeys[targetKey] = true
    }
}

@Composable
fun rememberAzkarReadingUiState(context: Context): AzkarReadingUiState {
    val appContext = context.applicationContext
    val mainListState = rememberLazyListState()
    return remember(appContext, mainListState) {
        AzkarReadingUiState(
            appContext = appContext,
            initialSegment = AzkarReadingStateManager.getSelectedSegment(appContext),
            initialShowAllCategories = AzkarReadingStateManager.getShowAllCategories(appContext),
            initialActiveTarget = AzkarReadingStateManager.getActiveTarget(appContext),
            mainListState = mainListState
        )
    }
}

@Composable
fun AzkarScreen(
    azkarList: List<DhikrItem>,
    onSelectForTasbeeh: (DhikrItem) -> Unit,
    onToggleFavorite: (DhikrItem) -> Unit = {},
    onOpenMorningEvening: (MorningEveningCategory) -> Unit = {},
    onOpenMorningEveningReminderSettings: () -> Unit = {},
    onOpenSalawatReminderSettings: () -> Unit = {},
    readingUiState: AzkarReadingUiState? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current.applicationContext
    val uiState = readingUiState ?: rememberAzkarReadingUiState(context)
    var showReminderPicker by rememberSaveable { mutableStateOf(false) }

    val detailTarget = uiState.activeDetailTarget
    if (detailTarget != null) {
        val targetKey = detailTarget.storageKey
        val detailListState = uiState.getDetailListState(targetKey)
        val chipScrollState = uiState.getDetailChipScrollState(targetKey)
        val chapterFilter = uiState.getDetailChapterFilter(targetKey)
        val shouldRestore = uiState.shouldRestoreDetailScroll(targetKey)

        AzkarDetailsView(
            target = detailTarget,
            allAzkar = azkarList,
            onBack = { uiState.closeDetailTarget() },
            onSelectForTasbeeh = onSelectForTasbeeh,
            onToggleFavorite = onToggleFavorite,
            listState = detailListState,
            chipScrollState = chipScrollState,
            selectedChapterFilter = chapterFilter,
            onSelectedChapterFilterChange = { newFilter ->
                uiState.setDetailChapterFilter(targetKey, newFilter)
            },
            shouldRestoreScroll = shouldRestore,
            initialScrollPosition = {
                AzkarReadingStateManager.getDetailScrollPosition(context, targetKey)
            },
            initialChipScroll = {
                AzkarReadingStateManager.getDetailChipScroll(context, targetKey)
            },
            onScrollRestored = {
                uiState.markDetailScrollRestored(targetKey)
            },
            onPersistScroll = { index, offset, chipScroll ->
                AzkarReadingStateManager.saveDetailScrollPosition(context, targetKey, index, offset)
                AzkarReadingStateManager.saveDetailChipScroll(context, targetKey, chipScroll)
            },
            modifier = modifier
        )
        return
    }

    // استرجاع موضع التمرير الرئيسي لمرة واحدة بعد تحميل الأذكار من قاعدة البيانات
    LaunchedEffect(uiState.hasRestoredMainScroll, azkarList.isNotEmpty()) {
        if (!uiState.hasRestoredMainScroll && azkarList.isNotEmpty()) {
            val (savedIndex, savedOffset) = AzkarReadingStateManager.getMainScrollPosition(context)
            if (savedIndex > 0 || savedOffset > 0) {
                uiState.mainListState.scrollToItem(savedIndex, savedOffset)
            }
            uiState.hasRestoredMainScroll = true
        }
    }

    // حفظ موضع التمرير الرئيسي باستمرار عند تصفح الأذكار والفئات
    LaunchedEffect(uiState.mainListState, uiState.hasRestoredMainScroll, uiState.searchQuery) {
        if (uiState.hasRestoredMainScroll && uiState.searchQuery.isEmpty()) {
            snapshotFlow {
                uiState.mainListState.firstVisibleItemIndex to uiState.mainListState.firstVisibleItemScrollOffset
            }.collect { (index, offset) ->
                AzkarReadingStateManager.saveMainScrollPosition(context, index, offset)
            }
        }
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

    val searchQuery = uiState.searchQuery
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
        state = uiState.mainListState,
        modifier = modifier
            .fillMaxSize()
            .background(AppBackground)
            .testTag("azkar_screen"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1) Header: "الأذكار" on the right + Circular Bell button on the left
        item(key = "header") {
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
        item(key = "search_bar") {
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
                        onValueChange = { uiState.searchQuery = it },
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
                        onClick = { uiState.searchQuery = "" },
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
                item(key = "search_empty") {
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
                    item(key = "search_chapters_header") {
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
                                uiState.openDetailTarget(
                                    AzkarDetailTarget.Chapter(
                                        title = chapter.title,
                                        categoryKey = chapter.categoryKey,
                                        emoji = chapter.emoji
                                    )
                                )
                            }
                        )
                    }
                }

                if (matchingAzkar.isNotEmpty()) {
                    item(key = "search_azkar_header") {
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
            item(key = "subtitle") {
                Text(
                    text = "اقرأ أذكارك اليومية",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = TextSecondary,
                        fontSize = 13.sp
                    )
                )
            }

            // 4) HorizontalPager Banner Carousel (4 time-based slides + 5th static Ruqyah slide)
            item(key = "banner_carousel") {
                AzkarBannerCarousel(
                    slides = bannerSlides,
                    activePeriod = currentPeriod,
                    onSlideStartClick = { slide ->
                        when (slide.period) {
                            AzkarBannerPeriod.MORNING -> onOpenMorningEvening(MorningEveningCategory.MORNING)
                            AzkarBannerPeriod.EVENING -> onOpenMorningEvening(MorningEveningCategory.EVENING)
                            AzkarBannerPeriod.AFTER_PRAYER -> uiState.openDetailTarget(
                                AzkarDetailTarget.Chapter(
                                    title = PrayerAzkarData.CHAPTER_AFTER_SALAM,
                                    categoryKey = AzkarCatalogMeta.CATEGORY_PRAYER,
                                    emoji = "🕌"
                                )
                            )
                            AzkarBannerPeriod.SLEEP -> uiState.openDetailTarget(
                                AzkarDetailTarget.Category(
                                    AzkarCatalogMeta.getCategoryMeta(AzkarCatalogMeta.CATEGORY_SLEEP)
                                )
                            )
                            AzkarBannerPeriod.RUQYAH -> uiState.openDetailTarget(
                                AzkarDetailTarget.Category(
                                    AzkarCatalogMeta.getCategoryMeta(AzkarCatalogMeta.CATEGORY_RUQYAH)
                                )
                            )
                        }
                    }
                )
            }

            // 5) Segmented Tabs: "الفئات" (default) and "المفضلة"
            item(key = "segmented_tabs") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(CardBackground)
                        .border(1.dp, CardBorder, RoundedCornerShape(16.dp))
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    val isCategoriesSelected = uiState.selectedSegment == AzkarSegment.CATEGORIES
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (isCategoriesSelected) PrimaryPurple else Color.Transparent)
                            .clickable { uiState.updateSelectedSegment(AzkarSegment.CATEGORIES) }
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

                    val isFavoritesSelected = uiState.selectedSegment == AzkarSegment.FAVORITES
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (isFavoritesSelected) PrimaryPurple else Color.Transparent)
                            .clickable { uiState.updateSelectedSegment(AzkarSegment.FAVORITES) }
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

            if (uiState.selectedSegment == AzkarSegment.CATEGORIES) {
                // 6) Categories 3-column grid
                item(key = "category_grid") {
                    AzkarCategoryGrid(
                        showAllCategories = uiState.showAllCategories,
                        onToggleShowAll = { uiState.toggleShowAllCategories() },
                        onCategoryClick = { meta ->
                            uiState.openDetailTarget(AzkarDetailTarget.Category(meta))
                        }
                    )
                }

                // 7) "كل الأذكار" header + Chapters list
                item(key = "all_azkar_header") {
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
                            uiState.openDetailTarget(
                                AzkarDetailTarget.Chapter(
                                    title = chapter.title,
                                    categoryKey = chapter.categoryKey,
                                    emoji = chapter.emoji
                                )
                            )
                        }
                    )
                }
            } else {
                // 9) Favorites Tab
                if (favoriteAzkar.isEmpty()) {
                    item(key = "favorites_empty") {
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
