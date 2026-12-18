package com.example.data.local

import com.example.data.model.DhikrItem

object StudyFamilySocialAzkarData {

    // ==========================
    // 9) فئة الدراسة والامتحانات (study)
    // ==========================
    const val CHAPTER_SEEKING_KNOWLEDGE = "أدعية طلب العلم والفهم"

    val STUDY_AZKAR: List<DhikrItem> = listOf(
        DhikrItem(
            id = 1172,
            arabicText = "﴿رَبِّ زِدْنِي عِلْمًا﴾",
            virtue = "دعاءٌ قرآني أمر الله نبيه ﷺ به طلباً للزيادة في العلم النافع. (سورة طه: آية ١١٤).",
            targetCount = 1,
            orderIndex = 1172,
            category = AzkarCatalogMeta.CATEGORY_STUDY,
            chapter = CHAPTER_SEEKING_KNOWLEDGE
        ),
        DhikrItem(
            id = 1173,
            arabicText = "﴿رَبِّ اشْرَحْ لِي صَدْرِي ۞ وَيَسِّرْ لِي أَمْرِي ۞ وَاحْلُلْ عُقْدَةً مِنْ لِسَانِي ۞ يَفْقَهُوا قَوْلِي﴾",
            virtue = "دعاء نبي الله موسى عليه السلام في انشراح الصدر وتيسير الأمر وفصاحة البيان. (سورة طه: الآيات ٢٥-٢٨).",
            targetCount = 1,
            orderIndex = 1173,
            category = AzkarCatalogMeta.CATEGORY_STUDY,
            chapter = CHAPTER_SEEKING_KNOWLEDGE
        ),
        DhikrItem(
            id = 1174,
            arabicText = "اللَّهُمَّ انْفَعْنِي بِمَا عَلَّمْتَنِي، وَعَلِّمْنِي مَا يَنْفَعُنِي، وَزِدْنِي عِلْمًا",
            virtue = "كان النبي ﷺ يدعو بهذا الدعاء طلباً للعلم النافع والانتفاع به. (رواه الترمذي وابن ماجه وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1174,
            category = AzkarCatalogMeta.CATEGORY_STUDY,
            chapter = CHAPTER_SEEKING_KNOWLEDGE
        )
    )

    // ==========================
    // 10) فئة الزواج والأسرة (family)
    // ==========================
    const val CHAPTER_CONGRATULATE_GROOM = "دعاء المتزوج وتهنئته"
    const val CHAPTER_MARRIAGE_NIGHT = "دعاء المتزوج لنفسه"
    const val CHAPTER_BEFORE_INTIMACY = "الدعاء قبل إتيان الزوجة"
    const val CHAPTER_PROTECTING_CHILDREN = "تعويذ الأولاد"
    const val CHAPTER_FAMILY_PRAYERS = "أدعية صلاح الأسرة والذرية"

    val FAMILY_AZKAR: List<DhikrItem> = listOf(
        DhikrItem(
            id = 1175,
            arabicText = "بَارَكَ اللَّهُ لَكَ، وَبَارَكَ عَلَيْكَ، وَجَمَعَ بَيْنَكُمَا فِي خَيْرٍ",
            virtue = "كان النبي ﷺ يبارك للمتزوج ويدعو له بهذا الدعاء. (رواه أبو داود والترمذي وابن ماجه وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1175,
            category = AzkarCatalogMeta.CATEGORY_FAMILY,
            chapter = CHAPTER_CONGRATULATE_GROOM
        ),
        DhikrItem(
            id = 1176,
            arabicText = "اللَّهُمَّ إِنِّي أَسْأَلُكَ خَيْرَهَا وَخَيْرَ مَا جَبَلْتَهَا عَلَيْهِ، وَأَعُوذُ بِكَ مِنْ شَرِّهَا وَشَرِّ مَا جَبَلْتَهَا عَلَيْهِ",
            virtue = "إذا تزوج أحدكم امرأة فليأخذ بناصيتها وليدعُ بالبركة وليقل هذا الدعاء. (رواه أبو داود وابن ماجه وحسنه الألباني).",
            targetCount = 1,
            orderIndex = 1176,
            category = AzkarCatalogMeta.CATEGORY_FAMILY,
            chapter = CHAPTER_MARRIAGE_NIGHT
        ),
        DhikrItem(
            id = 1177,
            arabicText = "بِسْمِ اللَّهِ، اللَّهُمَّ جَنِّبْنَا الشَّيْطَانَ، وَجَنِّبِ الشَّيْطَانَ مَا رَزَقْتَنَا",
            virtue = "لو أن أحدهم إذا أتى أهله قالها، فإن يُقدَّر بينهما ولد في ذلك لم يضرّه الشيطان أبداً. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1177,
            category = AzkarCatalogMeta.CATEGORY_FAMILY,
            chapter = CHAPTER_BEFORE_INTIMACY
        ),
        DhikrItem(
            id = 1178,
            arabicText = "أُعِيذُكُمَا بِكَلِمَاتِ اللَّهِ التَّامَّةِ مِنْ كُلِّ شَيْطَانٍ وَهَامَّةٍ، وَمِنْ كُلِّ عَيْنٍ لَامَّةٍ",
            virtue = "كان النبي ﷺ يعوّذ الحسن والحسين رضي الله عنهما بهاتين الكلمتين كما كان إبراهيم يعوّذ بهما إسماعيل وإسحاق. (رواه البخاري).",
            targetCount = 1,
            orderIndex = 1178,
            category = AzkarCatalogMeta.CATEGORY_FAMILY,
            chapter = CHAPTER_PROTECTING_CHILDREN
        ),
        DhikrItem(
            id = 1179,
            arabicText = "﴿رَبَّنَا هَبْ لَنَا مِنْ أَزْوَاجِنَا وَذُرِّيَّاتِنَا قُرَّةَ أَعْيُنٍ وَاجْعَلْنَا لِلْمُتَّقِينَ إِمَامًا﴾",
            virtue = "دعاء عباد الرحمن لصلاح الأزواج والذرية. (سورة الفرقان: آية ٧٤).",
            targetCount = 1,
            orderIndex = 1179,
            category = AzkarCatalogMeta.CATEGORY_FAMILY,
            chapter = CHAPTER_FAMILY_PRAYERS
        ),
        DhikrItem(
            id = 1180,
            arabicText = "﴿رَبِّ اجْعَلْنِي مُقِيمَ الصَّلَاةِ وَمِنْ ذُرِّيَّتِي رَبَّنَا وَتَقَبَّلْ دُعَاءِ ۞ رَبَّنَا اغْفِرْ لِي وَلِوَالِدَيَّ وَلِلْمُؤْمِنِينَ يَوْمَ يَقُومُ الْحِسَابُ﴾",
            virtue = "دعاء إبراهيم عليه السلام بصلاح الذرية وإقامة الصلاة ومغفرة الوالدين. (سورة إبراهيم: الآيتان ٤٠-٤١).",
            targetCount = 1,
            orderIndex = 1180,
            category = AzkarCatalogMeta.CATEGORY_FAMILY,
            chapter = CHAPTER_FAMILY_PRAYERS
        )
    )

    // ==========================
    // 11) فئة المعاملات والمجالس (social)
    // ==========================
    const val CHAPTER_KAFFARAT_MAJLIS = "كفارة المجلس"
    const val CHAPTER_LOVE_FOR_ALLAH = "الدعاء لمن قال إني أحبك في الله"
    const val CHAPTER_WHO_DOES_GOOD = "الدعاء لمن صنع إليك معروفاً"
    const val CHAPTER_WHO_BLESSES_YOU = "الدعاء لمن بارك لك أو دعا لك"
    const val CHAPTER_REPAYING_DEBT = "الدعاء لمن أقرض عند القضاء"
    const val CHAPTER_SNEEZING = "الذكر عند العطاس وتشميته"
    const val CHAPTER_SEEING_AFFLICTED = "دعاء رؤية المبتلى"
    const val CHAPTER_WHEN_PRAISED = "ما يقول إذا مُدح"
    const val CHAPTER_BLESSING_ON_ADMIRATION = "التبريك لمن رأى ما يعجبه"
    const val CHAPTER_GREETING_SALAM = "إفشاء السلام"

    val SOCIAL_AZKAR: List<DhikrItem> = listOf(
        DhikrItem(
            id = 1181,
            arabicText = "سُبْحَانَكَ اللَّهُمَّ وَبِحَمْدِكَ، أَشْهَدُ أَنْ لَا إِلَهَ إِلَّا أَنْتَ، أَسْتَغْفِرُكَ وَأَتُوبُ إِلَيْكَ",
            virtue = "من جلس في مجلس فكثر فيه لغطه ثم قالها قبل أن يقوم من مجلسه غُفر له ما كان في مجلسه ذلك. (رواه الترمذي وأبو داود والنسائي وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1181,
            category = AzkarCatalogMeta.CATEGORY_SOCIAL,
            chapter = CHAPTER_KAFFARAT_MAJLIS
        ),
        DhikrItem(
            id = 1182,
            arabicText = "أَحَبَّكَ الَّذِي أَحْبَبْتَنِي لَهُ",
            virtue = "يُرد به على من قال لك: إني أحبك في الله. (رواه أبو داود وحسنه الألباني).",
            targetCount = 1,
            orderIndex = 1182,
            category = AzkarCatalogMeta.CATEGORY_SOCIAL,
            chapter = CHAPTER_LOVE_FOR_ALLAH
        ),
        DhikrItem(
            id = 1183,
            arabicText = "جَزَاكَ اللَّهُ خَيْرًا",
            virtue = "من صُنع إليه معروف فقال لفاعله: جزاك الله خيراً فقد أبلغ في الثناء. (رواه الترمذي وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1183,
            category = AzkarCatalogMeta.CATEGORY_SOCIAL,
            chapter = CHAPTER_WHO_DOES_GOOD
        ),
        DhikrItem(
            id = 1184,
            arabicText = "وَفِيكَ بَارَكَ اللَّهُ",
            virtue = "الرد المشروع لمن دعا لك بالبركة. (رواه النسائي في عمل اليوم والليلة وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1184,
            category = AzkarCatalogMeta.CATEGORY_SOCIAL,
            chapter = CHAPTER_WHO_BLESSES_YOU
        ),
        DhikrItem(
            id = 1185,
            arabicText = "بَارَكَ اللَّهُ لَكَ فِي أَهْلِكَ وَمَالِكَ",
            virtue = "دعا به النبي ﷺ لعبد الرحمن بن عوف رضي الله عنه بالبركة في الأهل والمال. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1185,
            category = AzkarCatalogMeta.CATEGORY_SOCIAL,
            chapter = CHAPTER_WHO_BLESSES_YOU
        ),
        DhikrItem(
            id = 1186,
            arabicText = "بَارَكَ اللَّهُ لَكَ فِي أَهْلِكَ وَمَالِكَ، إِنَّمَا جَزَاءُ السَّلَفِ الْحَمْدُ وَالْأَدَاءُ",
            virtue = "يُقال للمُقرض عند رد الدَّين وفاءً وشُكراً له. (رواه النسائي وابن ماجه وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1186,
            category = AzkarCatalogMeta.CATEGORY_SOCIAL,
            chapter = CHAPTER_REPAYING_DEBT
        ),
        DhikrItem(
            id = 1187,
            arabicText = "الْحَمْدُ لِلَّهِ عَلَى كُلِّ حَالٍ",
            virtue = "يقوله العاطس حمداً لله عند عطاسه. (أصل الحمد في البخاري، ولفظ «على كل حال» عند الترمذي وأبي داود وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1187,
            category = AzkarCatalogMeta.CATEGORY_SOCIAL,
            chapter = CHAPTER_SNEEZING
        ),
        DhikrItem(
            id = 1188,
            arabicText = "يَرْحَمُكَ اللَّهُ",
            virtue = "يقوله من سمع العاطس يحمد الله؛ تشميتاً له وحقاً للمسلم على أخيه. (رواه البخاري).",
            targetCount = 1,
            orderIndex = 1188,
            category = AzkarCatalogMeta.CATEGORY_SOCIAL,
            chapter = CHAPTER_SNEEZING
        ),
        DhikrItem(
            id = 1189,
            arabicText = "يَهْدِيكُمُ اللَّهُ وَيُصْلِحُ بَالَكُمْ",
            virtue = "يرد به العاطس على من شمّته وقال له يرحمك الله. (رواه البخاري).",
            targetCount = 1,
            orderIndex = 1189,
            category = AzkarCatalogMeta.CATEGORY_SOCIAL,
            chapter = CHAPTER_SNEEZING
        ),
        DhikrItem(
            id = 1190,
            arabicText = "الْحَمْدُ لِلَّهِ الَّذِي عَافَانِي مِمَّا ابْتَلَاكَ بِهِ، وَفَضَّلَنِي عَلَى كَثِيرٍ مِمَّنْ خَلَقَ تَفْضِيلًا",
            virtue = "من رأى مبتلى فقالها سراً لم يُصبه ذلك البلاء ما عاش. (رواه الترمذي وابن ماجه وحسنه الألباني).",
            targetCount = 1,
            orderIndex = 1190,
            category = AzkarCatalogMeta.CATEGORY_SOCIAL,
            chapter = CHAPTER_SEEING_AFFLICTED
        ),
        DhikrItem(
            id = 1191,
            arabicText = "اللَّهُمَّ لَا تُؤَاخِذْنِي بِمَا يَقُولُونَ، وَاغْفِرْ لِي مَا لَا يَعْلَمُونَ، وَاجْعَلْنِي خَيْرًا مِمَّا يَظُنُّونَ",
            virtue = "كان أصحاب النبي ﷺ يدعون به إذا مُدحوا تواضعاً لله. (رواه البخاري في الأدب المفرد وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1191,
            category = AzkarCatalogMeta.CATEGORY_SOCIAL,
            chapter = CHAPTER_WHEN_PRAISED
        ),
        DhikrItem(
            id = 1192,
            arabicText = "اللَّهُمَّ بَارِكْ فِيهِ",
            virtue = "إذا رأى أحدكم من نفسه أو ماله أو أخيه ما يعجبه فليدعُ له بالبركة فإن العين حق. (رواه أحمد وابن ماجه والنسائي وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1192,
            category = AzkarCatalogMeta.CATEGORY_SOCIAL,
            chapter = CHAPTER_BLESSING_ON_ADMIRATION
        ),
        DhikrItem(
            id = 1193,
            arabicText = "السَّلَامُ عَلَيْكُمْ وَرَحْمَةُ اللَّهِ وَبَرَكَاتُهُ",
            virtue = "تحية الإسلام الكاملة في المجالس واللقاءات؛ ولكل كلمة عشر حسنات. (رواه أبو داود والترمذي وصححه الألباني).",
            targetCount = 1,
            orderIndex = 1193,
            category = AzkarCatalogMeta.CATEGORY_SOCIAL,
            chapter = CHAPTER_GREETING_SALAM
        )
    )
}
