package com.example.data.local

import com.example.data.model.DhikrItem

object FoodHomeClothingAzkarData {

    // ==========================
    // 1) فئة الطعام والشراب (food)
    // ==========================
    const val CHAPTER_BEFORE_FOOD = "الذكر قبل الطعام"
    const val CHAPTER_AFTER_FOOD = "الذكر عند الفراغ من الطعام"
    const val CHAPTER_GUEST_FOR_HOST = "دعاء الضيف لصاحب الطعام"
    const val CHAPTER_FOR_GIVER_OF_DRINK = "الدعاء لمن سقاه أو أراد أن يسقيه"
    const val CHAPTER_IFTAR_AT_HOST = "الدعاء إذا أفطر عند أهل بيت"
    const val CHAPTER_FIRST_FRUIT = "الدعاء عند رؤية باكورة الثمر"
    const val CHAPTER_FASTING_IFTAR = "الدعاء عند إفطار الصائم"

    val FOOD_AZKAR: List<DhikrItem> = listOf(
        DhikrItem(
            id = 1100,
            arabicText = "بِسْمِ اللَّهِ",
            virtue = "إذا أكل أحدكم فليذكر اسم الله تعالى عند أول طعامه. (رواه أبو داود والترمذي وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1100,
            category = AzkarCatalogMeta.CATEGORY_FOOD,
            chapter = CHAPTER_BEFORE_FOOD
        ),
        DhikrItem(
            id = 1101,
            arabicText = "بِسْمِ اللَّهِ فِي أَوَّلِهِ وَآخِرِهِ",
            virtue = "يقوله من نسي أن يذكر اسم الله في أول طعامه ثم تذكّر في أثنائه. (رواه أبو داود والترمذي وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1101,
            category = AzkarCatalogMeta.CATEGORY_FOOD,
            chapter = CHAPTER_BEFORE_FOOD
        ),
        DhikrItem(
            id = 1102,
            arabicText = "اللَّهُمَّ بَارِكْ لَنَا فِيهِ وَأَطْعِمْنَا خَيْرًا مِنْهُ",
            virtue = "دعاء من أطعمه الله طعاماً طلباً للبركة فيه والرزق بخير منه. (رواه الترمذي وحسنه الألباني).",
            targetCount = 1,
            orderIndex = 1102,
            category = AzkarCatalogMeta.CATEGORY_FOOD,
            chapter = CHAPTER_BEFORE_FOOD
        ),
        DhikrItem(
            id = 1103,
            arabicText = "اللَّهُمَّ بَارِكْ لَنَا فِيهِ وَزِدْنَا مِنْهُ",
            virtue = "يُقال عند شرب اللبن خاصة؛ فإنه ليس شيء يجزي من الطعام والشراب إلا اللبن. (رواه الترمذي وحسنه الألباني).",
            targetCount = 1,
            orderIndex = 1103,
            category = AzkarCatalogMeta.CATEGORY_FOOD,
            chapter = CHAPTER_BEFORE_FOOD
        ),
        DhikrItem(
            id = 1104,
            arabicText = "الْحَمْدُ لِلَّهِ الَّذِي أَطْعَمَنِي هَذَا، وَرَزَقَنِيهِ، مِنْ غَيْرِ حَوْلٍ مِنِّي وَلَا قُوَّةٍ",
            virtue = "من أكل طعاماً ثم قالها غُفر له ما تقدّم من ذنبه. (رواه أبو داود والترمذي وابن ماجه وحسنه الألباني).",
            targetCount = 1,
            orderIndex = 1104,
            category = AzkarCatalogMeta.CATEGORY_FOOD,
            chapter = CHAPTER_AFTER_FOOD
        ),
        DhikrItem(
            id = 1105,
            arabicText = "الْحَمْدُ لِلَّهِ حَمْدًا كَثِيرًا طَيِّبًا مُبَارَكًا فِيهِ، غَيْرَ مَكْفِيٍّ وَلَا مُوَدَّعٍ، وَلَا مُسْتَغْنًى عَنْهُ رَبَّنَا",
            virtue = "كان النبي ﷺ يقوله إذا رُفعت مائدته شكراً لله وافتقاراً دائماً إليه. (رواه البخاري).",
            targetCount = 1,
            orderIndex = 1105,
            category = AzkarCatalogMeta.CATEGORY_FOOD,
            chapter = CHAPTER_AFTER_FOOD
        ),
        DhikrItem(
            id = 1106,
            arabicText = "اللَّهُمَّ بَارِكْ لَهُمْ فِيمَا رَزَقْتَهُمْ، وَاغْفِرْ لَهُمْ وَارْحَمْهُمْ",
            virtue = "دعاء الضيف لصاحب الطعام بالبركة في الرزق والمغفرة والرحمة. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1106,
            category = AzkarCatalogMeta.CATEGORY_FOOD,
            chapter = CHAPTER_GUEST_FOR_HOST
        ),
        DhikrItem(
            id = 1107,
            arabicText = "اللَّهُمَّ أَطْعِمْ مَنْ أَطْعَمَنِي، وَاسْقِ مَنْ سَقَانِي",
            virtue = "دعاء النبي ﷺ لمن أطعمه وسقاه في سبيل الله. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1107,
            category = AzkarCatalogMeta.CATEGORY_FOOD,
            chapter = CHAPTER_FOR_GIVER_OF_DRINK
        ),
        DhikrItem(
            id = 1108,
            arabicText = "أَفْطَرَ عِنْدَكُمُ الصَّائِمُونَ، وَأَكَلَ طَعَامَكُمُ الْأَبْرَارُ، وَصَلَّتْ عَلَيْكُمُ الْمَلَائِكَةُ",
            virtue = "كان النبي ﷺ يدعو بهذا الدعاء إذا أفطر عند أهل بيت. (رواه أبو داود وابن ماجه وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1108,
            category = AzkarCatalogMeta.CATEGORY_FOOD,
            chapter = CHAPTER_IFTAR_AT_HOST
        ),
        DhikrItem(
            id = 1109,
            arabicText = "اللَّهُمَّ بَارِكْ لَنَا فِي ثَمَرِنَا، وَبَارِكْ لَنَا فِي مَدِينَتِنَا، وَبَارِكْ لَنَا فِي صَاعِنَا، وَبَارِكْ لَنَا فِي مُدِّنَا",
            virtue = "كان النبي ﷺ يدعو به إذا أُتي بأول الثمرة طلباً للبركة في الرزق والمكاييل والبلد. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1109,
            category = AzkarCatalogMeta.CATEGORY_FOOD,
            chapter = CHAPTER_FIRST_FRUIT
        ),
        DhikrItem(
            id = 1110,
            arabicText = "ذَهَبَ الظَّمَأُ، وَابْتَلَّتِ الْعُرُوقُ، وَثَبَتَ الْأَجْرُ إِنْ شَاءَ اللَّهُ",
            virtue = "كان النبي ﷺ يقوله عند إفطاره من الصيام. (رواه أبو داود وحسنه الألباني).",
            targetCount = 1,
            orderIndex = 1110,
            category = AzkarCatalogMeta.CATEGORY_FOOD,
            chapter = CHAPTER_FASTING_IFTAR
        ),
        DhikrItem(
            id = 1111,
            arabicText = "اللَّهُمَّ إِنِّي أَسْأَلُكَ بِرَحْمَتِكَ الَّتِي وَسِعَتْ كُلَّ شَيْءٍ أَنْ تَغْفِرَ لِي",
            virtue = "كان عبد الله بن عمرو رضي الله عنهما يدعو به عند إفطاره. (رواه ابن ماجه وحسّن الحافظ ابن حجر إسناده).",
            targetCount = 1,
            orderIndex = 1111,
            category = AzkarCatalogMeta.CATEGORY_FOOD,
            chapter = CHAPTER_FASTING_IFTAR
        )
    )

    // ==========================
    // 2) فئة المنزل (home)
    // ==========================
    const val CHAPTER_ENTERING_HOME = "الذكر عند دخول المنزل"
    const val CHAPTER_LEAVING_HOME = "الذكر عند الخروج من المنزل"
    const val CHAPTER_ENTERING_TOILET = "دعاء دخول الخلاء"
    const val CHAPTER_LEAVING_TOILET = "دعاء الخروج من الخلاء"

    val HOME_AZKAR: List<DhikrItem> = listOf(
        DhikrItem(
            id = 1112,
            arabicText = "بِسْمِ اللَّهِ وَلَجْنَا، وَبِسْمِ اللَّهِ خَرَجْنَا، وَعَلَى اللَّهِ رَبِّنَا تَوَكَّلْنَا",
            virtue = "يقوله إذا دخل بيته ثم يسلّم على أهله؛ وذكر الله عند دخول البيت يطرد الشيطان ويجلب البركة. (رواه أبو داود وحسّنه ابن باز).",
            targetCount = 1,
            orderIndex = 1112,
            category = AzkarCatalogMeta.CATEGORY_HOME,
            chapter = CHAPTER_ENTERING_HOME
        ),
        DhikrItem(
            id = 1113,
            arabicText = "بِسْمِ اللَّهِ، تَوَكَّلْتُ عَلَى اللَّهِ، وَلَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ",
            virtue = "من قالها حين يخرج من بيته يُقال له: هُديتَ وكُفيتَ ووُقيتَ، وتنحّى عنه الشيطان. (رواه أبو داود والترمذي وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1113,
            category = AzkarCatalogMeta.CATEGORY_HOME,
            chapter = CHAPTER_LEAVING_HOME
        ),
        DhikrItem(
            id = 1114,
            arabicText = "اللَّهُمَّ إِنِّي أَعُوذُ بِكَ أَنْ أَضِلَّ أَوْ أُضَلَّ، أَوْ أَزِلَّ أَوْ أُزَلَّ، أَوْ أَظْلِمَ أَوْ أُظْلَمَ، أَوْ أَجْهَلَ أَوْ يُجْهَلَ عَلَيَّ",
            virtue = "ما خرج النبي ﷺ من بيته قط إلا رفع طرفه إلى السماء ودعا بهذا الدعاء. (رواه أبو داود والترمذي والنسائي وابن ماجه وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1114,
            category = AzkarCatalogMeta.CATEGORY_HOME,
            chapter = CHAPTER_LEAVING_HOME
        ),
        DhikrItem(
            id = 1115,
            arabicText = "بِسْمِ اللَّهِ، اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنَ الْخُبُثِ وَالْخَبَائِثِ",
            virtue = "سترُ ما بين أعين الجن وعورات بني آدم إذا دخل أحدهم الخلاء التسمية والاستعاذة بالله من الخبث والخبائث. (رواه البخاري ومسلم، وزيادة التسمية عند الترمذي وصححها الألباني).",
            targetCount = 1,
            orderIndex = 1115,
            category = AzkarCatalogMeta.CATEGORY_HOME,
            chapter = CHAPTER_ENTERING_TOILET
        ),
        DhikrItem(
            id = 1116,
            arabicText = "غُفْرَانَكَ",
            virtue = "كان النبي ﷺ إذا خرج من الخلاء قال: غفرانك. (رواه أبو داود والترمذي وابن ماجه وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1116,
            category = AzkarCatalogMeta.CATEGORY_HOME,
            chapter = CHAPTER_LEAVING_TOILET
        )
    )

    // ==========================
    // 3) فئة الملابس (clothing)
    // ==========================
    const val CHAPTER_WEARING_CLOTHES = "دعاء لبس الثوب"
    const val CHAPTER_WEARING_NEW_CLOTHES = "دعاء لبس الثوب الجديد"
    const val CHAPTER_FOR_ONE_WEARING_NEW = "الدعاء لمن لبس ثوباً جديداً"
    const val CHAPTER_TAKING_OFF_CLOTHES = "ما يقول إذا وضع ثوبه"

    val CLOTHING_AZKAR: List<DhikrItem> = listOf(
        DhikrItem(
            id = 1117,
            arabicText = "الْحَمْدُ لِلَّهِ الَّذِي كَسَانِي هَذَا الثَّوْبَ وَرَزَقَنِيهِ مِنْ غَيْرِ حَوْلٍ مِنِّي وَلَا قُوَّةٍ",
            virtue = "من لبس ثوباً فقالها غُفر له ما تقدّم من ذنبه. (رواه أبو داود والترمذي وابن ماجه وحسنه الألباني).",
            targetCount = 1,
            orderIndex = 1117,
            category = AzkarCatalogMeta.CATEGORY_CLOTHING,
            chapter = CHAPTER_WEARING_CLOTHES
        ),
        DhikrItem(
            id = 1118,
            arabicText = "اللَّهُمَّ لَكَ الْحَمْدُ أَنْتَ كَسَوْتَنِيهِ، أَسْأَلُكَ مِنْ خَيْرِهِ وَخَيْرِ مَا صُنِعَ لَهُ، وَأَعُوذُ بِكَ مِنْ شَرِّهِ وَشَرِّ مَا صُنِعَ لَهُ",
            virtue = "كان النبي ﷺ إذا استجدّ ثوباً سمّاه باسمه ثم دعا بهذا الدعاء. (رواه أبو داود والترمذي وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1118,
            category = AzkarCatalogMeta.CATEGORY_CLOTHING,
            chapter = CHAPTER_WEARING_NEW_CLOTHES
        ),
        DhikrItem(
            id = 1119,
            arabicText = "تُبْلِي وَيُخْلِفُ اللَّهُ تَعَالَى",
            virtue = "دعاءٌ لمن لبس ثوباً جديداً بالبركة وطول الانتفاع به وإخلاف الله غيره. (رواه أبو داود وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1119,
            category = AzkarCatalogMeta.CATEGORY_CLOTHING,
            chapter = CHAPTER_FOR_ONE_WEARING_NEW
        ),
        DhikrItem(
            id = 1120,
            arabicText = "الْبَسْ جَدِيدًا، وَعِشْ حَمِيدًا، وَمُتْ شَهِيدًا",
            virtue = "دعا به النبي ﷺ لابن عمر رضي الله عنهما حين رأى عليه قميصاً جديداً. (رواه ابن ماجه وأحمد وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1120,
            category = AzkarCatalogMeta.CATEGORY_CLOTHING,
            chapter = CHAPTER_FOR_ONE_WEARING_NEW
        ),
        DhikrItem(
            id = 1121,
            arabicText = "بِسْمِ اللَّهِ",
            virtue = "سترُ ما بين أعين الجن وعورات بني آدم إذا وضع الرجل ثوبه أن يقول: بسم الله. (رواه الطبراني وصححه الألباني في صحيح الجامع).",
            targetCount = 1,
            orderIndex = 1121,
            category = AzkarCatalogMeta.CATEGORY_CLOTHING,
            chapter = CHAPTER_TAKING_OFF_CLOTHES
        )
    )
}
