package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.WbTwilight
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.AzkarCatalogMeta
import com.example.data.local.AzkarCategoryMeta
import com.example.data.local.RuqyahAzkarData
import com.example.data.model.DhikrItem
import com.example.ui.theme.AccentGold
import com.example.ui.theme.AppBackground
import com.example.ui.theme.CardBackground
import com.example.ui.theme.CardBackgroundVariant
import com.example.ui.theme.CardBorder
import com.example.ui.theme.MutedPurple
import com.example.ui.theme.PrimaryPurple
import com.example.ui.theme.PrimaryPurpleLight
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.UthmanicFontFamily
import kotlinx.coroutines.launch

private val ARABIC_DIACRITICS_REGEX = Regex("[\\u064B-\\u065F\\u0670\\u0640\\u06D6-\\u06ED]")

fun stripArabicDiacritics(input: String): String {
    return input
        .replace(ARABIC_DIACRITICS_REGEX, "")
        .replace('أ', 'ا')
        .replace('إ', 'ا')
        .replace('آ', 'ا')
        .replace('ى', 'ي')
}

fun matchesArabicQuery(text: String, query: String): Boolean {
    val cleanQuery = stripArabicDiacritics(query.trim())
    if (cleanQuery.isEmpty()) return true
    return stripArabicDiacritics(text).contains(cleanQuery, ignoreCase = true)
}

data class AzkarBannerSlide(
    val id: String,
    val period: AzkarBannerPeriod,
    val emoji: String,
    val title: String,
    val subtitle: String
)

data class AzkarChapterSummary(
    val title: String,
    val categoryKey: String,
    val emoji: String,
    val count: Int
)

enum class AzkarSegment {
    CATEGORIES,
    FAVORITES
}

sealed class AzkarDetailTarget {
    abstract val storageKey: String

    data class Category(val meta: AzkarCategoryMeta) : AzkarDetailTarget() {
        override val storageKey: String get() = "cat_${meta.key}"
    }

    data class Chapter(val title: String, val categoryKey: String, val emoji: String) : AzkarDetailTarget() {
        override val storageKey: String get() = "ch_${title}"
    }
}

@Composable
fun AzkarBannerCarousel(
    slides: List<AzkarBannerSlide>,
    activePeriod: AzkarBannerPeriod,
    onSlideStartClick: (AzkarBannerSlide) -> Unit,
    modifier: Modifier = Modifier
) {
    val initialIndex = remember {
        slides.indexOfFirst { it.period == activePeriod }.coerceAtLeast(0)
    }
    val pagerState = rememberPagerState(initialPage = initialIndex, pageCount = { slides.size })
    val coroutineScope = rememberCoroutineScope()
    var lastSyncedPeriod by remember { mutableStateOf(activePeriod) }

    // عند تغيّر الفترة الزمنية فقط أثناء بقاء الصفحة مفتوحة: انتقل بسلاسة إلى الشريحة الجديدة
    // دون إجبار المستخدم على الرجوع إذا كان يتصفح الشرائح يدوياً داخل نفس الفترة
    LaunchedEffect(activePeriod, slides) {
        if (activePeriod != lastSyncedPeriod) {
            lastSyncedPeriod = activePeriod
            val targetIndex = slides.indexOfFirst { it.period == activePeriod }
            if (targetIndex >= 0 && targetIndex != pagerState.currentPage) {
                pagerState.animateScrollToPage(
                    page = targetIndex,
                    animationSpec = tween(durationMillis = 550)
                )
            }
        }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("azkar_banner_pager")
            ) { page ->
                val slide = slides[page]
                AzkarBannerSlideCard(
                    slide = slide,
                    onClick = { onSlideStartClick(slide) }
                )
            }

            // Right side arrow (Start in RTL -> Previous slide)
            IconButton(
                onClick = {
                    val prev = (pagerState.currentPage - 1 + slides.size) % slides.size
                    coroutineScope.launch { pagerState.animateScrollToPage(prev) }
                },
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(start = 6.dp)
                    .testTag("banner_prev_arrow")
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(CardBackground.copy(alpha = 0.85f))
                        .border(1.dp, CardBorder, CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = "الشريحة السابقة",
                        tint = TextPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // Left side arrow (End in RTL -> Next slide)
            IconButton(
                onClick = {
                    val next = (pagerState.currentPage + 1) % slides.size
                    coroutineScope.launch { pagerState.animateScrollToPage(next) }
                },
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 6.dp)
                    .testTag("banner_next_arrow")
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(CardBackground.copy(alpha = 0.85f))
                        .border(1.dp, CardBorder, CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                        contentDescription = "الشريحة التالية",
                        tint = TextPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Page Indicators
        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(slides.size) { index ->
                val isSelected = pagerState.currentPage == index
                Box(
                    modifier = Modifier
                        .height(6.dp)
                        .width(if (isSelected) 20.dp else 6.dp)
                        .clip(CircleShape)
                        .background(if (isSelected) PrimaryPurple else MutedPurple)
                )
            }
        }
    }
}

@Composable
private fun AzkarBannerSlideCard(
    slide: AzkarBannerSlide,
    onClick: () -> Unit
) {
    val gradientColors = when (slide.period) {
        AzkarBannerPeriod.MORNING -> listOf(
            AccentGold.copy(alpha = 0.36f),
            CardBackgroundVariant
        )
        AzkarBannerPeriod.EVENING -> listOf(
            PrimaryPurpleLight.copy(alpha = 0.44f),
            MutedPurple
        )
        AzkarBannerPeriod.SLEEP -> listOf(
            AppBackground,
            MutedPurple
        )
        AzkarBannerPeriod.AFTER_PRAYER -> listOf(
            PrimaryPurple.copy(alpha = 0.48f),
            CardBackground
        )
        AzkarBannerPeriod.RUQYAH -> listOf(
            PrimaryPurpleLight.copy(alpha = 0.30f),
            CardBackground
        )
    }

    val baseBackgroundColor = when (slide.period) {
        AzkarBannerPeriod.MORNING -> CardBackgroundVariant
        AzkarBannerPeriod.EVENING -> MutedPurple
        AzkarBannerPeriod.SLEEP -> AppBackground
        AzkarBannerPeriod.AFTER_PRAYER -> CardBackground
        AzkarBannerPeriod.RUQYAH -> CardBackgroundVariant
    }

    Card(
        onClick = onClick,
        shape = RoundedCornerShape(22.dp),
        border = BorderStroke(1.dp, CardBorder),
        colors = CardDefaults.cardColors(containerColor = baseBackgroundColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 4.dp)
            .testTag("banner_slide_${slide.id}")
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.verticalGradient(colors = gradientColors))
        ) {
            // خلفية مرسومة برمجياً لكل فترة باستخدام ألوان الثيم فقط
            Canvas(modifier = Modifier.matchParentSize()) {
                val w = size.width
                val h = size.height
                when (slide.period) {
                    AzkarBannerPeriod.MORNING -> {
                        drawCircle(
                            color = AccentGold.copy(alpha = 0.16f),
                            radius = h * 0.58f,
                            center = Offset(w * 0.5f, h * 0.14f)
                        )
                        drawCircle(
                            color = AccentGold.copy(alpha = 0.08f),
                            radius = h * 0.85f,
                            center = Offset(w * 0.5f, h * 0.14f)
                        )
                        drawCircle(
                            color = AccentGold.copy(alpha = 0.14f),
                            radius = h * 0.24f,
                            center = Offset(w * 0.14f, h * 0.82f)
                        )
                    }
                    AzkarBannerPeriod.EVENING -> {
                        drawCircle(
                            color = PrimaryPurpleLight.copy(alpha = 0.18f),
                            radius = h * 0.62f,
                            center = Offset(w * 0.5f, h * 0.15f)
                        )
                        drawCircle(
                            color = AccentGold.copy(alpha = 0.10f),
                            radius = h * 0.42f,
                            center = Offset(w * 0.82f, h * 0.82f)
                        )
                        drawCircle(
                            color = PrimaryPurple.copy(alpha = 0.14f),
                            radius = h * 0.28f,
                            center = Offset(w * 0.18f, h * 0.25f)
                        )
                    }
                    AzkarBannerPeriod.SLEEP -> {
                        drawCircle(
                            color = PrimaryPurpleLight.copy(alpha = 0.11f),
                            radius = h * 0.52f,
                            center = Offset(w * 0.5f, h * 0.20f)
                        )
                        // نجوم صغيرة مرسومة بدوائر في سماء الليل
                        val stars = listOf(
                            Triple(0.14f, 0.20f, 3.2f),
                            Triple(0.24f, 0.36f, 2.2f),
                            Triple(0.19f, 0.72f, 2.6f),
                            Triple(0.32f, 0.16f, 1.8f),
                            Triple(0.68f, 0.17f, 2.2f),
                            Triple(0.77f, 0.31f, 3.0f),
                            Triple(0.86f, 0.22f, 2.4f),
                            Triple(0.83f, 0.68f, 2.8f),
                            Triple(0.72f, 0.80f, 2.0f),
                            Triple(0.30f, 0.82f, 2.0f)
                        )
                        stars.forEachIndexed { idx, (rx, ry, r) ->
                            val starColor = if (idx % 3 == 0) {
                                AccentGold.copy(alpha = 0.55f)
                            } else {
                                TextPrimary.copy(alpha = 0.55f)
                            }
                            drawCircle(
                                color = starColor,
                                radius = r.dp.toPx(),
                                center = Offset(w * rx, h * ry)
                            )
                        }
                    }
                    AzkarBannerPeriod.AFTER_PRAYER -> {
                        drawCircle(
                            color = PrimaryPurpleLight.copy(alpha = 0.16f),
                            radius = h * 0.56f,
                            center = Offset(w * 0.5f, h * 0.16f)
                        )
                        drawCircle(
                            color = PrimaryPurple.copy(alpha = 0.18f),
                            radius = h * 0.36f,
                            center = Offset(w * 0.86f, h * 0.84f)
                        )
                        drawCircle(
                            color = PrimaryPurpleLight.copy(alpha = 0.10f),
                            radius = h * 0.28f,
                            center = Offset(w * 0.12f, h * 0.78f)
                        )
                    }
                    AzkarBannerPeriod.RUQYAH -> {
                        drawCircle(
                            color = AccentGold.copy(alpha = 0.12f),
                            radius = h * 0.62f,
                            center = Offset(w * 0.5f, h * 0.22f)
                        )
                        drawCircle(
                            color = PrimaryPurpleLight.copy(alpha = 0.15f),
                            radius = h * 0.42f,
                            center = Offset(w * 0.5f, h * 0.22f)
                        )
                        drawCircle(
                            color = PrimaryPurple.copy(alpha = 0.16f),
                            radius = h * 0.30f,
                            center = Offset(w * 0.15f, h * 0.82f)
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 48.dp, vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = slide.emoji,
                    fontSize = 42.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = slide.title,
                    style = MaterialTheme.typography.titleLarge.copy(
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    ),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = slide.subtitle,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = TextSecondary,
                        fontSize = 13.sp
                    ),
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(14.dp))
                Button(
                    onClick = onClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryPurple,
                        contentColor = TextPrimary
                    ),
                    border = BorderStroke(1.dp, PrimaryPurpleLight.copy(alpha = 0.6f)),
                    shape = RoundedCornerShape(50),
                    contentPadding = PaddingValues(horizontal = 28.dp, vertical = 8.dp),
                    modifier = Modifier.testTag("banner_start_${slide.id}")
                ) {
                    Text(
                        text = "ابدأ",
                        style = MaterialTheme.typography.labelLarge.copy(
                            color = TextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun AzkarCategoryGrid(
    showAllCategories: Boolean,
    onToggleShowAll: () -> Unit,
    onCategoryClick: (AzkarCategoryMeta) -> Unit,
    modifier: Modifier = Modifier
) {
    val visibleCategories = if (showAllCategories) {
        AzkarCatalogMeta.ALL_CATEGORIES
    } else {
        AzkarCatalogMeta.PRIMARY_CATEGORIES
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        visibleCategories.chunked(3).forEach { rowCategories ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                rowCategories.forEach { category ->
                    Card(
                        onClick = { onCategoryClick(category) },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = CardBackground),
                        border = BorderStroke(1.dp, CardBorder),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("category_card_${category.key}")
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 6.dp, vertical = 14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = category.emoji,
                                fontSize = 28.sp
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = category.title,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    color = TextPrimary,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 12.sp
                                ),
                                textAlign = TextAlign.Center,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
                // Fill trailing columns so cards maintain equal 1/3 width
                repeat(3 - rowCategories.size) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }

        OutlinedButton(
            onClick = onToggleShowAll,
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, CardBorder),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = CardBackground,
                contentColor = PrimaryPurpleLight
            ),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("azkar_toggle_more_categories")
        ) {
            Text(
                text = if (showAllCategories) "عرض أقل" else "عرض المزيد",
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.Bold
                )
            )
            Spacer(modifier = Modifier.width(6.dp))
            Icon(
                imageVector = if (showAllCategories) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
fun AzkarChapterRow(
    chapter: AzkarChapterSummary,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        border = BorderStroke(1.dp, CardBorder),
        modifier = modifier
            .fillMaxWidth()
            .testTag("chapter_row_${chapter.title}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = chapter.emoji,
                    fontSize = 20.sp
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = chapter.title,
                    style = MaterialTheme.typography.titleSmall.copy(
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    ),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .background(MutedPurple)
                    .border(1.dp, CardBorder, RoundedCornerShape(10.dp))
                    .padding(horizontal = 10.dp, vertical = 5.dp)
            ) {
                Text(
                    text = "${chapter.count}",
                    style = MaterialTheme.typography.labelMedium.copy(
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }
    }
}

@Composable
fun AzkarDetailsView(
    target: AzkarDetailTarget,
    allAzkar: List<DhikrItem>,
    onBack: () -> Unit,
    onSelectForTasbeeh: (DhikrItem) -> Unit,
    onToggleFavorite: (DhikrItem) -> Unit,
    listState: LazyListState = rememberLazyListState(),
    chipScrollState: ScrollState = rememberScrollState(),
    selectedChapterFilter: String? = null,
    onSelectedChapterFilterChange: ((String?) -> Unit)? = null,
    shouldRestoreScroll: Boolean = false,
    initialScrollPosition: () -> Pair<Int, Int> = { 0 to 0 },
    initialChipScroll: () -> Int = { 0 },
    onScrollRestored: () -> Unit = {},
    onPersistScroll: (index: Int, offset: Int, chipScroll: Int) -> Unit = { _, _, _ -> },
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    val coroutineScope = rememberCoroutineScope()

    val title = when (target) {
        is AzkarDetailTarget.Category -> target.meta.title
        is AzkarDetailTarget.Chapter -> target.title
    }
    val emoji = when (target) {
        is AzkarDetailTarget.Category -> target.meta.emoji
        is AzkarDetailTarget.Chapter -> target.emoji
    }

    val baseItems = remember(target, allAzkar) {
        when (target) {
            is AzkarDetailTarget.Category -> {
                if (target.meta.key == AzkarCatalogMeta.CATEGORY_RUQYAH) {
                    RuqyahAzkarData.buildRuqyahCategoryItems(allAzkar)
                } else {
                    allAzkar.filter { it.category == target.meta.key }
                }
            }
            is AzkarDetailTarget.Chapter -> allAzkar.filter {
                val resolvedChapter = it.chapter.ifBlank { AzkarCatalogMeta.DEFAULT_GENERAL_CHAPTER }
                resolvedChapter == target.title
            }
        }
    }

    val chaptersInCategory = remember(target, baseItems) {
        if (target is AzkarDetailTarget.Category) {
            baseItems.map { it.chapter.ifBlank { AzkarCatalogMeta.DEFAULT_GENERAL_CHAPTER } }.distinct()
        } else {
            emptyList()
        }
    }

    var localChapterFilter by remember(target) { mutableStateOf(selectedChapterFilter) }
    val activeChapterFilter = if (onSelectedChapterFilterChange != null) {
        selectedChapterFilter
    } else {
        localChapterFilter
    }

    val displayedItems = remember(baseItems, activeChapterFilter) {
        if (activeChapterFilter == null) {
            baseItems
        } else {
            baseItems.filter {
                it.chapter.ifBlank { AzkarCatalogMeta.DEFAULT_GENERAL_CHAPTER } == activeChapterFilter
            }
        }
    }

    LaunchedEffect(target.storageKey, shouldRestoreScroll, displayedItems.size) {
        if (shouldRestoreScroll && displayedItems.isNotEmpty()) {
            val (savedIndex, savedOffset) = initialScrollPosition()
            val clampedIndex = savedIndex.coerceIn(0, (displayedItems.size - 1).coerceAtLeast(0))
            if (clampedIndex > 0 || savedOffset > 0) {
                listState.scrollToItem(clampedIndex, savedOffset)
            }
            val savedChipScroll = initialChipScroll()
            if (savedChipScroll > 0) {
                chipScrollState.scrollTo(savedChipScroll)
            }
            onScrollRestored()
        }
    }

    LaunchedEffect(target.storageKey, shouldRestoreScroll) {
        if (!shouldRestoreScroll) {
            snapshotFlow {
                Triple(
                    listState.firstVisibleItemIndex,
                    listState.firstVisibleItemScrollOffset,
                    chipScrollState.value
                )
            }.collect { (index, offset, chipOffset) ->
                onPersistScroll(index, offset, chipOffset)
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(AppBackground)
    ) {
        // Details Top Bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
                .background(
                    Brush.verticalGradient(
                        colors = listOf(CardBackgroundVariant, CardBackground)
                    )
                )
                .border(1.dp, CardBorder, RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
                .padding(horizontal = 12.dp, vertical = 14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("azkar_details_back_button")
                ) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(MutedPurple)
                            .border(1.dp, CardBorder, CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = "رجوع",
                            tint = TextPrimary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(8.dp))

                Text(text = emoji, fontSize = 24.sp)

                Spacer(modifier = Modifier.width(10.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = TextPrimary,
                            fontSize = 19.sp
                        ),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = if (baseItems.isNotEmpty()) "${baseItems.size} ذكر ودعاء" else "قريباً",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = TextSecondary,
                            fontSize = 12.sp
                        )
                    )
                }
            }
        }

        // Optional Chapter Filter Chips for multi-chapter categories
        if (chaptersInCategory.size > 1) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(chipScrollState)
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val allSelected = activeChapterFilter == null
                Surface(
                    onClick = {
                        if (onSelectedChapterFilterChange != null) {
                            onSelectedChapterFilterChange(null)
                        } else {
                            localChapterFilter = null
                        }
                        coroutineScope.launch { listState.scrollToItem(0, 0) }
                    },
                    shape = RoundedCornerShape(12.dp),
                    color = if (allSelected) PrimaryPurple else CardBackground,
                    border = BorderStroke(1.dp, if (allSelected) PrimaryPurpleLight else CardBorder)
                ) {
                    Text(
                        text = "الكل (${baseItems.size})",
                        style = MaterialTheme.typography.labelMedium.copy(
                            color = if (allSelected) Color.White else TextSecondary,
                            fontWeight = FontWeight.Bold
                        ),
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                    )
                }

                chaptersInCategory.forEach { chapterName ->
                    val isSelected = activeChapterFilter == chapterName
                    Surface(
                        onClick = {
                            if (onSelectedChapterFilterChange != null) {
                                onSelectedChapterFilterChange(chapterName)
                            } else {
                                localChapterFilter = chapterName
                            }
                            coroutineScope.launch { listState.scrollToItem(0, 0) }
                        },
                        shape = RoundedCornerShape(12.dp),
                        color = if (isSelected) PrimaryPurple else CardBackground,
                        border = BorderStroke(1.dp, if (isSelected) PrimaryPurpleLight else CardBorder)
                    ) {
                        Text(
                            text = chapterName,
                            style = MaterialTheme.typography.labelMedium.copy(
                                color = if (isSelected) Color.White else TextSecondary,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            ),
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        }

        if (displayedItems.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = CardBackground),
                    border = BorderStroke(1.dp, CardBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = emoji, fontSize = 40.sp)
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "ستتم إضافة هذه الأذكار قريباً",
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = TextPrimary,
                                fontWeight = FontWeight.Bold
                            ),
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "يمكنك حالياً تصفح أذكار الصباح والمساء وبقية أبواب حصن المسلم",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = TextSecondary
                            ),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        } else {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                itemsIndexed(displayedItems, key = { _, item -> item.id }) { index, dhikr ->
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        if (target is AzkarDetailTarget.Category && activeChapterFilter == null) {
                            val currentChapter = dhikr.chapter.ifBlank { AzkarCatalogMeta.DEFAULT_GENERAL_CHAPTER }
                            val prevChapter = if (index > 0) {
                                displayedItems[index - 1].chapter.ifBlank { AzkarCatalogMeta.DEFAULT_GENERAL_CHAPTER }
                            } else null
                            if (currentChapter != prevChapter) {
                                Text(
                                    text = currentChapter,
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        color = PrimaryPurpleLight,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    modifier = Modifier.padding(top = if (index == 0) 0.dp else 6.dp, start = 4.dp)
                                )
                            }
                        }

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
}

@Composable
fun ReminderSettingsPickerDialog(
    onDismiss: () -> Unit,
    onOpenMorningEveningReminder: () -> Unit,
    onOpenSalawatReminder: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = CardBackground,
        titleContentColor = TextPrimary,
        textContentColor = TextSecondary,
        title = {
            Text(
                text = "إعدادات التذكير",
                style = MaterialTheme.typography.titleLarge.copy(
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold
                )
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Card(
                    onClick = {
                        onDismiss()
                        onOpenMorningEveningReminder()
                    },
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = CardBackgroundVariant),
                    border = BorderStroke(1.dp, CardBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.WbTwilight,
                            contentDescription = null,
                            tint = AccentGold,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "تذكير أذكار الصباح والمساء",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    color = TextPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                            Text(
                                text = "ضبط أوقات وتنبيهات الصباح والمساء",
                                style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary)
                            )
                        }
                    }
                }

                Card(
                    onClick = {
                        onDismiss()
                        onOpenSalawatReminder()
                    },
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = CardBackgroundVariant),
                    border = BorderStroke(1.dp, CardBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.NotificationsActive,
                            contentDescription = null,
                            tint = PrimaryPurpleLight,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "تذكير الصلاة على النبي ﷺ",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    color = TextPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                            Text(
                                text = "التنبيه الصوتي والإشعار الدوري",
                                style = MaterialTheme.typography.bodySmall.copy(color = TextSecondary)
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(
                    text = "إغلاق",
                    color = PrimaryPurpleLight,
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    )
}

@Composable
fun DhikrCardItem(
    index: Int,
    dhikr: DhikrItem,
    onTasbeehClick: () -> Unit,
    onToggleFavorite: (() -> Unit)? = null
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        border = BorderStroke(1.dp, CardBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("dhikr_card_${dhikr.id}")
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            // Header with badge, favorite star, and target
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Index badge
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(MutedPurple)
                            .border(1.dp, PrimaryPurple, CircleShape)
                    ) {
                        Text(
                            text = "$index",
                            style = MaterialTheme.typography.labelLarge.copy(
                                color = TextPrimary,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }

                    if (onToggleFavorite != null) {
                        IconButton(
                            onClick = onToggleFavorite,
                            modifier = Modifier.testTag("favorite_button_${dhikr.id}")
                        ) {
                            Icon(
                                imageVector = if (dhikr.isFavorite) Icons.Filled.Star else Icons.Outlined.StarBorder,
                                contentDescription = if (dhikr.isFavorite) "إزالة من المفضلة" else "إضافة إلى المفضلة",
                                tint = if (dhikr.isFavorite) AccentGold else TextSecondary,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                }

                // Target badge
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(MutedPurple)
                        .border(1.dp, CardBorder, RoundedCornerShape(12.dp))
                        .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    val targetText = if (dhikr.targetCount > 0) {
                        "المستهدف: ${dhikr.targetCount} مرة"
                    } else {
                        "المستهدف: مفتوح"
                    }
                    Text(
                        text = targetText,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = TextSecondary,
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Dhikr Arabic Text
            Text(
                text = dhikr.arabicText,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontFamily = UthmanicFontFamily,
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 21.sp,
                    lineHeight = 36.sp,
                    textAlign = TextAlign.Start
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(14.dp))
            HorizontalDivider(color = CardBorder, thickness = 1.dp)
            Spacer(modifier = Modifier.height(12.dp))

            // الفضل الشرعي (Virtue & Takhrij Box)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(CardBackgroundVariant)
                    .border(1.dp, CardBorder, RoundedCornerShape(12.dp))
                    .padding(12.dp)
            ) {
                Row(verticalAlignment = Alignment.Top) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = AccentGold,
                        modifier = Modifier
                            .size(18.dp)
                            .padding(top = 2.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = "الفضل الشرعي:",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = AccentGold,
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = dhikr.virtue,
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontFamily = UthmanicFontFamily,
                                color = TextPrimary.copy(alpha = 0.9f),
                                fontSize = 15.sp,
                                lineHeight = 26.sp
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Actions & Today's count
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "أنجزت اليوم: ${dhikr.todayCount}",
                    style = MaterialTheme.typography.labelMedium.copy(
                        color = TextSecondary,
                        fontWeight = FontWeight.SemiBold
                    )
                )

                // زر تسبيح بهذا الذكر
                Button(
                    onClick = onTasbeehClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryPurple,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = stringResource(R.string.btn_tasbeeh_with_this),
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }
        }
    }
}
