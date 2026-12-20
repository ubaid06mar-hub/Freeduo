package com.example.data.content

import com.example.data.model.CosmeticItem
import com.example.data.model.CourseData
import com.example.data.model.CourseDirectoryGroup
import com.example.data.model.CourseDirectoryItem

object CourseCatalog {
    private val spanishExpanded: CourseData = CourseGenerator.expandCourseTo36Stages(
        base = LanguageCoursesContent.spanishCourse,
        extraUnitTitles = listOf("Travel & Hotels", "Family & Friends", "Daily Routines", "Shopping & Markets", "Past & Future"),
        exercisePool = LanguageCoursesContent.spanishCourse.sections.flatMap { s -> s.units.flatMap { u -> u.nodes.flatMap { it.exercises } } }
    )

    private val frenchExpanded: CourseData = CourseGenerator.expandCourseTo36Stages(
        base = LanguageCoursesContent.frenchCourse,
        extraUnitTitles = listOf("Parisian Streets", "Food & Bistro", "Daily Life", "Friends & Plans", "Fluent Stories"),
        exercisePool = LanguageCoursesContent.frenchCourse.sections.flatMap { s -> s.units.flatMap { u -> u.nodes.flatMap { it.exercises } } }
    )

    private val mathExpanded: CourseData = CourseGenerator.expandCourseTo36Stages(
        base = NewCoursesContent.mathCourse,
        extraUnitTitles = listOf("Fractions Lab", "Decimals & Ratios", "Mental Multiplication", "Algebra Sprints", "Geometry & Logic"),
        exercisePool = NewCoursesContent.mathCourse.sections.flatMap { s -> s.units.flatMap { u -> u.nodes.flatMap { it.exercises } } }
    )

    private val musicExpanded: CourseData = CourseGenerator.expandCourseTo36Stages(
        base = NewCoursesContent.musicCourse,
        extraUnitTitles = listOf("Major & Minor", "Melody Direction", "Intervals & Chords", "Rhythm Sense", "Composer Ear"),
        exercisePool = NewCoursesContent.musicCourse.sections.flatMap { s -> s.units.flatMap { u -> u.nodes.flatMap { it.exercises } } }
    )

    private val chessExpanded: CourseData = CourseGenerator.expandCourseTo36Stages(
        base = NewCoursesContent.chessCourse,
        extraUnitTitles = listOf("Rook Tactics", "Queen Forks", "Piece Values", "Endgame Mates", "Grandmaster Drill"),
        exercisePool = NewCoursesContent.chessCourse.sections.flatMap { s -> s.units.flatMap { u -> u.nodes.flatMap { it.exercises } } }
    )

    /** 54 total real, offline, 36–54 stage courses! */
    val allCourses: List<CourseData> = buildList {
        // Core 6
        add(JapaneseContent.course)
        add(spanishExpanded)
        add(frenchExpanded)
        add(mathExpanded)
        add(musicExpanded)
        add(chessExpanded)
        // 6 Extra Subjects (Coding, Geography, Astronomy, Biology, History, Logic)
        addAll(ExtraSubjectsBank.courses)
        // 42 World Languages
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
                label = "${c.name}  •  ${totalStageCount(c)} stages",
                flagCode = c.flagCode,
                mappedCourseId = c.id,
                badge = if (c.id in setOf("python", "ai_basics", "web_dev", "cybersecurity", "linux_cli")) "RIVAL BOT" else if (c.id == "chess") "BOTS!" else "FREE"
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
        CosmeticItem("col_sky", "Glacier Blue", "Vibrant arctic sky badge", "color", "#1CB0F6", priceGems = 0),
        CosmeticItem("col_green", "Aurora Green", "Neon bright aurora badge", "color", "#58CC02", priceGems = 0),
        CosmeticItem("col_purple", "Twilight Purple", "Deep galaxy lavender", "color", "#A570E5", priceGems = 0),
        CosmeticItem("col_gold", "Sunny Gold", "Radiant streak gold", "color", "#FFC800", priceGems = 0),
        CosmeticItem("col_coral", "Berry Coral", "Playful bright coral", "color", "#FF4B4B", priceGems = 0)
    )
}
