package com.example.data.content

import com.example.data.model.CourseData

/**
 * Aggregator combining all 58 expanded world language courses (zero fake looping, zero repeats).
 */
object WorldLanguagesBank {
    private val specs: List<LanguageCourseSpec> =
        PopularLanguagesBank.specs +
            AsianLanguagesBank.specs +
            EuropeanLanguagesBank.specs +
            ClassicWorldLanguagesBank.specs

    val courses: List<CourseData> = specs.map { CourseGenerator.buildLanguageCourse(it) }
    val specsById: Map<String, LanguageCourseSpec> = specs.associateBy { it.id }
}
