package com.example.data.local

import com.example.data.model.DhikrItem

data class AzkarCategoryMeta(
    val key: String,
    val title: String,
    val emoji: String
)

object AzkarCatalogMeta {
    const val CATEGORY_PRAYER = "prayer"
    const val CATEGORY_FOOD = "food"
    const val CATEGORY_HOME = "home"
    const val CATEGORY_CLOTHING = "clothing"
    const val CATEGORY_HARDSHIP = "hardship"
    const val CATEGORY_ILLNESS = "illness"
    const val CATEGORY_TRAVEL = "travel"
    const val CATEGORY_HAJJ = "hajj"
    const val CATEGORY_STUDY = "study"
    const val CATEGORY_FAMILY = "family"
    const val CATEGORY_SOCIAL = "social"
    const val CATEGORY_SLEEP = "sleep"
    const val CATEGORY_RUQYAH = "ruqyah"
    const val CATEGORY_GENERAL = "general"

    const val DEFAULT_GENERAL_CHAPTER = "أذكار عامة"

    val PRIMARY_CATEGORIES = listOf(
        AzkarCategoryMeta(CATEGORY_PRAYER, "الصلاة", "🕌"),
        AzkarCategoryMeta(CATEGORY_FOOD, "الطعام والشراب", "🍽️"),
        AzkarCategoryMeta(CATEGORY_HOME, "المنزل", "🏠"),
        AzkarCategoryMeta(CATEGORY_CLOTHING, "الملابس", "👕"),
        AzkarCategoryMeta(CATEGORY_HARDSHIP, "الأوقات الصعبة", "🌧️"),
        AzkarCategoryMeta(CATEGORY_ILLNESS, "المرض", "🤒")
    )

    val SECONDARY_CATEGORIES = listOf(
        AzkarCategoryMeta(CATEGORY_TRAVEL, "السفر والركوب", "✈️"),
        AzkarCategoryMeta(CATEGORY_HAJJ, "الحج والعمرة", "🕋"),
        AzkarCategoryMeta(CATEGORY_STUDY, "الدراسة والامتحانات", "📚"),
        AzkarCategoryMeta(CATEGORY_FAMILY, "الزواج والأسرة", "💍"),
        AzkarCategoryMeta(CATEGORY_SOCIAL, "المعاملات والمجالس", "🤝"),
        AzkarCategoryMeta(CATEGORY_SLEEP, "النوم والاستيقاظ", "🌙"),
        AzkarCategoryMeta(CATEGORY_RUQYAH, "الرقية الشرعية", "🛡️"),
        AzkarCategoryMeta(CATEGORY_GENERAL, "أذكار عامة", "📿")
    )

    val ALL_CATEGORIES = PRIMARY_CATEGORIES + SECONDARY_CATEGORIES

    fun getCategoryMeta(key: String): AzkarCategoryMeta {
        return ALL_CATEGORIES.find { it.key == key }
            ?: AzkarCategoryMeta(CATEGORY_GENERAL, DEFAULT_GENERAL_CHAPTER, "📿")
    }

    fun getChapterEmoji(categoryKey: String, chapterTitle: String): String {
        return when (chapterTitle) {
            "ما يقال قبل الوضوء وبعده" -> "💧"
            "عند الذهاب إلى المسجد" -> "🚶"
            "دخول المسجد" -> "🕌"
            "الخروج من المسجد" -> "🚪"
            "عند الأذان" -> "📢"
            "دعاء الاستفتاح" -> "🤲"
            "الركوع" -> "🙇"
            "الرفع من الركوع" -> "🧍"
            "السجود" -> "🕋"
            "الجلوس بين السجدتين" -> "🤲"
            "سجود التلاوة" -> "📖"
            "التشهد" -> "☝️"
            "الصلاة على النبي بعد التشهد" -> "✨"
            "ما يقال بعد التشهد الأخير وقبل السلام" -> "🤲"
            "الذكر بعد السلام من الصلاة" -> "📿"
            "دعاء الاستخارة" -> "🌟"
            "دعاء من أصابه وسوسة في الصلاة" -> "🛡️"
            FoodHomeClothingAzkarData.CHAPTER_BEFORE_FOOD -> "🍽️"
            FoodHomeClothingAzkarData.CHAPTER_AFTER_FOOD -> "🥣"
            FoodHomeClothingAzkarData.CHAPTER_GUEST_FOR_HOST -> "🍲"
            FoodHomeClothingAzkarData.CHAPTER_FOR_GIVER_OF_DRINK -> "🥛"
            FoodHomeClothingAzkarData.CHAPTER_IFTAR_AT_HOST -> "🌴"
            FoodHomeClothingAzkarData.CHAPTER_FIRST_FRUIT -> "🍎"
            FoodHomeClothingAzkarData.CHAPTER_FASTING_IFTAR -> "🌙"
            FoodHomeClothingAzkarData.CHAPTER_ENTERING_HOME -> "🏡"
            FoodHomeClothingAzkarData.CHAPTER_LEAVING_HOME -> "🚶"
            FoodHomeClothingAzkarData.CHAPTER_ENTERING_TOILET,
            FoodHomeClothingAzkarData.CHAPTER_LEAVING_TOILET -> "🚿"
            FoodHomeClothingAzkarData.CHAPTER_WEARING_CLOTHES,
            FoodHomeClothingAzkarData.CHAPTER_WEARING_NEW_CLOTHES,
            FoodHomeClothingAzkarData.CHAPTER_FOR_ONE_WEARING_NEW,
            FoodHomeClothingAzkarData.CHAPTER_TAKING_OFF_CLOTHES -> "👕"
            SleepHardshipAzkarData.CHAPTER_SLEEP -> "🌙"
            SleepHardshipAzkarData.CHAPTER_TURNING_AT_NIGHT -> "🌌"
            SleepHardshipAzkarData.CHAPTER_FRIGHT_IN_SLEEP,
            SleepHardshipAzkarData.CHAPTER_BAD_DREAM -> "🛡️"
            SleepHardshipAzkarData.CHAPTER_WAKING_UP -> "🌅"
            SleepHardshipAzkarData.CHAPTER_WORRY_SADNESS,
            SleepHardshipAzkarData.CHAPTER_DISTRESS -> "🌧️"
            SleepHardshipAzkarData.CHAPTER_DIFFICULT_AFFAIR -> "🗝️"
            SleepHardshipAzkarData.CHAPTER_COMMITTING_SIN -> "🤲"
            SleepHardshipAzkarData.CHAPTER_FEAR -> "🛡️"
            SleepHardshipAzkarData.CHAPTER_DEBT -> "💰"
            IllnessTravelHajjAzkarData.CHAPTER_VISITING_SICK,
            IllnessTravelHajjAzkarData.CHAPTER_HOPELESS_SICK,
            IllnessTravelHajjAzkarData.CHAPTER_BODY_PAIN -> "🩺"
            IllnessTravelHajjAzkarData.CHAPTER_AFFLICTED -> "🤲"
            IllnessTravelHajjAzkarData.CHAPTER_RIDING -> "🚗"
            IllnessTravelHajjAzkarData.CHAPTER_TRAVEL,
            IllnessTravelHajjAzkarData.CHAPTER_TRAVEL_ASCENT -> "✈️"
            IllnessTravelHajjAzkarData.CHAPTER_ENTERING_TOWN -> "🏙️"
            IllnessTravelHajjAzkarData.CHAPTER_ENTERING_MARKET -> "🛍️"
            IllnessTravelHajjAzkarData.CHAPTER_FAREWELL -> "👋"
            IllnessTravelHajjAzkarData.CHAPTER_TALBIYAH,
            IllnessTravelHajjAzkarData.CHAPTER_BLACK_STONE,
            IllnessTravelHajjAzkarData.CHAPTER_TAWAF_CORNERS,
            IllnessTravelHajjAzkarData.CHAPTER_SAFA_MARWAH,
            IllnessTravelHajjAzkarData.CHAPTER_ARAFAH,
            IllnessTravelHajjAzkarData.CHAPTER_JAMARAT -> "🕋"
            StudyFamilySocialAzkarData.CHAPTER_SEEKING_KNOWLEDGE -> "📚"
            StudyFamilySocialAzkarData.CHAPTER_CONGRATULATE_GROOM,
            StudyFamilySocialAzkarData.CHAPTER_MARRIAGE_NIGHT,
            StudyFamilySocialAzkarData.CHAPTER_BEFORE_INTIMACY -> "💍"
            StudyFamilySocialAzkarData.CHAPTER_PROTECTING_CHILDREN,
            StudyFamilySocialAzkarData.CHAPTER_FAMILY_PRAYERS -> "🏡"
            StudyFamilySocialAzkarData.CHAPTER_KAFFARAT_MAJLIS -> "✨"
            StudyFamilySocialAzkarData.CHAPTER_LOVE_FOR_ALLAH -> "🤍"
            StudyFamilySocialAzkarData.CHAPTER_WHO_DOES_GOOD,
            StudyFamilySocialAzkarData.CHAPTER_WHO_BLESSES_YOU,
            StudyFamilySocialAzkarData.CHAPTER_REPAYING_DEBT,
            StudyFamilySocialAzkarData.CHAPTER_GREETING_SALAM -> "🤝"
            StudyFamilySocialAzkarData.CHAPTER_SNEEZING -> "🤲"
            StudyFamilySocialAzkarData.CHAPTER_SEEING_AFFLICTED,
            StudyFamilySocialAzkarData.CHAPTER_WHEN_PRAISED,
            StudyFamilySocialAzkarData.CHAPTER_BLESSING_ON_ADMIRATION -> "🌿"
            RuqyahAzkarData.CHAPTER_RUQYAH_QURAN -> "📖"
            RuqyahAzkarData.CHAPTER_RUQYAH_SUNNAH -> "🛡️"
            else -> getCategoryMeta(categoryKey).emoji
        }
    }
}

object PrayerAzkarData {

    const val CHAPTER_WUDU = "ما يقال قبل الوضوء وبعده"
    const val CHAPTER_GOING_TO_MASJID = "عند الذهاب إلى المسجد"
    const val CHAPTER_ENTERING_MASJID = "دخول المسجد"
    const val CHAPTER_LEAVING_MASJID = "الخروج من المسجد"
    const val CHAPTER_ADHAN = "عند الأذان"
    const val CHAPTER_ISTIFTAH = "دعاء الاستفتاح"
    const val CHAPTER_RUKU = "الركوع"
    const val CHAPTER_RISING_FROM_RUKU = "الرفع من الركوع"
    const val CHAPTER_SUJUD = "السجود"
    const val CHAPTER_BETWEEN_SAJDAHS = "الجلوس بين السجدتين"
    const val CHAPTER_SUJUD_TILAWAH = "سجود التلاوة"
    const val CHAPTER_TASHAHHUD = "التشهد"
    const val CHAPTER_SALAWAT_AFTER_TASHAHHUD = "الصلاة على النبي بعد التشهد"
    const val CHAPTER_BEFORE_SALAM = "ما يقال بعد التشهد الأخير وقبل السلام"
    const val CHAPTER_AFTER_SALAM = "الذكر بعد السلام من الصلاة"
    const val CHAPTER_ISTIKHARAH = "دعاء الاستخارة"
    const val CHAPTER_WASWASAH = "دعاء من أصابه وسوسة في الصلاة"

    val PRAYER_AZKAR: List<DhikrItem> = listOf(
        // 1. ما يقال قبل الوضوء وبعده (4 أذكار)
        DhikrItem(
            id = 1000,
            arabicText = "بِسْمِ اللَّهِ",
            virtue = "التسمية عند بدء الوضوء طلباً للبركة وتمام الطهارة. (رواه أبو داود وابن ماجه وأحمد).",
            targetCount = 1,
            orderIndex = 1000,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_WUDU
        ),
        DhikrItem(
            id = 1001,
            arabicText = "أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ وَأَشْهَدُ أَنَّ مُحَمَّدًا عَبْدُهُ وَرَسُولُهُ",
            virtue = "من توضأ فأحسن الوضوء ثم قالها فُتِحت له أبواب الجنة الثمانية يدخل من أيها شاء. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1001,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_WUDU
        ),
        DhikrItem(
            id = 1002,
            arabicText = "اللَّهُمَّ اجْعَلْنِي مِنَ التَّوَّابِينَ وَاجْعَلْنِي مِنَ الْمُتَطَهِّرِينَ",
            virtue = "يُقال بعد الشهادتين عقب الفراغ من الوضوء طلباً للتوبة والطهارة. (رواه الترمذي وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1002,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_WUDU
        ),
        DhikrItem(
            id = 1003,
            arabicText = "سُبْحَانَكَ اللَّهُمَّ وَبِحَمْدِكَ، أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا أَنْتَ، أَسْتَغْفِرُكَ وَأَتُوبُ إِلَيْكَ",
            virtue = "من قالها بعد الوضوء كُتبت في رقٍّ ثم طُبع عليها بطابع فلم تُكسر إلى يوم القيامة. (رواه النسائي في عمل اليوم والليلة وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1003,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_WUDU
        ),

        // 2. عند الذهاب إلى المسجد (1 ذكر)
        DhikrItem(
            id = 1004,
            arabicText = "اللَّهُمَّ اجْعَلْ فِي قَلْبِي نُورًا، وَفِي لِسَانِي نُورًا، وَاجْعَلْ فِي سَمْعِي نُورًا، وَاجْعَلْ فِي بَصَرِي نُورًا، وَمِنْ فَوْقِي نُورًا، وَمِنْ تَحْتِي نُورًا، وَعَنْ يَمِينِي نُورًا، وَعَنْ شِمَالِي نُورًا، وَمِنْ أَمَامِي نُورًا، وَمِنْ خَلْفِي نُورًا، وَاجْعَلْ فِي نَفْسِي نُورًا، وَأَعْظِمْ لِي نُورًا، وَعَظِّمْ لِي نُورًا، وَاجْعَلْ لِي نُورًا، وَاجْعَلْنِي نُورًا، اللَّهُمَّ أَعْطِنِي نُورًا، وَاجْعَلْ فِي عَصَبِي نُورًا، وَفِي لَحْمِي نُورًا، وَفِي دَمِي نُورًا، وَفِي شَعْرِي نُورًا، وَفِي بَشَرِي نُورًا",
            virtue = "دعاء النبي ﷺ عند خروجه إلى الصلاة؛ سؤال الله النور والهداية في الجوارح والجهات كلها. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1004,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_GOING_TO_MASJID
        ),

        // 3. دخول المسجد (2 ذكر)
        DhikrItem(
            id = 1005,
            arabicText = "أَعُوذُ بِاللَّهِ الْعَظِيمِ، وَبِوَجْهِهِ الْكَرِيمِ، وَسُلْطَانِهِ الْقَدِيمِ، مِنَ الشَّيْطَانِ الرَّجِيمِ",
            virtue = "من قالها عند دخول المسجد قال الشيطان: حُفظ مني سائر اليوم. (رواه أبو داود وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1005,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_ENTERING_MASJID
        ),
        DhikrItem(
            id = 1006,
            arabicText = "بِسْمِ اللَّهِ، وَالصَّلَاةُ وَالسَّلَامُ عَلَى رَسُولِ اللَّهِ، اللَّهُمَّ افْتَحْ لِي أَبْوَابَ رَحْمَتِكَ",
            virtue = "يُقال عند دخول المسجد مع تقديم الرِّجل اليُمنى. (رواه مسلم، وبسم الله والسلام عند ابن السني وأبي داود وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1006,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_ENTERING_MASJID
        ),

        // 4. الخروج من المسجد (1 ذكر)
        DhikrItem(
            id = 1007,
            arabicText = "بِسْمِ اللَّهِ، وَالصَّلَاةُ وَالسَّلَامُ عَلَى رَسُولِ اللَّهِ، اللَّهُمَّ إِنِّي أَسْأَلُكَ مِنْ فَضْلِكَ، اللَّهُمَّ اعْصِمْنِي مِنَ الشَّيْطَانِ الرَّجِيمِ",
            virtue = "يُقال عند الخروج من المسجد مع تقديم الرِّجل اليُسرى؛ سؤال لفضل الله والحفظ من الشيطان. (رواه مسلم وابن ماجه وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1007,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_LEAVING_MASJID
        ),

        // 5. عند الأذان (4 أذكار)
        DhikrItem(
            id = 1008,
            arabicText = "لَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ",
            virtue = "يقول السامع مثل ما يقول المؤذن إلا في «حَيَّ عَلَى الصَّلَاةِ» و«حَيَّ عَلَى الْفَلَاحِ» فيقول: «لَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ»؛ من قالها من قلبه دخل الجنة. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1008,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_ADHAN
        ),
        DhikrItem(
            id = 1009,
            arabicText = "وَأَنَا أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ وَأَنَّ مُحَمَّدًا عَبْدُهُ وَرَسُولُهُ، رَضِيتُ بِاللَّهِ رَبًّا، وَبِمُحَمَّدٍ رَسُولًا، وَبِالْإِسْلَامِ دِينًا",
            virtue = "من قالها حين يسمع المؤذن يتشهد غُفر له ذنبه. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1009,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_ADHAN
        ),
        DhikrItem(
            id = 1010,
            arabicText = "اللَّهُمَّ صَلِّ عَلَى مُحَمَّدٍ وَعَلَى آلِ مُحَمَّدٍ، كَمَا صَلَّيْتَ عَلَى إِبْرَاهِيمَ وَعَلَى آلِ إِبْرَاهِيمَ، إِنَّكَ حَمِيدٌ مَجِيدٌ، اللَّهُمَّ بَارِكْ عَلَى مُحَمَّدٍ وَعَلَى آلِ مُحَمَّدٍ، كَمَا بَارَكْتَ عَلَى إِبْرَاهِيمَ وَعَلَى آلِ إِبْرَاهِيمَ، إِنَّكَ حَمِيدٌ مَجِيدٌ",
            virtue = "يُصلى على النبي ﷺ بعد الفراغ من إجابة المؤذن؛ من صلى عليه صلاة صلى الله عليه بها عشراً. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1010,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_ADHAN
        ),
        DhikrItem(
            id = 1011,
            arabicText = "اللَّهُمَّ رَبَّ هَذِهِ الدَّعْوَةِ التَّامَّةِ، وَالصَّلَاةِ الْقَائِمَةِ، آتِ مُحَمَّدًا الْوَسِيلَةَ وَالْفَضِيلَةَ، وَابْعَثْهُ مَقَامًا مَحْمُودًا الَّذِي وَعَدْتَهُ",
            virtue = "من قالها حين يسمع النداء حلّت له شفاعة النبي ﷺ يوم القيامة. (رواه البخاري).",
            targetCount = 1,
            orderIndex = 1011,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_ADHAN
        ),

        // 6. دعاء الاستفتاح (5 أذكار)
        DhikrItem(
            id = 1012,
            arabicText = "اللَّهُمَّ بَاعِدْ بَيْنِي وَبَيْنَ خَطَايَايَ كَمَا بَاعَدْتَ بَيْنَ الْمَشْرِقِ وَالْمَغْرِبِ، اللَّهُمَّ نَقِّنِي مِنْ خَطَايَايَ كَمَا يُنَقَّى الثَّوْبُ الْأَبْيَضُ مِنَ الدَّنَسِ، اللَّهُمَّ اغْسِلْنِي مِنْ خَطَايَايَ بِالثَّلْجِ وَالْمَاءِ وَالْبَرَدِ",
            virtue = "كان النبي ﷺ يستفتح به الصلاة في الفرض بعد تكبيرة الإحرام. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1012,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_ISTIFTAH
        ),
        DhikrItem(
            id = 1013,
            arabicText = "سُبْحَانَكَ اللَّهُمَّ وَبِحَمْدِكَ، وَتَبَارَكَ اسْمُكَ، وَتَعَالَى جَدُّكَ، وَلَا إِلَهَ غَيْرُكَ",
            virtue = "من أجمع أدعية الاستفتاح وأحب الكلام إلى الله تعالى. (رواه أبو داود والترمذي والنسائي وابن ماجه وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1013,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_ISTIFTAH
        ),
        DhikrItem(
            id = 1014,
            arabicText = "اللَّهُ أَكْبَرُ كَبِيرًا، وَالْحَمْدُ لِلَّهِ كَثِيرًا، وَسُبْحَانَ اللَّهِ بُكْرَةً وَأَصِيلًا",
            virtue = "قال النبي ﷺ حين سمع رجلاً يستفتح بها: «عَجِبْتُ لَهَا، فُتِحَتْ لَهَا أَبْوَابُ السَّمَاءِ». (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1014,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_ISTIFTAH
        ),
        DhikrItem(
            id = 1015,
            arabicText = "الْحَمْدُ لِلَّهِ حَمْدًا كَثِيرًا طَيِّبًا مُبَارَكًا فِيهِ",
            virtue = "قال النبي ﷺ حين قالها رجل في الصلاة: «لَقَدْ رَأَيْتُ اثْنَيْ عَشَرَ مَلَكًا يَبْتَدِرُونَهَا أَيُّهُمْ يَرْفَعُهَا». (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1015,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_ISTIFTAH
        ),
        DhikrItem(
            id = 1016,
            arabicText = "وَجَّهْتُ وَجْهِيَ لِلَّذِي فَطَرَ السَّمَاوَاتِ وَالْأَرْضَ حَنِيفًا وَمَا أَنَا مِنَ الْمُشْرِكِينَ، إِنَّ صَلَاتِي وَنُسُكِي وَمَحْيَايَ وَمَمَاتِي لِلَّهِ رَبِّ الْعَالَمِينَ، لَا شَرِيكَ لَهُ وَبِذَلِكَ أُمِرْتُ وَأَنَا مِنَ الْمُسْلِمِينَ، اللَّهُمَّ أَنْتَ الْمَلِكُ لَا إِلَهَ إِلَّا أَنْتَ، أَنْتَ رَبِّي وَأَنَا عَبْدُكَ، ظَلَمْتُ نَفْسِي وَاعْتَرَفْتُ بِذَنْبِي فَاغْفِرْ لِي ذُنُوبِي جَمِيعًا إِنَّهُ لَا يَغْفِرُ الذُّنُوبَ إِلَّا أَنْتَ، وَاهْدِنِي لِأَحْسَنِ الْأَخْلَاقِ لَا يَهْدِي لِأَحْسَنِهَا إِلَّا أَنْتَ، وَاصْرِفْ عَنِّي سَيِّئَهَا لَا يَصْرِفُ عَنِّي سَيِّئَهَا إِلَّا أَنْتَ، لَبَّيْكَ وَسَعْدَيْكَ، وَالْخَيْرُ كُلُّهُ بِيَدَيْكَ، وَالشَّرُّ لَيْسَ إِلَيْكَ، أَنَا بِكَ وَإِلَيْكَ، تَبَارَكْتَ وَتَعَالَيْتَ، أَسْتَغْفِرُكَ وَأَتُوبُ إِلَيْكَ",
            virtue = "من أدعية الاستفتاح المأثورة عن النبي ﷺ في قيام الليل والفرائض. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1016,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_ISTIFTAH
        ),

        // 7. الركوع (4 أذكار)
        DhikrItem(
            id = 1017,
            arabicText = "سُبْحَانَ رَبِّيَ الْعَظِيمِ",
            virtue = "تسبيح الركوع ثلاث مرات أو أكثر تعظيماً لله عز وجل. (رواه مسلم وأبو داود والترمذي والنسائي وابن ماجه).",
            targetCount = 3,
            orderIndex = 1017,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_RUKU
        ),
        DhikrItem(
            id = 1018,
            arabicText = "سُبْحَانَكَ اللَّهُمَّ رَبَّنَا وَبِحَمْدِكَ، اللَّهُمَّ اغْفِرْ لِي",
            virtue = "كان النبي ﷺ يُكثر أن يقولها في ركوعه وسجوده يتأول القرآن. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1018,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_RUKU
        ),
        DhikrItem(
            id = 1019,
            arabicText = "سُبُّوحٌ قُدُّوسٌ، رَبُّ الْمَلَائِكَةِ وَالرُّوحِ",
            virtue = "كان النبي ﷺ يقولها في ركوعه وسجوده تنزيهاً لله وتقديساً له. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1019,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_RUKU
        ),
        DhikrItem(
            id = 1020,
            arabicText = "اللَّهُمَّ لَكَ رَكَعْتُ، وَبِكَ آمَنْتُ، وَلَكَ أَسْلَمْتُ، خَشَعَ لَكَ سَمْعِي، وَبَصَرِي، وَمُخِّي، وَعَظْمِي، وَعَصَبِي، وَمَا اسْتَقَلَّتْ بِهِ قَدَمِي",
            virtue = "إقرار بالخضوع والخشوع الكامل لله تعالى في الركوع. (رواه مسلم وأبو داود).",
            targetCount = 1,
            orderIndex = 1020,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_RUKU
        ),

        // 8. الرفع من الركوع (3 أذكار)
        DhikrItem(
            id = 1021,
            arabicText = "سَمِعَ اللَّهُ لِمَنْ حَمِدَهُ",
            virtue = "يقولها الإمام والمنفرد عند الرفع من الركوع. (رواه البخاري).",
            targetCount = 1,
            orderIndex = 1021,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_RISING_FROM_RUKU
        ),
        DhikrItem(
            id = 1022,
            arabicText = "رَبَّنَا وَلَكَ الْحَمْدُ، حَمْدًا كَثِيرًا طَيِّبًا مُبَارَكًا فِيهِ",
            virtue = "قال النبي ﷺ لمن قالها بعد الرفع: «رأيت بضعةً وثلاثين ملكاً يبتدرونها أيهم يكتبها أول». (رواه البخاري).",
            targetCount = 1,
            orderIndex = 1022,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_RISING_FROM_RUKU
        ),
        DhikrItem(
            id = 1023,
            arabicText = "رَبَّنَا لَكَ الْحَمْدُ مِلْءَ السَّمَاوَاتِ وَمِلْءَ الْأَرْضِ، وَمِلْءَ مَا بَيْنَهُمَا، وَمِلْءَ مَا شِئْتَ مِنْ شَيْءٍ بَعْدُ، أَهْلَ الثَّنَاءِ وَالْمَجْدِ، أَحَقُّ مَا قَالَ الْعَبْدُ، وَكُلُّنَا لَكَ عَبْدٌ، اللَّهُمَّ لَا مَانِعَ لِمَا أَعْطَيْتَ، وَلَا مُعْطِيَ لِمَا مَنَعْتَ، وَلَا يَنْفَعُ ذَا الْجَدِّ مِنْكَ الْجَدُّ",
            virtue = "ثناء عظيم على الله تعالى بعد الاعتدال من الركوع. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1023,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_RISING_FROM_RUKU
        ),

        // 9. السجود (6 أذكار)
        DhikrItem(
            id = 1024,
            arabicText = "سُبْحَانَ رَبِّيَ الْأَعْلَى",
            virtue = "تسبيح السجود ثلاث مرات أو أكثر؛ وأقرب ما يكون العبد من ربه وهو ساجد. (رواه مسلم وأهل السنن).",
            targetCount = 3,
            orderIndex = 1024,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_SUJUD
        ),
        DhikrItem(
            id = 1025,
            arabicText = "سُبْحَانَكَ اللَّهُمَّ رَبَّنَا وَبِحَمْدِكَ، اللَّهُمَّ اغْفِرْ لِي",
            virtue = "كان النبي ﷺ يُكثر منها في ركوعه وسجوده طلباً للمغفرة. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1025,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_SUJUD
        ),
        DhikrItem(
            id = 1026,
            arabicText = "سُبُّوحٌ قُدُّوسٌ، رَبُّ الْمَلَائِكَةِ وَالرُّوحِ",
            virtue = "تنزيه الله وتقديسه في الركوع والسجود. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1026,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_SUJUD
        ),
        DhikrItem(
            id = 1027,
            arabicText = "اللَّهُمَّ لَكَ سَجَدْتُ، وَبِكَ آمَنْتُ، وَلَكَ أَسْلَمْتُ، سَجَدَ وَجْهِي لِلَّذِي خَلَقَهُ، وَصَوَّرَهُ، وَشَقَّ سَمْعَهُ وَبَصَرَهُ، تَبَارَكَ اللَّهُ أَحْسَنُ الْخَالِقِينَ",
            virtue = "إقرار بالعبودية لله الخالق المصوّر حال السجود. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1027,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_SUJUD
        ),
        DhikrItem(
            id = 1028,
            arabicText = "اللَّهُمَّ اغْفِرْ لِي ذَنْبِي كُلَّهُ: دِقَّهُ وَجِلَّهُ، وَأَوَّلَهُ وَآخِرَهُ، وَعَلَانِيَتَهُ وَسِرَّهُ",
            virtue = "دعاء جامع في السجود لطلب مغفرة الذنوب صغيرها وكبيرها. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1028,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_SUJUD
        ),
        DhikrItem(
            id = 1029,
            arabicText = "اللَّهُمَّ إِنِّي أَعُوذُ بِرِضَاكَ مِنْ سَخَطِكَ، وَبِمُعَافَاتِكَ مِنْ عُقُوبَتِكَ، وَأَعُوذُ بِكَ مِنْكَ، لَا أُحْصِي ثَنَاءً عَلَيْكَ، أَنْتَ كَمَا أَثْنَيْتَ عَلَى نَفْسِكَ",
            virtue = "استعاذة بالله من سخطه وعقوبته واعتراف بالعجز عن إحصاء الثناء عليه. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1029,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_SUJUD
        ),

        // 10. الجلوس بين السجدتين (2 ذكر)
        DhikrItem(
            id = 1030,
            arabicText = "رَبِّ اغْفِرْ لِي، رَبِّ اغْفِرْ لِي",
            virtue = "كان النبي ﷺ يقولها بين السجدتين طلباً للمغفرة. (رواه أبو داود وابن ماجه وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1030,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_BETWEEN_SAJDAHS
        ),
        DhikrItem(
            id = 1031,
            arabicText = "اللَّهُمَّ اغْفِرْ لِي، وَارْحَمْنِي، وَاهْدِنِي، وَاجْبُرْنِي، وَعَافِنِي، وَارْزُقْنِي، وَارْفَعْنِي",
            virtue = "دعاء جامع بين السجدتين لخير الدنيا والآخرة. (رواه الترمذي وأبو داود وابن ماجه والحاكم وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1031,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_BETWEEN_SAJDAHS
        ),

        // 11. سجود التلاوة (2 ذكر)
        DhikrItem(
            id = 1032,
            arabicText = "سَجَدَ وَجْهِيَ لِلَّذِي خَلَقَهُ، وَشَقَّ سَمْعَهُ وَبَصَرَهُ بِحَوْلِهِ وَقُوَّتِهِ، ﴿فَتَبَارَكَ اللَّهُ أَحْسَنُ الْخَالِقِينَ﴾",
            virtue = "دعاء السجود عند تلاوة آية سجدة من القرآن الكريم. (رواه الترمذي وأبو داود والحاكم وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1032,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_SUJUD_TILAWAH
        ),
        DhikrItem(
            id = 1033,
            arabicText = "اللَّهُمَّ اكْتُبْ لِي بِهَا عِنْدَكَ أَجْرًا، وَضَعْ عَنِّي بِهَا وِزْرًا، وَاجْعَلْهَا لِي عِنْدَكَ ذُخْرًا، وَتَقَبَّلْهَا مِنِّي كَمَا تَقَبَّلْتَهَا مِنْ عَبْدِكَ دَاوُدَ",
            virtue = "دعاء مأثور في سجود التلاوة طلباً للأجر وحط الأوزار والقبول. (رواه الترمذي والحاكم وحسنه الألباني).",
            targetCount = 1,
            orderIndex = 1033,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_SUJUD_TILAWAH
        ),

        // 12. التشهد (1 ذكر)
        DhikrItem(
            id = 1034,
            arabicText = "التَّحِيَّاتُ لِلَّهِ وَالصَّلَوَاتُ وَالطَّيِّبَاتُ، السَّلَامُ عَلَيْكَ أَيُّهَا النَّبِيُّ وَرَحْمَةُ اللَّهِ وَبَرَكَاتُهُ، السَّلَامُ عَلَيْنَا وَعَلَى عِبَادِ اللَّهِ الصَّالِحِينَ، أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا اللَّهُ وَأَشْهَدُ أَنَّ مُحَمَّدًا عَبْدُهُ وَرَسُولُهُ",
            virtue = "التشهد الأول والأخير في الصلاة كما علّمه النبي ﷺ لأصحابه. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1034,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_TASHAHHUD
        ),

        // 13. الصلاة على النبي بعد التشهد (2 ذكر)
        DhikrItem(
            id = 1035,
            arabicText = "اللَّهُمَّ صَلِّ عَلَى مُحَمَّدٍ وَعَلَى آلِ مُحَمَّدٍ، كَمَا صَلَّيْتَ عَلَى إِبْرَاهِيمَ وَعَلَى آلِ إِبْرَاهِيمَ، إِنَّكَ حَمِيدٌ مَجِيدٌ، اللَّهُمَّ بَارِكْ عَلَى مُحَمَّدٍ وَعَلَى آلِ مُحَمَّدٍ، كَمَا بَارَكْتَ عَلَى إِبْرَاهِيمَ وَعَلَى آلِ إِبْرَاهِيمَ، إِنَّكَ حَمِيدٌ مَجِيدٌ",
            virtue = "الصلاة الإبراهيمية في التشهد الأخير من الصلاة. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1035,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_SALAWAT_AFTER_TASHAHHUD
        ),
        DhikrItem(
            id = 1036,
            arabicText = "اللَّهُمَّ صَلِّ عَلَى مُحَمَّدٍ وَعَلَى أَزْوَاجِهِ وَذُرِّيَّتِهِ، كَمَا صَلَّيْتَ عَلَى آلِ إِبْرَاهِيمَ، وَبَارِكْ عَلَى مُحَمَّدٍ وَعَلَى أَزْوَاجِهِ وَذُرِّيَّتِهِ، كَمَا بَارَكْتَ عَلَى آلِ إِبْرَاهِيمَ، إِنَّكَ حَمِيدٌ مَجِيدٌ",
            virtue = "صيغة أخرى صحيحة للصلاة على النبي ﷺ بعد التشهد. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1036,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_SALAWAT_AFTER_TASHAHHUD
        ),

        // 14. ما يقال بعد التشهد الأخير وقبل السلام (10 أذكار)
        DhikrItem(
            id = 1037,
            arabicText = "اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنْ عَذَابِ الْقَبْرِ، وَمِنْ عَذَابِ جَهَنَّمَ، وَمِنْ فِتْنَةِ الْمَحْيَا وَالْمَمَاتِ، وَمِنْ شَرِّ فِتْنَةِ الْمَسِيحِ الدَّجَّالِ",
            virtue = "أمر النبي ﷺ بالاستعاذة من هذه الأربع في التشهد الأخير قبل السلام. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1037,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_BEFORE_SALAM
        ),
        DhikrItem(
            id = 1038,
            arabicText = "اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنْ عَذَابِ الْقَبْرِ، وَأَعُوذُ بِكَ مِنْ فِتْنَةِ الْمَسِيحِ الدَّجَّالِ، وَأَعُوذُ بِكَ مِنْ فِتْنَةِ الْمَحْيَا وَالْمَمَاتِ، اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنَ الْمَأْثَمِ وَالْمَغْرَمِ",
            virtue = "استعاذة نبوية من الفتن والذنب والديْن قبل السلام. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1038,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_BEFORE_SALAM
        ),
        DhikrItem(
            id = 1039,
            arabicText = "اللَّهُمَّ إِنِّي ظَلَمْتُ نَفْسِي ظُلْمًا كَثِيرًا، وَلَا يَغْفِرُ الذُّنُوبَ إِلَّا أَنْتَ، فَاغْفِرْ لِي مَغْفِرَةً مِنْ عِنْدِكَ وَارْحَمْنِي، إِنَّكَ أَنْتَ الْغَفُورُ الرَّحِيمُ",
            virtue = "الدعاء الذي علّمه النبي ﷺ لأبي بكر الصديق رضي الله عنه ليدعو به في صلاته. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1039,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_BEFORE_SALAM
        ),
        DhikrItem(
            id = 1040,
            arabicText = "اللَّهُمَّ اغْفِرْ لِي مَا قَدَّمْتُ وَمَا أَخَّرْتُ، وَمَا أَسْرَرْتُ وَمَا أَعْلَنْتُ، وَمَا أَسْرَفْتُ، وَمَا أَنْتَ أَعْلَمُ بِهِ مِنِّي، أَنْتَ الْمُقَدِّمُ وَأَنْتَ الْمُؤَخِّرُ، لَا إِلَهَ إِلَّا أَنْتَ",
            virtue = "من آخر ما كان يقوله النبي ﷺ بين التشهد والتسليم. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1040,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_BEFORE_SALAM
        ),
        DhikrItem(
            id = 1041,
            arabicText = "اللَّهُمَّ أَعِنِّي عَلَى ذِكْرِكَ، وَشُكْرِكَ، وَحُسْنِ عِبَادَتِكَ",
            virtue = "أوصى النبي ﷺ معاذ بن جبل رضي الله عنه ألا يدع هذا الدعاء دبر كل صلاة. (رواه أبو داود والنسائي وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1041,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_BEFORE_SALAM
        ),
        DhikrItem(
            id = 1042,
            arabicText = "اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنَ الْبُخْلِ، وَأَعُوذُ بِكَ مِنَ الْجُبْنِ، وَأَعُوذُ بِكَ مِنْ أَنْ أُرَدَّ إِلَى أَرْذَلِ الْعُمُرِ، وَأَعُوذُ بِكَ مِنْ فِتْنَةِ الدُّنْيَا وَعَذَابِ الْقَبْرِ",
            virtue = "كان النبي ﷺ يتعوذ بهن دبر كل صلاة. (رواه البخاري).",
            targetCount = 1,
            orderIndex = 1042,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_BEFORE_SALAM
        ),
        DhikrItem(
            id = 1043,
            arabicText = "اللَّهُمَّ إِنِّي أَسْأَلُكَ الْجَنَّةَ وَأَعُوذُ بِكَ مِنَ النَّارِ",
            virtue = "دعاء جامع يُقال قبل السلام سؤالاً للجنة واستعاذة من النار. (رواه أبو داود وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1043,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_BEFORE_SALAM
        ),
        DhikrItem(
            id = 1044,
            arabicText = "اللَّهُمَّ بِعِلْمِكَ الْغَيْبَ وَقُدْرَتِكَ عَلَى الْخَلْقِ أَحْيِنِي مَا عَلِمْتَ الْحَيَاةَ خَيْرًا لِي، وَتَوَفَّنِي إِذَا عَلِمْتَ الْوَفَاةَ خَيْرًا لِي، اللَّهُمَّ إِنِّي أَسْأَلُكَ خَشْيَتَكَ فِي الْغَيْبِ وَالشَّهَادَةِ، وَأَسْأَلُكَ كَلِمَةَ الْحَقِّ فِي الرِّضَا وَالْغَضَبِ، وَأَسْأَلُكَ الْقَصْدَ فِي الْفَقْرِ وَالْغِنَى، وَأَسْأَلُكَ نَعِيمًا لَا يَنْفَدُ، وَأَسْأَلُكَ قُرَّةَ عَيْنٍ لَا تَنْقَطِعُ، وَأَسْأَلُكَ الرِّضَا بَعْدَ الْقَضَاءِ، وَأَسْأَلُكَ بَرْدَ الْعَيْشِ بَعْدَ الْمَوْتِ، وَأَسْأَلُكَ لَذَّةَ النَّظَرِ إِلَى وَجْهِكَ وَالشَّوْقَ إِلَى لِقَائِكَ فِي غَيْرِ ضَرَّاءَ مُضِرَّةٍ وَلَا فِتْنَةٍ مُضِلَّةٍ، اللَّهُمَّ زَيِّنَّا بِزِينَةِ الْإِيمَانِ، وَاجْعَلْنَا هُدَاةً مُهْتَدِينَ",
            virtue = "من جوامع الدعاء النبوي قبل السلام من الصلاة. (رواه النسائي وأحمد وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1044,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_BEFORE_SALAM
        ),
        DhikrItem(
            id = 1045,
            arabicText = "اللَّهُمَّ إِنِّي أَسْأَلُكَ يَا أَللَّهُ بِأَنَّكَ الْوَاحِدُ الْأَحَدُ الصَّمَدُ الَّذِي لَمْ يَلِدْ وَلَمْ يُولَدْ وَلَمْ يَكُنْ لَهُ كُفُوًا أَحَدٌ، أَنْ تَغْفِرَ لِي ذُنُوبِي إِنَّكَ أَنْتَ الْغَفُورُ الرَّحِيمُ",
            virtue = "سمعه النبي ﷺ قبل السلام فقال: «قد غُفر له، قد غُفر له» ثلاثاً. (رواه النسائي وأحمد وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1045,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_BEFORE_SALAM
        ),
        DhikrItem(
            id = 1046,
            arabicText = "اللَّهُمَّ إِنِّي أَسْأَلُكَ بِأَنَّ لَكَ الْحَمْدُ لَا إِلَهَ إِلَّا أَنْتَ وَحْدَكَ لَا شَرِيكَ لَكَ، الْمَنَّانُ، يَا بَدِيعَ السَّمَاوَاتِ وَالْأَرْضِ، يَا ذَا الْجَلَالِ وَالْإِكْرَامِ، يَا حَيُّ يَا قَيُّومُ إِنِّي أَسْأَلُكَ الْجَنَّةَ وَأَعُوذُ بِكَ مِنَ النَّارِ",
            virtue = "دعا به رجل في صلاته فقال ﷺ: «لقد دعا الله باسمه الأعظم الذي إذا دُعي به أجاب». (رواه أهل السنن وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1046,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_BEFORE_SALAM
        ),

        // 15. الذكر بعد السلام من الصلاة (7 أذكار - دون تكرار ما في أذكار الصباح والمساء)
        DhikrItem(
            id = 1047,
            arabicText = "أَسْتَغْفِرُ اللَّهَ",
            virtue = "يُقال ثلاثاً فور السلام من الصلاة المكتوبة طلباً للمغفرة وجبر النقص في الصلاة. (رواه مسلم).",
            targetCount = 3,
            orderIndex = 1047,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_AFTER_SALAM
        ),
        DhikrItem(
            id = 1048,
            arabicText = "اللَّهُمَّ أَنْتَ السَّلَامُ وَمِنْكَ السَّلَامُ، تَبَارَكْتَ يَا ذَا الْجَلَالِ وَالْإِكْرَامِ",
            virtue = "يُقال بعد الاستغفار ثلاثاً عقب السلام من الصلاة المكتوبة. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1048,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_AFTER_SALAM
        ),
        DhikrItem(
            id = 1049,
            arabicText = "لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ، اللَّهُمَّ لَا مَانِعَ لِمَا أَعْطَيْتَ، وَلَا مُعْطِيَ لِمَا مَنَعْتَ، وَلَا يَنْفَعُ ذَا الْجَدِّ مِنْكَ الْجَدُّ",
            virtue = "كان النبي ﷺ يقولها دبر كل صلاة مكتوبة إذا سلّم. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1049,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_AFTER_SALAM
        ),
        DhikrItem(
            id = 1050,
            arabicText = "لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ، لَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ، لَا إِلَهَ إِلَّا اللَّهُ، وَلَا نَعْبُدُ إِلَّا إِيَّاهُ، لَهُ النِّعْمَةُ وَلَهُ الْفَضْلُ وَلَهُ الثَّنَاءُ الْحَسَنُ، لَا إِلَهَ إِلَّا اللَّهُ مُخْلِصِينَ لَهُ الدِّينَ وَلَوْ كَرِهَ الْكَافِرُونَ",
            virtue = "كان ابن الزبير رضي الله عنه يهلل بهن دبر كل صلاة ويُخبر أن النبي ﷺ كان يهلل بهن دبر كل صلاة. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1050,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_AFTER_SALAM
        ),
        DhikrItem(
            id = 1051,
            arabicText = "سُبْحَانَ اللَّهِ، وَالْحَمْدُ لِلَّهِ، وَاللَّهُ أَكْبَرُ",
            virtue = "ثلاثاً وثلاثين لكل واحدة (99) دبر كل صلاة؛ غُفرت خطاياه وإن كانت مثل زبد البحر. (رواه مسلم).",
            targetCount = 33,
            orderIndex = 1051,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_AFTER_SALAM
        ),
        DhikrItem(
            id = 1052,
            arabicText = "لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ",
            virtue = "يُقال تمام المائة بعد التسبيح والتحميد والتكبير دبر كل صلاة مكتوبة؛ تُغفر به الخطايا وإن كانت مثل زبد البحر. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1052,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_AFTER_SALAM
        ),
        DhikrItem(
            id = 1053,
            arabicText = "لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ، يُحْيِي وَيُمِيتُ، وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ",
            virtue = "عشر مرات بعد صلاة المغرب والصبح. (رواه الترمذي وأحمد وحسنه الألباني).",
            targetCount = 10,
            orderIndex = 1053,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_AFTER_SALAM
        ),

        // 16. دعاء الاستخارة (1 ذكر)
        DhikrItem(
            id = 1054,
            arabicText = "اللَّهُمَّ إِنِّي أَسْتَخِيرُكَ بِعِلْمِكَ، وَأَسْتَقْدِرُكَ بِقُدْرَتِكَ، وَأَسْأَلُكَ مِنْ فَضْلِكَ الْعَظِيمِ، فَإِنَّكَ تَقْدِرُ وَلَا أَقْدِرُ، وَتَعْلَمُ وَلَا أَعْلَمُ، وَأَنْتَ عَلَّامُ الْغُيُوبِ، اللَّهُمَّ إِنْ كُنْتَ تَعْلَمُ أَنَّ هَذَا الْأَمْرَ خَيْرٌ لِي فِي دِينِي وَمَعَاشِي وَعَاقِبَةِ أَمْرِي - أَوْ قَالَ: عَاجِلِ أَمْرِي وَآجِلِهِ - فَاقْدُرْهُ لِي وَيَسِّرْهُ لِي ثُمَّ بَارِكْ لِي فِيهِ، وَإِنْ كُنْتَ تَعْلَمُ أَنَّ هَذَا الْأَمْرَ شَرٌّ لِي فِي دِينِي وَمَعَاشِي وَعَاقِبَةِ أَمْرِي - أَوْ قَالَ: عَاجِلِ أَمْرِي وَآجِلِهِ - فَاصْرِفْهُ عَنِّي وَاصْرِفْنِي عَنْهُ وَاقْدُرْ لِيَ الْخَيْرَ حَيْثُ كَانَ ثُمَّ أَرْضِنِي بِهِ",
            virtue = "دعاء صلاة الاستخارة بعد ركعتين من غير الفريضة؛ تفويض الأمر لله وسؤاله التيسير والخيرة، ويُسمّي حاجته. (رواه البخاري).",
            targetCount = 1,
            orderIndex = 1054,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_ISTIKHARAH
        ),

        // 17. دعاء من أصابه وسوسة في الصلاة (1 ذكر)
        DhikrItem(
            id = 1055,
            arabicText = "أَعُوذُ بِاللَّهِ مِنَ الشَّيْطَانِ الرَّجِيمِ",
            virtue = "من أصابه وسوسة في صلاته فليستعذ بالله من الشيطان الرجيم وليتفل عن يساره ثلاثاً. (رواه مسلم).",
            targetCount = 3,
            orderIndex = 1055,
            category = AzkarCatalogMeta.CATEGORY_PRAYER,
            chapter = CHAPTER_WASWASAH
        )
    )
}
