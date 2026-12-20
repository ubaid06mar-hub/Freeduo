package com.example.data.content

import com.example.data.model.CosmeticItem
import com.example.data.model.CourseData
import com.example.data.model.CourseDirectoryGroup
import com.example.data.model.CourseDirectoryItem

object CourseCatalog {
    /** Every course contains ONLY genuine, non-repeating unique stages (zero fake padding!). */
    val allCourses: List<CourseData> = buildList {
        // Core 6 handcrafted courses
        add(JapaneseContent.course)
        add(LanguageCoursesContent.spanishCourse)
        add(LanguageCoursesContent.frenchCourse)
        add(NewCoursesContent.mathCourse)
        add(NewCoursesContent.musicCourse)
        add(NewCoursesContent.chessCourse)
        // 10 Tech & Subject Courses
        addAll(ExtraSubjectsBank.courses)
        // World Languages
        addAll(WorldLanguagesBank.courses)
    }

    private val byIdMap: Map<String, CourseData> = allCourses.associateBy { it.id }

    fun byId(id: String): CourseData = byIdMap[id] ?: JapaneseContent.course

    fun totalStageCount(course: CourseData): Int =
        course.sections.sumOf { s -> s.units.sumOf { it.nodes.size } }

    val directoryGroups: List<CourseDirectoryGroup> by lazy {
        val subjects = listOf(
            "math", "music", "chess", "python", "ai_basics", "web_dev", "cybersecurity", "linux_cli",
            "geography", "astronomy", "biology", "history", "logic"
        )
        val popular = listOf("japanese", "spanish", "french", "german", "italian", "portuguese", "korean", "chinese", "arabic", "hindi")
        val asianIds = listOf(
            "cantonese", "urdu", "bengali", "tamil", "telugu", "marathi", "punjabi",
            "vietnamese", "thai", "indonesian", "malay", "tagalog",
            "kazakh", "uzbek", "nepali", "sinhala", "khmer"
        )
        val europeanIds = listOf(
            "russian", "turkish", "dutch", "swedish", "norwegian", "danish", "finnish",
            "polish", "czech", "greek", "ukrainian", "romanian", "hungarian", "irish",
            "icelandic", "catalan", "georgian", "armenian", "basque", "serbian", "croatian",
            "slovak", "estonian", "maltese"
        )
        val worldIds = listOf(
            "swahili", "hebrew", "persian", "welsh", "scottish_gaelic", "latin", "esperanto",
            "amharic", "yoruba", "zulu"
        )

        fun toItems(ids: List<String>) = ids.mapNotNull { byIdMap[it] }.map { c ->
            CourseDirectoryItem(
                label = "${c.name}  •  ${totalStageCount(c)} unique stages",
                flagCode = c.flagCode,
                mappedCourseId = c.id,
                badge = if (c.id == "chess") "CHESS BOTS" else "FREE"
            )
        }

        listOf(
            CourseDirectoryGroup("Popular Languages (${popular.size})", toItems(popular)),
            CourseDirectoryGroup("Tech, Chess & Skills (${subjects.size})", toItems(subjects)),
            CourseDirectoryGroup("Asian Languages (${asianIds.size})", toItems(asianIds)),
            CourseDirectoryGroup("European Languages (${europeanIds.size})", toItems(europeanIds)),
            CourseDirectoryGroup("World & Classic Languages (${worldIds.size})", toItems(worldIds))
        )
    }

    val freeCosmetics: List<CosmeticItem> = listOf(
        CosmeticItem("hat_none", "Classic Pengo", "Pure sleek arctic look", "hat", "none", priceGems = 0),
        CosmeticItem("hat_sunglasses", "Cool Shades", "Shades for Section 6 vibes", "hat", "sunglasses", priceGems = 0),
        CosmeticItem("hat_beanie", "Snow Beanie", "Cozy winter knit beanie", "hat", "beanie", priceGems = 0),
        CosmeticItem("hat_crown", "Gold Crown", "Free legendary penguin crown", "hat", "crown", priceGems = 0),
        CosmeticItem("hat_scarf", "Arctic Scarf", "Warm sky-blue scarf", "hat", "scarf", priceGems = 0),
        CosmeticItem("col_sky", "Glacier Blue", "Vibrant arctic sky badge", "color", "#25B4F7", priceGems = 0),
        CosmeticItem("col_green", "Aurora Green", "Neon bright aurora badge", "color", "#58CC02", priceGems = 0),
        CosmeticItem("col_purple", "Twilight Purple", "Deep galaxy lavender", "color", "#9F70E0", priceGems = 0),
        CosmeticItem("col_gold", "Sunny Gold", "Radiant streak gold", "color", "#FFC928", priceGems = 0),
        CosmeticItem("col_coral", "Berry Coral", "Playful bright coral", "color", "#FF5A5A", priceGems = 0)
    )
}
