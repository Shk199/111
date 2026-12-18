package com.example.data.local

import com.example.data.model.DhikrItem

object IllnessTravelHajjAzkarData {

    // ==========================
    // 6) فئة المرض (illness)
    // ==========================
    const val CHAPTER_VISITING_SICK = "الدعاء للمريض في عيادته"
    const val CHAPTER_HOPELESS_SICK = "ما يقول المريض الذي يئس من حياته"
    const val CHAPTER_BODY_PAIN = "دعاء من أصابه وجع في جسده"
    const val CHAPTER_AFFLICTED = "دعاء من أُصيب بمصيبة"

    val ILLNESS_AZKAR: List<DhikrItem> = listOf(
        DhikrItem(
            id = 1150,
            arabicText = "لَا بَأْسَ، طَهُورٌ إِنْ شَاءَ اللَّهُ",
            virtue = "كان النبي ﷺ إذا دخل على مريض يعوده قالها له تطييباً لقلبه ورجاءً في كفارة الذنوب. (رواه البخاري).",
            targetCount = 1,
            orderIndex = 1150,
            category = AzkarCatalogMeta.CATEGORY_ILLNESS,
            chapter = CHAPTER_VISITING_SICK
        ),
        DhikrItem(
            id = 1151,
            arabicText = "أَسْأَلُ اللَّهَ الْعَظِيمَ رَبَّ الْعَرْشِ الْعَظِيمِ أَنْ يَشْفِيَكَ",
            virtue = "من عاد مريضاً لم يحضر أجله فقالها عنده سبع مرار إلا عافاه الله من ذلك المرض. (رواه أبو داود والترمذي وصححه الألباني).",
            targetCount = 7,
            orderIndex = 1151,
            category = AzkarCatalogMeta.CATEGORY_ILLNESS,
            chapter = CHAPTER_VISITING_SICK
        ),
        DhikrItem(
            id = 1152,
            arabicText = "اللَّهُمَّ اغْفِرْ لِي وَارْحَمْنِي وَأَلْحِقْنِي بِالرَّفِيقِ الْأَعْلَى",
            virtue = "دعا به النبي ﷺ عند اشتداد مرضه واحتضاره. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1152,
            category = AzkarCatalogMeta.CATEGORY_ILLNESS,
            chapter = CHAPTER_HOPELESS_SICK
        ),
        DhikrItem(
            id = 1153,
            arabicText = "لَا إِلَهَ إِلَّا اللَّهُ، إِنَّ لِلْمَوْتِ سَكَرَاتٍ",
            virtue = "كان النبي ﷺ يدخل يديه في الماء فيمسح بهما وجهه ويقولها عند سكرات الموت. (رواه البخاري).",
            targetCount = 1,
            orderIndex = 1153,
            category = AzkarCatalogMeta.CATEGORY_ILLNESS,
            chapter = CHAPTER_HOPELESS_SICK
        ),
        DhikrItem(
            id = 1154,
            arabicText = "أَعُوذُ بِاللَّهِ وَقُدْرَتِهِ مِنْ شَرِّ مَا أَجِدُ وَأُحَاذِرُ",
            virtue = "يضع يده على الذي يألم من جسده ويقول «بسم الله» ثلاثاً، ثم يقول هذا الدعاء سبع مرات. (رواه مسلم).",
            targetCount = 7,
            orderIndex = 1154,
            category = AzkarCatalogMeta.CATEGORY_ILLNESS,
            chapter = CHAPTER_BODY_PAIN
        ),
        DhikrItem(
            id = 1155,
            arabicText = "أَذْهِبِ الْبَاسَ رَبَّ النَّاسِ، وَاشْفِ أَنْتَ الشَّافِي، لَا شِفَاءَ إِلَّا شِفَاؤُكَ، شِفَاءً لَا يُغَادِرُ سَقَمًا",
            virtue = "كان النبي ﷺ يعوّذ به بعض أهله يمسح بيده اليمنى ويدعو بالشفاء التام. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1155,
            category = AzkarCatalogMeta.CATEGORY_ILLNESS,
            chapter = CHAPTER_BODY_PAIN
        ),
        DhikrItem(
            id = 1156,
            arabicText = "إِنَّا لِلَّهِ وَإِنَّا إِلَيْهِ رَاجِعُونَ، اللَّهُمَّ أْجُرْنِي فِي مُصِيبَتِي، وَأَخْلِفْ لِي خَيْرًا مِنْهَا",
            virtue = "ما من مسلم تصيبه مصيبة فيقولها إلا آجره الله في مصيبته وأخلف له خيراً منها. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1156,
            category = AzkarCatalogMeta.CATEGORY_ILLNESS,
            chapter = CHAPTER_AFFLICTED
        )
    )

    // ==========================
    // 7) فئة السفر والركوب (travel)
    // ==========================
    const val CHAPTER_RIDING = "دعاء الركوب"
    const val CHAPTER_TRAVEL = "دعاء السفر والرجوع منه"
    const val CHAPTER_ENTERING_TOWN = "دعاء دخول القرية أو البلدة"
    const val CHAPTER_ENTERING_MARKET = "دعاء دخول السوق"
    const val CHAPTER_FAREWELL = "دعاء المسافر للمقيم والمقيم للمسافر"
    const val CHAPTER_TRAVEL_ASCENT = "التكبير والتسبيح في سير السفر"

    val TRAVEL_AZKAR: List<DhikrItem> = listOf(
        DhikrItem(
            id = 1157,
            arabicText = "بِسْمِ اللَّهِ، الْحَمْدُ لِلَّهِ، ﴿سُبْحَانَ الَّذِي سَخَّرَ لَنَا هَذَا وَمَا كُنَّا لَهُ مُقْرِنِينَ ۞ وَإِنَّا إِلَى رَبِّنَا لَمُنْقَلِبُونَ﴾، الْحَمْدُ لِلَّهِ (ثلاثاً)، اللَّهُ أَكْبَرُ (ثلاثاً)، سُبْحَانَكَ اللَّهُمَّ إِنِّي ظَلَمْتُ نَفْسِي فَاغْفِرْ لِي، فَإِنَّهُ لَا يَغْفِرُ الذُّنُوبَ إِلَّا أَنْتَ",
            virtue = "دعاء ركوب الدابة أو المركبة شكراً لله على تسخيرها واستغفاراً له. (رواه أبو داود والترمذي وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1157,
            category = AzkarCatalogMeta.CATEGORY_TRAVEL,
            chapter = CHAPTER_RIDING
        ),
        DhikrItem(
            id = 1158,
            arabicText = "اللَّهُ أَكْبَرُ (ثلاثاً)، ﴿سُبْحَانَ الَّذِي سَخَّرَ لَنَا هَذَا وَمَا كُنَّا لَهُ مُقْرِنِينَ ۞ وَإِنَّا إِلَى رَبِّنَا لَمُنْقَلِبُونَ﴾، اللَّهُمَّ إِنَّا نَسْأَلُكَ فِي سَفَرِنَا هَذَا الْبِرَّ وَالتَّقْوَى، وَمِنَ الْعَمَلِ مَا تَرْضَى، اللَّهُمَّ هَوِّنْ عَلَيْنَا سَفَرَنَا هَذَا وَاطْوِ عَنَّا بُعْدَهُ، اللَّهُمَّ أَنْتَ الصَّاحِبُ فِي السَّفَرِ، وَالْخَلِيفَةُ فِي الْأَهْلِ، اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنْ وَعْثَاءِ السَّفَرِ، وَكَآبَةِ الْمَنْظَرِ، وَسُوءِ الْمُنْقَلَبِ فِي الْمَالِ وَالْأَهْلِ",
            virtue = "كان النبي ﷺ إذا استوى على بعيره خارجاً إلى سفر كبّر ثلاثاً ثم دعا بهذا الدعاء. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1158,
            category = AzkarCatalogMeta.CATEGORY_TRAVEL,
            chapter = CHAPTER_TRAVEL
        ),
        DhikrItem(
            id = 1159,
            arabicText = "آيِبُونَ تَائِبُونَ عَابِدُونَ لِرَبِّنَا حَامِدُونَ",
            virtue = "يُزاد عند الرجوع من السفر بعد دعاء السفر حمداً لله وتوبةً إليه. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1159,
            category = AzkarCatalogMeta.CATEGORY_TRAVEL,
            chapter = CHAPTER_TRAVEL
        ),
        DhikrItem(
            id = 1160,
            arabicText = "اللَّهُمَّ رَبَّ السَّمَاوَاتِ السَّبْعِ وَمَا أَظْلَلْنَ، وَرَبَّ الْأَرَضِينَ السَّبْعِ وَمَا أَقْلَلْنَ، وَرَبَّ الشَّيَاطِينِ وَمَا أَضْلَلْنَ، وَرَبَّ الرِّيَاحِ وَمَا ذَرَيْنَ، أَسْأَلُكَ خَيْرَ هَذِهِ الْقَرْيَةِ وَخَيْرَ أَهْلِهَا، وَخَيْرَ مَا فِيهَا، وَأَعُوذُ بِكَ مِنْ شَرِّهَا وَشَرِّ أَهْلِهَا، وَشَرِّ مَا فِيهَا",
            virtue = "دعاء دخول قرية أو بلد جديد سؤالاً لخيرها واستعاذةً من شرها. (رواه الحاكم وصححه ووافقه الذهبي والألباني في الكلم الطيب).",
            targetCount = 1,
            orderIndex = 1160,
            category = AzkarCatalogMeta.CATEGORY_TRAVEL,
            chapter = CHAPTER_ENTERING_TOWN
        ),
        DhikrItem(
            id = 1161,
            arabicText = "لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ، يُحْيِي وَيُمِيتُ، وَهُوَ حَيٌّ لَا يَمُوتُ، بِيَدِهِ الْخَيْرُ، وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ",
            virtue = "من دخل السوق فقالها كتب الله له ألف ألف حسنة، ومحا عنه ألف ألف سيئة، ورفع له ألف ألف درجة. (رواه الترمذي وابن ماجه وحسنه الألباني).",
            targetCount = 1,
            orderIndex = 1161,
            category = AzkarCatalogMeta.CATEGORY_TRAVEL,
            chapter = CHAPTER_ENTERING_MARKET
        ),
        DhikrItem(
            id = 1162,
            arabicText = "أَسْتَوْدِعُكُمُ اللَّهَ الَّذِي لَا تَضِيعُ وَدَائِعُهُ",
            virtue = "دعاء المسافر لمن يودعه من أهله وأصحابه؛ فإن الله يحفظ ما استُودع عنده. (رواه أحمد وابن ماجه وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1162,
            category = AzkarCatalogMeta.CATEGORY_TRAVEL,
            chapter = CHAPTER_FAREWELL
        ),
        DhikrItem(
            id = 1163,
            arabicText = "أَسْتَوْدِعُ اللَّهَ دِينَكَ، وَأَمَانَتَكَ، وَخَوَاتِيمَ عَمَلِكَ",
            virtue = "كان النبي ﷺ يودع المسافر بهذا الدعاء حفظاً لدينه وأهله وحسن ختامه. (رواه أحمد والترمذي وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1163,
            category = AzkarCatalogMeta.CATEGORY_TRAVEL,
            chapter = CHAPTER_FAREWELL
        ),
        DhikrItem(
            id = 1164,
            arabicText = "زَوَّدَكَ اللَّهُ التَّقْوَى، وَغَفَرَ ذَنْبَكَ، وَيَسَّرَ لَكَ الْخَيْرَ حَيْثُ مَا كُنْتَ",
            virtue = "دعاء المقيم للمسافر بالتقوى والمغفرة وتيسير الخير أينما حلّ. (رواه الترمذي وحسنه الألباني).",
            targetCount = 1,
            orderIndex = 1164,
            category = AzkarCatalogMeta.CATEGORY_TRAVEL,
            chapter = CHAPTER_FAREWELL
        ),
        DhikrItem(
            id = 1165,
            arabicText = "التَّكْبِيرُ عِنْدَ الصُّعُودِ (اللَّهُ أَكْبَرُ)، وَالتَّسْبِيحُ عِنْدَ النُّزُولِ (سُبْحَانَ اللَّهِ)",
            virtue = "كان النبي ﷺ وأصحابه إذا صعدوا كبّروا، وإذا نزلوا سبّحوا في السفر. (رواه البخاري).",
            targetCount = 1,
            orderIndex = 1165,
            category = AzkarCatalogMeta.CATEGORY_TRAVEL,
            chapter = CHAPTER_TRAVEL_ASCENT
        )
    )

    // ==========================
    // 8) فئة الحج والعمرة (hajj)
    // ==========================
    const val CHAPTER_TALBIYAH = "التلبية"
    const val CHAPTER_BLACK_STONE = "التكبير إذا أتى الحجر الأسود"
    const val CHAPTER_TAWAF_CORNERS = "الدعاء بين الركن اليماني والحجر الأسود"
    const val CHAPTER_SAFA_MARWAH = "دعاء الوقوف على الصفا والمروة"
    const val CHAPTER_ARAFAH = "الدعاء يوم عرفة"
    const val CHAPTER_JAMARAT = "التكبير عند رمي الجمار"

    val HAJJ_AZKAR: List<DhikrItem> = listOf(
        DhikrItem(
            id = 1166,
            arabicText = "لَبَّيْكَ اللَّهُمَّ لَبَّيْكَ، لَبَّيْكَ لَا شَرِيكَ لَكَ لَبَّيْكَ، إِنَّ الْحَمْدَ وَالنِّعْمَةَ لَكَ وَالْمُلْكَ، لَا شَرِيكَ لَكَ",
            virtue = "تلبية المحرم بالحج أو العمرة؛ ما يُهلّ مهلٌّ ولا يكبّر مكبّر إلا بُشِّر بالجنة. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1166,
            category = AzkarCatalogMeta.CATEGORY_HAJJ,
            chapter = CHAPTER_TALBIYAH
        ),
        DhikrItem(
            id = 1167,
            arabicText = "بِسْمِ اللَّهِ، وَاللَّهُ أَكْبَرُ",
            virtue = "طاف النبي ﷺ بالبيت كلما أتى الحجر الأسود أشار إليه وكبّر، وثبتت البسملة مع التكبير عن ابن عمر رضي الله عنهما. (رواه البخاري، والبسملة عند البيهقي بإسناد صحيح).",
            targetCount = 1,
            orderIndex = 1167,
            category = AzkarCatalogMeta.CATEGORY_HAJJ,
            chapter = CHAPTER_BLACK_STONE
        ),
        DhikrItem(
            id = 1168,
            arabicText = "﴿رَبَّنَا آتِنَا فِي الدُّنْيَا حَسَنَةً وَفِي الْآخِرَةِ حَسَنَةً وَقِنَا عَذَابَ النَّارِ﴾",
            virtue = "كان النبي ﷺ يقولها بين الركن اليماني والحجر الأسود في كل شوط من الطواف. (رواه أبو داود وأحمد وحسنه الألباني).",
            targetCount = 1,
            orderIndex = 1168,
            category = AzkarCatalogMeta.CATEGORY_HAJJ,
            chapter = CHAPTER_TAWAF_CORNERS
        ),
        DhikrItem(
            id = 1169,
            arabicText = "﴿إِنَّ الصَّفَا وَالْمَرْوَةَ مِنْ شَعَائِرِ اللَّهِ﴾ أَبْدَأُ بِمَا بَدَأَ اللَّهُ بِهِ، لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ، لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ، أَنْجَزَ وَعْدَهُ، وَنَصَرَ عَبْدَهُ، وَهَزَمَ الْأَحْزَابَ وَحْدَهُ",
            virtue = "يقرأ الآية عند بدء الصفا، ثم يرقى الصفا والمروة مستقبل القبلة فيكبّر ثلاثاً ويقول الذكر ثلاث مرات ويدعو بينهن. (رواه مسلم).",
            targetCount = 3,
            orderIndex = 1169,
            category = AzkarCatalogMeta.CATEGORY_HAJJ,
            chapter = CHAPTER_SAFA_MARWAH
        ),
        DhikrItem(
            id = 1170,
            arabicText = "لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ",
            virtue = "قال النبي ﷺ: «خير الدعاء دعاء يوم عرفة، وخير ما قلت أنا والنبيون من قبلي: لا إله إلا الله وحده لا شريك له...». (رواه الترمذي وحسنه الألباني).",
            targetCount = 1,
            orderIndex = 1170,
            category = AzkarCatalogMeta.CATEGORY_HAJJ,
            chapter = CHAPTER_ARAFAH
        ),
        DhikrItem(
            id = 1171,
            arabicText = "اللَّهُ أَكْبَرُ",
            virtue = "يكبّر مع كل حصاة عند رمي الجمار، ويقف بعد الجمرة الأولى والثانية يدعو مستقبلاً القبلة. (رواه البخاري).",
            targetCount = 7,
            orderIndex = 1171,
            category = AzkarCatalogMeta.CATEGORY_HAJJ,
            chapter = CHAPTER_JAMARAT
        )
    )
}
