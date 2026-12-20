package com.example.data.content

import com.example.data.model.CourseData

object ExtraSubjectsBank {
    val pythonCourse: CourseData = TechSubjectsBank.pythonCourse
    val aiBasicsCourse: CourseData = TechSubjectsBank.aiBasicsCourse
    val webDevCourse: CourseData = TechSubjectsBank.webDevCourse
    val cyberCourse: CourseData = TechSubjectsBank.cyberCourse
    val linuxCourse: CourseData = TechSubjectsBank.linuxCourse

    val geographyCourse: CourseData = KnowledgeSubjectsBank.geographyCourse
    val astronomyCourse: CourseData = KnowledgeSubjectsBank.astronomyCourse
    val biologyCourse: CourseData = KnowledgeSubjectsBank.biologyCourse
    val historyCourse: CourseData = KnowledgeSubjectsBank.historyCourse
    val logicCourse: CourseData = KnowledgeSubjectsBank.logicCourse

    val courses: List<CourseData> = TechSubjectsBank.courses + KnowledgeSubjectsBank.courses
}
