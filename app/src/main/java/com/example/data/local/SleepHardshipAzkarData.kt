package com.example.data.local

import com.example.data.model.DhikrItem

object SleepHardshipAzkarData {

    // ==========================
    // 4) فئة النوم والاستيقاظ (sleep)
    // ==========================
    const val CHAPTER_SLEEP = "أذكار النوم"
    const val CHAPTER_TURNING_AT_NIGHT = "الدعاء إذا تقلب ليلاً"
    const val CHAPTER_FRIGHT_IN_SLEEP = "دعاء الفزع في النوم ومن بُلي بالوحشة"
    const val CHAPTER_BAD_DREAM = "ما يفعل من رأى الرؤيا أو الحلم"
    const val CHAPTER_WAKING_UP = "أذكار الاستيقاظ من النوم"

    val SLEEP_AZKAR: List<DhikrItem> = listOf(
        DhikrItem(
            id = 1122,
            arabicText = "بِاسْمِكَ رَبِّي وَضَعْتُ جَنْبِي، وَبِكَ أَرْفَعُهُ، فَإِنْ أَمْسَكْتَ نَفْسِي فَارْحَمْهَا، وَإِنْ أَرْسَلْتَهَا فَاحْفَظْهَا بِمَا تَحْفَظُ بِهِ عِبَادَكَ الصَّالِحِينَ",
            virtue = "يُقال عند النوم بعد نفض الفراش بطرف الإزار ثلاثاً. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1122,
            category = AzkarCatalogMeta.CATEGORY_SLEEP,
            chapter = CHAPTER_SLEEP
        ),
        DhikrItem(
            id = 1123,
            arabicText = "اللَّهُمَّ إِنَّكَ خَلَقْتَ نَفْسِي وَأَنْتَ تَوَفَّاهَا، لَكَ مَمَاتُهَا وَمَحْيَاهَا، إِنْ أَحْيَيْتَهَا فَاحْفَظْهَا، وَإِنْ أَمَتَّهَا فَاغْفِرْ لَهَا، اللَّهُمَّ إِنِّي أَسْأَلُكَ الْعَافِيَةَ",
            virtue = "تفويض أمر النفس لله عند النوم وسؤال الحفظ والمغفرة والعافية. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1123,
            category = AzkarCatalogMeta.CATEGORY_SLEEP,
            chapter = CHAPTER_SLEEP
        ),
        DhikrItem(
            id = 1124,
            arabicText = "اللَّهُمَّ قِنِي عَذَابَكَ يَوْمَ تَبْعَثُ عِبَادَكَ",
            virtue = "كان النبي ﷺ إذا أراد أن يرقد وضع يده اليمنى تحت خده وقالها ثلاث مرات. (رواه أبو داود والترمذي وصححه الألباني).",
            targetCount = 3,
            orderIndex = 1124,
            category = AzkarCatalogMeta.CATEGORY_SLEEP,
            chapter = CHAPTER_SLEEP
        ),
        DhikrItem(
            id = 1125,
            arabicText = "بِاسْمِكَ اللَّهُمَّ أَمُوتُ وَأَحْيَا",
            virtue = "كان النبي ﷺ إذا أخذ مضجعه من الليل وضع يده تحت خده ثم قالها. (رواه البخاري).",
            targetCount = 1,
            orderIndex = 1125,
            category = AzkarCatalogMeta.CATEGORY_SLEEP,
            chapter = CHAPTER_SLEEP
        ),
        DhikrItem(
            id = 1126,
            arabicText = "سُبْحَانَ اللَّهِ (ثلاثاً وثلاثين)، وَالْحَمْدُ لِلَّهِ (ثلاثاً وثلاثين)، وَاللَّهُ أَكْبَرُ (أربعاً وثلاثين)",
            virtue = "تسبيح النوم المأثور الذي علّمه النبي ﷺ لفاطمة رضي الله عنها؛ وهو خير للمؤمن من خادم. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1126,
            category = AzkarCatalogMeta.CATEGORY_SLEEP,
            chapter = CHAPTER_SLEEP
        ),
        DhikrItem(
            id = 1127,
            arabicText = "اللَّهُمَّ رَبَّ السَّمَاوَاتِ السَّبْعِ وَرَبَّ الْعَرْشِ الْعَظِيمِ، رَبَّنَا وَرَبَّ كُلِّ شَيْءٍ، فَالِقَ الْحَبِّ وَالنَّوَى، وَمُنْزِلَ التَّوْرَاةِ وَالْإِنْجِيلِ وَالْفُرْقَانِ، أَعُوذُ بِكَ مِنْ شَرِّ كُلِّ شَيْءٍ أَنْتَ آخِذٌ بِنَاصِيَتِهِ، اللَّهُمَّ أَنْتَ الْأَوَّلُ فَلَيْسَ قَبْلَكَ شَيْءٌ، وَأَنْتَ الْآخِرُ فَلَيْسَ بَعْدَكَ شَيْءٌ، وَأَنْتَ الظَّاهِرُ فَلَيْسَ فَوْقَكَ شَيْءٌ، وَأَنْتَ الْبَاطِنُ فَلَيْسَ دُونَكَ شَيْءٌ، اقْضِ عَنَّا الدَّيْنَ وَأَغْنِنَا مِنَ الْفَقْرِ",
            virtue = "أمر النبي ﷺ بقوله عند أخذ المضجع للحفظ من الشرور وقضاء الدَّين والغنى من الفقر. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1127,
            category = AzkarCatalogMeta.CATEGORY_SLEEP,
            chapter = CHAPTER_SLEEP
        ),
        DhikrItem(
            id = 1128,
            arabicText = "الْحَمْدُ لِلَّهِ الَّذِي أَطْعَمَنَا وَسَقَانَا، وَكَفَانَا، وَآوَانَا، فَكَمْ مِمَّنْ لَا كَافِيَ لَهُ وَلَا مُؤْوِيَ",
            virtue = "كان النبي ﷺ إذا أوى إلى فراشه حمد الله على نعم الكفاية والإيواء. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1128,
            category = AzkarCatalogMeta.CATEGORY_SLEEP,
            chapter = CHAPTER_SLEEP
        ),
        DhikrItem(
            id = 1129,
            arabicText = "اللَّهُمَّ أَسْلَمْتُ نَفْسِي إِلَيْكَ، وَفَوَّضْتُ أَمْرِي إِلَيْكَ، وَوَجَّهْتُ وَجْهِي إِلَيْكَ، وَأَلْجَأْتُ ظَهْرِي إِلَيْكَ، رَغْبَةً وَرَهْبَةً إِلَيْكَ، لَا مَلْجَأَ وَلَا مَنْجَا مِنْكَ إِلَّا إِلَيْكَ، آمَنْتُ بِكِتَابِكَ الَّذِي أَنْزَلْتَ، وَبِنَبِيِّكَ الَّذِي أَرْسَلْتَ",
            virtue = "يُقال على طهارة واضطجاع على الشق الأيمن؛ فإن مات من ليلته مات على الفطرة. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1129,
            category = AzkarCatalogMeta.CATEGORY_SLEEP,
            chapter = CHAPTER_SLEEP
        ),
        DhikrItem(
            id = 1130,
            arabicText = "﴿آمَنَ الرَّسُولُ بِمَا أُنْزِلَ إِلَيْهِ مِنْ رَبِّهِ وَالْمُؤْمِنُونَ كُلٌّ آمَنَ بِاللَّهِ وَمَلَائِكَتِهِ وَكُتُبِهِ وَرُسُلِهِ لَا نُفَرِّقُ بَيْنَ أَحَدٍ مِنْ رُسُلِهِ وَقَالُوا سَمِعْنَا وَأَطَعْنَا غُفْرَانَكَ رَبَّنَا وَإِلَيْكَ الْمَصِيرُ ۞ لَا يُكَلِّفُ اللَّهُ نَفْسًا إِلَّا وُسْعَهَا لَهَا مَا كَسَبَتْ وَعَلَيْهَا مَا اكْتَسَبَتْ رَبَّنَا لَا تُؤَاخِذْنَا إِنْ نَسِينَا أَوْ أَخْطَأْنَا رَبَّنَا وَلَا تَحْمِلْ عَلَيْنَا إِصْرًا كَمَا حَمَلْتَهُ عَلَى الَّذِينَ مِنْ قَبْلِنَا رَبَّنَا وَلَا تُحَمِّلْنَا مَا لَا طَاقَةَ لَنَا بِهِ وَاعْفُ عَنَّا وَاغْفِرْ لَنَا وَارْحَمْنَا أَنْتَ مَوْلَانَا فَانْصُرْنَا عَلَى الْقَوْمِ الْكَافِرِينَ﴾",
            virtue = "من قرأ بالآيتين من آخر سورة البقرة في ليلة كفتاه. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1130,
            category = AzkarCatalogMeta.CATEGORY_SLEEP,
            chapter = CHAPTER_SLEEP
        ),
        DhikrItem(
            id = 1131,
            arabicText = "لَا إِلَهَ إِلَّا اللَّهُ الْوَاحِدُ الْقَهَّارُ، رَبُّ السَّمَاوَاتِ وَالْأَرْضِ وَمَا بَيْنَهُمَا الْعَزِيزُ الْغَفَّارُ",
            virtue = "كان النبي ﷺ يقولها إذا تضوّر (تقلّب) من الليل. (رواه النسائي والحاكم وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1131,
            category = AzkarCatalogMeta.CATEGORY_SLEEP,
            chapter = CHAPTER_TURNING_AT_NIGHT
        ),
        DhikrItem(
            id = 1132,
            arabicText = "أَعُوذُ بِكَلِمَاتِ اللَّهِ التَّامَّاتِ مِنْ غَضَبِهِ وَعِقَابِهِ، وَشَرِّ عِبَادِهِ، وَمِنْ هَمَزَاتِ الشَّيَاطِينِ وَأَنْ يَحْضُرُونِ",
            virtue = "علّمه النبي ﷺ لأصحابه ليُقال عند الفزع في النوم والوحشة. (رواه أبو داود والترمذي وحسنه الألباني).",
            targetCount = 1,
            orderIndex = 1132,
            category = AzkarCatalogMeta.CATEGORY_SLEEP,
            chapter = CHAPTER_FRIGHT_IN_SLEEP
        ),
        DhikrItem(
            id = 1133,
            arabicText = "أَعُوذُ بِاللَّهِ مِنَ الشَّيْطَانِ وَمِنْ شَرِّ مَا رَأَيْتُ",
            virtue = "من رأى ما يكره في منامه فليتفل عن يساره ثلاثاً وليستعذ بالله من الشيطان ومن شر ما رأى ثلاثاً ولا يحدّث بها أحداً، وليتحول عن جنبه؛ فإنها لا تضره. (رواه مسلم).",
            targetCount = 3,
            orderIndex = 1133,
            category = AzkarCatalogMeta.CATEGORY_SLEEP,
            chapter = CHAPTER_BAD_DREAM
        ),
        DhikrItem(
            id = 1134,
            arabicText = "الْحَمْدُ لِلَّهِ الَّذِي أَحْيَانَا بَعْدَ مَا أَمَاتَنَا وَإِلَيْهِ النُّشُورُ",
            virtue = "كان النبي ﷺ يقولها إذا استيقظ من منامه شكراً لله على نعمة البعث والحياة. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1134,
            category = AzkarCatalogMeta.CATEGORY_SLEEP,
            chapter = CHAPTER_WAKING_UP
        ),
        DhikrItem(
            id = 1135,
            arabicText = "لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ، سُبْحَانَ اللَّهِ، وَالْحَمْدُ لِلَّهِ، وَلَا إِلَهَ إِلَّا اللَّهُ، وَاللَّهُ أَكْبَرُ، وَلَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ الْعَلِيِّ الْعَظِيمِ، رَبِّ اغْفِرْ لِي",
            virtue = "من تعارّ (استيقظ) من الليل فقالها ثم دعا استُجيب له، فإن توضأ وصلى قُبلت صلاته. (رواه البخاري).",
            targetCount = 1,
            orderIndex = 1135,
            category = AzkarCatalogMeta.CATEGORY_SLEEP,
            chapter = CHAPTER_WAKING_UP
        ),
        DhikrItem(
            id = 1136,
            arabicText = "الْحَمْدُ لِلَّهِ الَّذِي عَافَانِي فِي جَسَدِي، وَرَدَّ عَلَيَّ رُوحِي، وَأَذِنَ لِي بِذِكْرِهِ",
            virtue = "يُقال عند الاستيقاظ شكراً لله على العافية ورد الروح والتوفيق للذكر. (رواه الترمذي وحسنه الألباني).",
            targetCount = 1,
            orderIndex = 1136,
            category = AzkarCatalogMeta.CATEGORY_SLEEP,
            chapter = CHAPTER_WAKING_UP
        )
    )

    // ==========================
    // 5) فئة الأوقات الصعبة (hardship)
    // ==========================
    const val CHAPTER_WORRY_SADNESS = "دعاء الهم والحزن"
    const val CHAPTER_DISTRESS = "دعاء الكرب"
    const val CHAPTER_DIFFICULT_AFFAIR = "دعاء من استصعب عليه أمر"
    const val CHAPTER_COMMITTING_SIN = "ما يقول من أذنب ذنباً"
    const val CHAPTER_FEAR = "دعاء الخوف والشدائد"
    const val CHAPTER_DEBT = "دعاء قضاء الدَّين"

    val HARDSHIP_AZKAR: List<DhikrItem> = listOf(
        DhikrItem(
            id = 1137,
            arabicText = "اللَّهُمَّ إِنِّي عَبْدُكَ، ابْنُ عَبْدِكَ، ابْنُ أَمَتِكَ، نَاصِيَتِي بِيَدِكَ، مَاضٍ فِيَّ حُكْمُكَ، عَدْلٌ فِيَّ قَضَاؤُكَ، أَسْأَلُكَ بِكُلِّ اسْمٍ هُوَ لَكَ، سَمَّيْتَ بِهِ نَفْسَكَ، أَوْ عَلَّمْتَهُ أَحَدًا مِنْ خَلْقِكَ، أَوْ أَنْزَلْتَهُ فِي كِتَابِكَ، أَوْ اسْتَأْثَرْتَ بِهِ فِي عِلْمِ الْغَيْبِ عِنْدَكَ، أَنْ تَجْعَلَ الْقُرْآنَ رَبِيعَ قَلْبِي، وَنُورَ صَدْرِي، وَجَلَاءَ حُزْنِي، وَذَهَابَ هَمِّي",
            virtue = "ما أصاب أحداً قط همٌّ ولا حزنٌ فقال هذا الدعاء إلا أذهب الله همّه وحزنه وأبدله مكانه فرجاً. (رواه أحمد وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1137,
            category = AzkarCatalogMeta.CATEGORY_HARDSHIP,
            chapter = CHAPTER_WORRY_SADNESS
        ),
        DhikrItem(
            id = 1138,
            arabicText = "اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنَ الْهَمِّ وَالْحَزَنِ، وَالْعَجْزِ وَالْكَسَلِ، وَالْبُخْلِ وَالْجُبْنِ، وَضَلَعِ الدَّيْنِ وَغَلَبَةِ الرِّجَالِ",
            virtue = "كان النبي ﷺ يُكثر من هذا الدعاء استعاذةً من الهم والحزن وثِقل الدَّين وقهر الرجال. (رواه البخاري).",
            targetCount = 1,
            orderIndex = 1138,
            category = AzkarCatalogMeta.CATEGORY_HARDSHIP,
            chapter = CHAPTER_WORRY_SADNESS
        ),
        DhikrItem(
            id = 1139,
            arabicText = "لَا إِلَهَ إِلَّا اللَّهُ الْعَظِيمُ الْحَلِيمُ، لَا إِلَهَ إِلَّا اللَّهُ رَبُّ الْعَرْشِ الْعَظِيمِ، لَا إِلَهَ إِلَّا اللَّهُ رَبُّ السَّمَاوَاتِ وَرَبُّ الْأَرْضِ وَرَبُّ الْعَرْشِ الْكَرِيمِ",
            virtue = "كان النبي ﷺ يدعو بها عند الكرب. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1139,
            category = AzkarCatalogMeta.CATEGORY_HARDSHIP,
            chapter = CHAPTER_DISTRESS
        ),
        DhikrItem(
            id = 1140,
            arabicText = "اللَّهُمَّ رَحْمَتَكَ أَرْجُو فَلَا تَكِلْنِي إِلَى نَفْسِي طَرْفَةَ عَيْنٍ، وَأَصْلِحْ لِي شَأْنِي كُلَّهُ، لَا إِلَهَ إِلَّا أَنْتَ",
            virtue = "دعوات المكروب التي أرشد إليها النبي ﷺ. (رواه أبو داود وأحمد وحسنه الألباني).",
            targetCount = 1,
            orderIndex = 1140,
            category = AzkarCatalogMeta.CATEGORY_HARDSHIP,
            chapter = CHAPTER_DISTRESS
        ),
        DhikrItem(
            id = 1141,
            arabicText = "اللَّهُ اللَّهُ رَبِّي لَا أُشْرِكُ بِهِ شَيْئًا",
            virtue = "علّمه النبي ﷺ لأسماء بنت عميس رضي الله عنها لتقوله عند الكرب. (رواه أبو داود وابن ماجه وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1141,
            category = AzkarCatalogMeta.CATEGORY_HARDSHIP,
            chapter = CHAPTER_DISTRESS
        ),
        DhikrItem(
            id = 1142,
            arabicText = "اللَّهُمَّ لَا سَهْلَ إِلَّا مَا جَعَلْتَهُ سَهْلًا، وَأَنْتَ تَجْعَلُ الْحَزْنَ إِذَا شِئْتَ سَهْلًا",
            virtue = "دعاء التيسير إذا تعسّر على المسلم أمر؛ فيجعل الله الصعب سهلاً بقدرته. (رواه ابن حبان وصححه الألباني في السلسلة الصحيحة).",
            targetCount = 1,
            orderIndex = 1142,
            category = AzkarCatalogMeta.CATEGORY_HARDSHIP,
            chapter = CHAPTER_DIFFICULT_AFFAIR
        ),
        DhikrItem(
            id = 1143,
            arabicText = "أَسْتَغْفِرُ اللَّهَ الْعَظِيمَ الَّذِي لَا إِلَهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ وَأَتُوبُ إِلَيْهِ",
            virtue = "من قالها غُفر له وإن كان فرّ من الزحف؛ وما من عبد يذنب ذنباً فيتوضأ ويصلي ركعتين ثم يستغفر الله إلا غفر له. (رواه أبو داود والترمذي وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1143,
            category = AzkarCatalogMeta.CATEGORY_HARDSHIP,
            chapter = CHAPTER_COMMITTING_SIN
        ),
        DhikrItem(
            id = 1144,
            arabicText = "رَبِّ اغْفِرْ لِي وَتُبْ عَلَيَّ إِنَّكَ أَنْتَ التَّوَّابُ الرَّحِيمُ",
            virtue = "كان يُعدّ للنبي ﷺ في المجلس الواحد مائة مرة من هذا الاستغفار والتوبة. (رواه أبو داود والترمذي وصححه الألباني).",
            targetCount = 100,
            orderIndex = 1144,
            category = AzkarCatalogMeta.CATEGORY_HARDSHIP,
            chapter = CHAPTER_COMMITTING_SIN
        ),
        DhikrItem(
            id = 1145,
            arabicText = "اللَّهُمَّ إِنِّي أَعُوذُ بِكَ أَنْ أُشْرِكَ بِكَ وَأَنَا أَعْلَمُ، وَأَسْتَغْفِرُكَ لِمَا لَا أَعْلَمُ",
            virtue = "دعاء الخوف من الشرك الجلي والخفي. (رواه أحمد وصححه الألباني في صحيح الجامع).",
            targetCount = 1,
            orderIndex = 1145,
            category = AzkarCatalogMeta.CATEGORY_HARDSHIP,
            chapter = CHAPTER_FEAR
        ),
        DhikrItem(
            id = 1146,
            arabicText = "اللَّهُمَّ إِنَّا نَجْعَلُكَ فِي نُحُورِهِمْ، وَنَعُوذُ بِكَ مِنْ شُرُورِهِمْ",
            virtue = "كان النبي ﷺ إذا خاف قوماً قال هذا الدعاء طلباً لكفاية الله ودفع شرهم. (رواه أبو داود والنسائي وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1146,
            category = AzkarCatalogMeta.CATEGORY_HARDSHIP,
            chapter = CHAPTER_FEAR
        ),
        DhikrItem(
            id = 1147,
            arabicText = "اللَّهُمَّ أَنْتَ عَضُدِي، وَأَنْتَ نَصِيرِي، بِكَ أَحُولُ، وَبِكَ أَصُولُ، وَبِكَ أُقَاتِلُ",
            virtue = "دعاء الاستنصار بالله والتوكل عليه عند الشدائد والمخاوف. (رواه أبو داود والترمذي وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1147,
            category = AzkarCatalogMeta.CATEGORY_HARDSHIP,
            chapter = CHAPTER_FEAR
        ),
        DhikrItem(
            id = 1148,
            arabicText = "اللَّهُمَّ مُنْزِلَ الْكِتَابِ، سَرِيعَ الْحِسَابِ، اهْزِمِ الْأَحْزَابَ، اللَّهُمَّ اهْزِمْهُمْ وَزَلْزِلْهُمْ",
            virtue = "دعا به النبي ﷺ في الشدائد وعند لقاء الأعداء. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1148,
            category = AzkarCatalogMeta.CATEGORY_HARDSHIP,
            chapter = CHAPTER_FEAR
        ),
        DhikrItem(
            id = 1149,
            arabicText = "اللَّهُمَّ اكْفِنِي بِحَلَالِكَ عَنْ حَرَامِكَ، وَأَغْنِنِي بِفَضْلِكَ عَمَّنْ سِوَاكَ",
            virtue = "علّمه النبي ﷺ لعلي رضي الله عنه وقال: «لو كان عليك مثل جبل صِيرٍ دَيناً أدّاه الله عنك». (رواه الترمذي وحسنه الألباني).",
            targetCount = 1,
            orderIndex = 1149,
            category = AzkarCatalogMeta.CATEGORY_HARDSHIP,
            chapter = CHAPTER_DEBT
        )
    )
}
