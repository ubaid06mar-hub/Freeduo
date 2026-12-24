package com.example

import com.example.data.content.CourseCatalog
import com.example.data.model.ExerciseType
import org.junit.Assert.assertTrue
import org.junit.Test

class CourseAuditTest {
    @Test
    fun auditAllCoursesFivePasses() {
        val sampleIds = listOf("python", "ai_basics", "web_dev", "cybersecurity", "linux_cli", "math", "arabic", "japanese")
        println("=== 5-PASS COURSE AUDIT (${CourseCatalog.allCourses.size} courses) ===")
        sampleIds.forEach { id ->
            val c = CourseCatalog.byId(id)
            val firstLearn = c.sections.firstOrNull()?.units?.firstOrNull()?.nodes
                ?.flatMap { it.exercises }?.firstOrNull { it.type == ExerciseType.LEARN_CARD }
            println("  [$id] sections=${c.sections.size}, stages=${CourseCatalog.totalStageCount(c)} | sample='${firstLearn?.targetText}' -> '${firstLearn?.correctAnswer?.take(55)}' | ex='${firstLearn?.exampleCode?.take(35)}' => '${firstLearn?.exampleOutput?.take(25)}'")
        }

        val failures = mutableListOf<String>()

        // PASS 1: Zero duplicate lesson node signatures per course
        var pass1Count = 0
        for (course in CourseCatalog.allCourses) {
            val seenNodeSigs = mutableSetOf<String>()
            for (s in course.sections) {
                for (u in s.units) {
                    for (n in u.nodes) {
                        if (n.exercises.isEmpty() || n.type == com.example.data.model.PathNodeType.TROPHY) continue
                        pass1Count++
                        val sig = n.exercises.joinToString("|") { "${it.type}:${it.prompt}:${it.targetText}:${it.correctAnswer}" }
                        if (!seenNodeSigs.add(sig)) {
                            failures += "[PASS 1 DUP NODE] ${course.id} s${s.index} u${u.index} n${n.index} (${n.title})"
                        }
                    }
                }
            }
        }
        println("PASS 1 complete: checked $pass1Count lesson nodes.")

        // PASS 2: Zero duplicate LEARN_CARD items per course
        var pass2Count = 0
        for (course in CourseCatalog.allCourses) {
            val seenLearn = mutableSetOf<String>()
            for (s in course.sections) {
                for (u in s.units) {
                    for (n in u.nodes) {
                        if (n.type == com.example.data.model.PathNodeType.TROPHY) continue
                        for (lc in n.exercises.filter { it.type == ExerciseType.LEARN_CARD }) {
                            pass2Count++
                            val key = "${lc.prompt}::${lc.targetText}::${lc.correctAnswer}"
                            if (!seenLearn.add(key)) {
                                failures += "[PASS 2 DUP LEARN] ${course.id} s${s.index} u${u.index} n${n.index}: $key"
                            }
                        }
                    }
                }
            }
        }
        println("PASS 2 complete: checked $pass2Count learn cards.")

        // PASS 3: Zero duplicate MCQ prompts per course (excluding trophies)
        var pass3Count = 0
        for (course in CourseCatalog.allCourses) {
            val seenMcq = mutableSetOf<String>()
            for (s in course.sections) {
                for (u in s.units) {
                    for (n in u.nodes) {
                        if (n.type == com.example.data.model.PathNodeType.TROPHY) continue
                        for (ex in n.exercises.filter { it.type == ExerciseType.MULTIPLE_CHOICE }) {
                            pass3Count++
                            val key = "${ex.prompt}::${ex.targetText}::${ex.correctAnswer}"
                            if (!seenMcq.add(key)) {
                                failures += "[PASS 3 DUP MCQ] ${course.id} s${s.index} u${u.index} n${n.index}: $key"
                            }
                        }
                    }
                }
            }
        }
        println("PASS 3 complete: checked $pass3Count MCQ exercises.")

        // PASS 4: Zero useless LEARN_CARDs where targetText == correctAnswer on non-language courses
        // (Foreign languages legitimately have cognates like Spanish 'Hotel' == 'Hotel' or French 'Croissant' == 'Croissant')
        var pass4Count = 0
        var cognateCount = 0
        for (course in CourseCatalog.allCourses) {
            val isLang = course.kind == com.example.data.model.CourseKind.LANGUAGE
            for (s in course.sections) {
                for (u in s.units) {
                    for (n in u.nodes) {
                        for (lc in n.exercises.filter { it.type == ExerciseType.LEARN_CARD }) {
                            pass4Count++
                            if (lc.targetText.trim().equals(lc.correctAnswer.trim(), ignoreCase = true)) {
                                if (isLang) {
                                    cognateCount++
                                } else {
                                    failures += "[PASS 4 ECHO LEARN] ${course.id} s${s.index} u${u.index} n${n.index}: '${lc.targetText}' == '${lc.correctAnswer}'"
                                }
                            }
                        }
                    }
                }
            }
        }
        println("PASS 4 complete: checked $pass4Count learn cards (0 non-language echoes; $cognateCount real language cognates allowed).")

        // PASS 5: Zero empty explanations, empty node titles, or missing options on MCQs
        var pass5Nodes = 0
        for (course in CourseCatalog.allCourses) {
            for (s in course.sections) {
                for (u in s.units) {
                    for (n in u.nodes) {
                        pass5Nodes++
                        if (n.title.isBlank()) {
                            failures += "[PASS 5 BLANK TITLE] ${course.id} s${s.index} u${u.index} n${n.index}"
                        }
                        for (lc in n.exercises.filter { it.type == ExerciseType.LEARN_CARD }) {
                            if (lc.correctAnswer.isBlank()) {
                                failures += "[PASS 5 BLANK MEANING] ${course.id} s${s.index} u${u.index} n${n.index}: '${lc.targetText}'"
                            }
                        }
                        for (mcq in n.exercises.filter { it.type == ExerciseType.MULTIPLE_CHOICE }) {
                            if (mcq.options.size < 2 || mcq.correctAnswer.isBlank()) {
                                failures += "[PASS 5 BAD MCQ] ${course.id} s${s.index} u${u.index} n${n.index}: '${mcq.prompt}'"
                            }
                        }
                    }
                }
            }
        }
        println("PASS 5 complete: checked $pass5Nodes total nodes across ${CourseCatalog.allCourses.size} courses.")

        // PASS 6: Strictly disjoint LEARN_CARD items across all non-trophy nodes per course
        // Languages: zero shared target words across any two nodes in the same course.
        // Quiz subjects: zero shared (prompt, target) concept across any two nodes (different math/logic equations may share a numeric result like 12).
        var pass6Checked = 0
        for (course in CourseCatalog.allCourses) {
            val isLang = course.kind == com.example.data.model.CourseKind.LANGUAGE
            val seenInCourse = mutableMapOf<String, String>()
            for (s in course.sections) {
                for (u in s.units) {
                    for (n in u.nodes) {
                        if (n.type == com.example.data.model.PathNodeType.TROPHY) continue
                        val nodeLabel = "s${s.index}.n${n.index}('${n.title}')"
                        for (lc in n.exercises.filter { it.type == ExerciseType.LEARN_CARD }) {
                            pass6Checked++
                            val key = if (isLang) {
                                lc.targetText.trim().lowercase()
                            } else {
                                "${lc.prompt.trim().lowercase()}::${lc.targetText.trim().lowercase()}"
                            }
                            val prev = seenInCourse[key]
                            if (prev != null && prev != nodeLabel) {
                                failures += "[PASS 6 OVERLAP] ${course.id} '$key' appears in both $prev and $nodeLabel"
                            } else {
                                seenInCourse[key] = nodeLabel
                            }
                        }
                    }
                }
            }
        }
        println("PASS 6 complete: checked $pass6Checked learn card targets for zero cross-node overlap.")

        // Print exact Section 1 node-by-node proof for Arabic, Python, and AI & LLMs
        listOf("arabic", "python", "ai_basics").forEach { cid ->
            val c = CourseCatalog.byId(cid)
            println("=== ${c.name.uppercase()} SECTION 1 NODE-BY-NODE ===")
            c.sections.first().units.first().nodes.forEach { n ->
                val items = n.exercises.filter { it.type == ExerciseType.LEARN_CARD }.map { it.targetText }
                println("  Node ${n.index} [${n.type}] '${n.title}': learnItems=$items")
            }
        }

        if (failures.isNotEmpty()) {
            println("AUDIT FAILURES (${failures.size}):\n" + failures.take(40).joinToString("\n"))
        } else {
            println("ALL 6 PASSES PASSED ACROSS ALL ${CourseCatalog.allCourses.size} COURSES (0 failures)!")
        }
        assertTrue("${failures.size} failures:\n" + failures.take(25).joinToString("\n"), failures.isEmpty())
    }
}
