package com.example.data.local

import com.example.data.model.DhikrItem

object RuqyahAzkarData {

    const val CHAPTER_RUQYAH_QURAN = "الرقية من القرآن الكريم"
    const val CHAPTER_RUQYAH_SUNNAH = "الرقية من السنة النبوية"

    /**
     * معرّفات أذكار وآيات وأدعية صحيحة موجودة مسبقاً في قاعدة البيانات ضمن أبواب أخرى،
     * يُعاد عرضها في فئة الرقية الشرعية دون تكرار صفوفها في جدول azkar.
     */
    val SHARED_QURAN_EXISTING_IDS = listOf(1130) // آخر آيتين من سورة البقرة
    val SHARED_SUNNAH_EXISTING_IDS = listOf(
        1155, // أذهب الباس رب الناس...
        1154, // أعوذ بالله وقدرته من شر ما أجد وأحاذر
        1151, // أسأل الله العظيم رب العرش العظيم أن يشفيك
        1178  // أعيذكما بكلمات الله التامة من كل شيطان وهامة ومن كل عين لامة
    )
    val SHARED_EXISTING_RUQYAH_IDS = SHARED_QURAN_EXISTING_IDS + SHARED_SUNNAH_EXISTING_IDS

    val RUQYAH_AZKAR: List<DhikrItem> = listOf(
        DhikrItem(
            id = 1200,
            arabicText = "﴿بِسْمِ اللَّهِ الرَّحْمَنِ الرَّحِيمِ ۞ الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ ۞ الرَّحْمَنِ الرَّحِيمِ ۞ مَالِكِ يَوْمِ الدِّينِ ۞ إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ ۞ اهْدِنَا الصِّرَاطَ الْمُسْتَقِيمَ ۞ صِرَاطَ الَّذِينَ أَنْعَمْتَ عَلَيْهِمْ غَيْرِ الْمَغْضُوبِ عَلَيْهِمْ وَلَا الضَّالِّينَ﴾",
            virtue = "أعظم سورة في القرآن، وهي السبع المثاني والرقية الشافية، أقرّ النبي ﷺ من رقى بها وقال: «وما يدريك أنها رقية». (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1200,
            category = AzkarCatalogMeta.CATEGORY_RUQYAH,
            chapter = CHAPTER_RUQYAH_QURAN
        ),
        DhikrItem(
            id = 1201,
            arabicText = "﴿اللَّهُ لَا إِلَهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ لَا تَأْخُذُهُ سِنَةٌ وَلَا نَوْمٌ لَهُ مَا فِي السَّمَاوَاتِ وَمَا فِي الْأَرْضِ مَنْ ذَا الَّذِي يَشْفَعُ عِنْدَهُ إِلَّا بِإِذْنِهِ يَعْلَمُ مَا بَيْنَ أَيْدِيهِمْ وَمَا خَلْفَهُمْ وَلَا يُحِيطُونَ بِشَيْءٍ مِنْ عِلْمِهِ إِلَّا بِمَا شَاءَ وَسِعَ كُرْسِيُّهُ السَّمَاوَاتِ وَالْأَرْضَ وَلَا يَئُودُهُ حِفْظُهُمَا وَهُوَ الْعَلِيُّ الْعَظِيمُ﴾",
            virtue = "أعظم آية في كتاب الله، من قرأها لم يزل عليه من الله حافظ ولا يقربه شيطان. (رواه البخاري ومسلم).",
            targetCount = 1,
            orderIndex = 1201,
            category = AzkarCatalogMeta.CATEGORY_RUQYAH,
            chapter = CHAPTER_RUQYAH_QURAN
        ),
        DhikrItem(
            id = 1202,
            arabicText = "﴿قُلْ هُوَ اللَّهُ أَحَدٌ ۞ اللَّهُ الصَّمَدُ ۞ لَمْ يَلِدْ وَلَمْ يُولَدْ ۞ وَلَمْ يَكُنْ لَهُ كُفُوًا أَحَدٌ﴾",
            virtue = "تعدل ثلث القرآن؛ كان النبي ﷺ يجمع كفيه وينفث فيهما ويقرأ بها وبالمعوذتين ويمسح بهما ما استطاع من جسده ثلاث مرات. (رواه البخاري).",
            targetCount = 3,
            orderIndex = 1202,
            category = AzkarCatalogMeta.CATEGORY_RUQYAH,
            chapter = CHAPTER_RUQYAH_QURAN
        ),
        DhikrItem(
            id = 1203,
            arabicText = "﴿قُلْ أَعُوذُ بِرَبِّ الْفَلَقِ ۞ مِنْ شَرِّ مَا خَلَقَ ۞ وَمِنْ شَرِّ غَاسِقٍ إِذَا وَقَبَ ۞ وَمِنْ شَرِّ النَّفَّاثَاتِ فِي الْعُقَدِ ۞ وَمِنْ شَرِّ حَاسِدٍ إِذَا حَسَدَ﴾",
            virtue = "إحدى المعوذتين، ما تعوّذ متعوّذ بمثلهما، يُستحب النفث بهما والمسح على الجسد ثلاث مرات. (رواه البخاري ومسلم).",
            targetCount = 3,
            orderIndex = 1203,
            category = AzkarCatalogMeta.CATEGORY_RUQYAH,
            chapter = CHAPTER_RUQYAH_QURAN
        ),
        DhikrItem(
            id = 1204,
            arabicText = "﴿قُلْ أَعُوذُ بِرَبِّ النَّاسِ ۞ مَلِكِ النَّاسِ ۞ إِلَهِ النَّاسِ ۞ مِنْ شَرِّ الْوَسْوَاسِ الْخَنَّاسِ ۞ الَّذِي يُوَسْوِسُ فِي صُدُورِ النَّاسِ ۞ مِنَ الْجِنَّةِ وَالنَّاسِ﴾",
            virtue = "إحدى المعوذتين، للتحصين من الوسواس وشر الجن والإنس؛ كان النبي ﷺ يعوّذ بهما نفسه. (رواه البخاري ومسلم).",
            targetCount = 3,
            orderIndex = 1204,
            category = AzkarCatalogMeta.CATEGORY_RUQYAH,
            chapter = CHAPTER_RUQYAH_QURAN
        ),
        DhikrItem(
            id = 1205,
            arabicText = "بِسْمِ اللَّهِ أَرْقِيكَ، مِنْ كُلِّ شَيْءٍ يُؤْذِيكَ، مِنْ شَرِّ كُلِّ نَفْسٍ أَوْ عَيْنِ حَاسِدٍ اللَّهُ يَشْفِيكَ، بِسْمِ اللَّهِ أَرْقِيكَ",
            virtue = "رقية جبريل عليه السلام للنبي ﷺ حين اشتكى؛ وهي من أجمع الرقى النبوية الصحيحة. (رواه مسلم).",
            targetCount = 1,
            orderIndex = 1205,
            category = AzkarCatalogMeta.CATEGORY_RUQYAH,
            chapter = CHAPTER_RUQYAH_SUNNAH
        ),
        DhikrItem(
            id = 1206,
            arabicText = "أَعُوذُ بِكَلِمَاتِ اللَّهِ التَّامَّاتِ مِنْ شَرِّ مَا خَلَقَ",
            virtue = "من نزل منزلاً ثم قالها لم يضرّه شيء حتى يرتحل من منزله ذلك، ويُستعاذ بها في الرقية ثلاثاً. (رواه مسلم).",
            targetCount = 3,
            orderIndex = 1206,
            category = AzkarCatalogMeta.CATEGORY_RUQYAH,
            chapter = CHAPTER_RUQYAH_SUNNAH
        )
    )

    /**
     * يبني قائمة عرض فئة الرقية الشرعية بجمع الأذكار الجديدة مع المعرّفات المشتركة الموجودة مسبقاً
     * مرتبة في بابي القرآن الكريم والسنة النبوية، مع الإبقاء على نفس الـ id لكل ذكر لتحديث العداد والمفضلة مباشرة.
     */
    fun buildRuqyahCategoryItems(allAzkar: List<DhikrItem>): List<DhikrItem> {
        val byId = allAzkar.associateBy { it.id }

        val nativeQuran = allAzkar.filter {
            it.category == AzkarCatalogMeta.CATEGORY_RUQYAH && it.chapter == CHAPTER_RUQYAH_QURAN
        }
        val sharedQuran = SHARED_QURAN_EXISTING_IDS.mapNotNull { id ->
            byId[id]?.copy(chapter = CHAPTER_RUQYAH_QURAN)
        }

        val nativeSunnah = allAzkar.filter {
            it.category == AzkarCatalogMeta.CATEGORY_RUQYAH && it.chapter == CHAPTER_RUQYAH_SUNNAH
        }
        val sharedSunnah = SHARED_SUNNAH_EXISTING_IDS.mapNotNull { id ->
            byId[id]?.copy(chapter = CHAPTER_RUQYAH_SUNNAH)
        }

        val otherNative = allAzkar.filter {
            it.category == AzkarCatalogMeta.CATEGORY_RUQYAH &&
                it.chapter != CHAPTER_RUQYAH_QURAN &&
                it.chapter != CHAPTER_RUQYAH_SUNNAH
        }

        return nativeQuran + sharedQuran + nativeSunnah + sharedSunnah + otherNative
    }
}
