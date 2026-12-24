package com.example

import com.example.data.content.CourseCatalog
import com.example.data.model.ExerciseType
import org.junit.Assert.assertTrue
import org.junit.Test

class CourseAuditTest {
    @Test
    fun auditAllCoursesAndPrintSamples() {
        val ai = CourseCatalog.byId("ai_basics")
        println("=== AI & LLMs (${ai.sections.size} sections, ${CourseCatalog.totalStageCount(ai)} stages) ===")
        ai.sections.forEach { s ->
            val u = s.units.first()
            println("  Section ${s.index}: ${u.title} (${u.nodes.size} nodes)")
            u.nodes.forEach { n ->
                val first = n.exercises.firstOrNull()
                val prompts = n.exercises.filter { it.type == ExerciseType.LEARN_CARD }.map { it.targetText }
                println("    Node ${n.index} [${n.type}] '${n.title}': ${n.exercises.size} ex | first=${first?.type}:'${first?.prompt}' | learns=$prompts")
            }
        }

        val ar = CourseCatalog.byId("arabic")
        println("=== Arabic (${ar.sections.size} sections, ${CourseCatalog.totalStageCount(ar)} stages) ===")
        ar.sections.forEach { s ->
            val u = s.units.first()
            println("  Section ${s.index}: ${u.title} (${u.nodes.size} nodes)")
            u.nodes.forEach { n ->
                val first = n.exercises.firstOrNull()
                val learns = n.exercises.filter { it.type == ExerciseType.LEARN_CARD }.map { it.targetText }
                println("    Node ${n.index} [${n.type}] '${n.title}': ${n.exercises.size} ex | first=${first?.type}:'${first?.targetText}' | learns=$learns")
            }
        }

        // Audit EVERY course for duplicate lesson nodes
        val failures = mutableListOf<String>()
        for (course in CourseCatalog.allCourses) {
            val seenLearnItems = mutableSetOf<String>()
            val seenNodeSigs = mutableSetOf<String>()
            for (s in course.sections) {
                for (u in s.units) {
                    for (n in u.nodes) {
                        if (n.exercises.isEmpty()) continue
                        if (n.type == com.example.data.model.PathNodeType.TROPHY) continue
                        val sig = n.exercises.joinToString("|") { "${it.type}:${it.prompt}:${it.targetText}:${it.correctAnswer}" }
                        if (!seenNodeSigs.add(sig)) {
                            failures += "DUP NODE in ${course.id} s${s.index} u${u.index} n${n.index} (${n.title})"
                        }
                        val learns = n.exercises.filter { it.type == ExerciseType.LEARN_CARD }
                        for (lc in learns) {
                            val key = "${lc.prompt}::${lc.targetText}::${lc.correctAnswer}"
                            if (!seenLearnItems.add(key)) {
                                failures += "DUP LEARN in ${course.id} s${s.index} u${u.index} n${n.index}: $key"
                            }
                        }
                    }
                }
            }
        }
        if (failures.isNotEmpty()) {
            println("FAILURES:\n" + failures.joinToString("\n"))
        } else {
            println("ALL ${CourseCatalog.allCourses.size} COURSES PASSED ZERO-DUPLICATE AUDIT!")
        }
        assertTrue(failures.joinToString("\n"), failures.isEmpty())
    }
}
