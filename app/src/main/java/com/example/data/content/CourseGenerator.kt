package com.example.data.content

import androidx.compose.ui.graphics.Color
import com.example.data.model.CourseData
import com.example.data.model.CourseKind
import com.example.data.model.Exercise
import com.example.data.model.ExerciseType
import com.example.data.model.GuidePhrase
import com.example.data.model.MatchPair
import com.example.data.model.PathNodeData
import com.example.data.model.PathNodeType
import com.example.data.model.PenguinMood
import com.example.data.model.SectionData
import com.example.data.model.UnitData
import java.util.Locale

data class VocabItem(
    val target: String,
    val reading: String,
    val meaning: String,
    val tip: String = ""
)

data class LanguageCourseSpec(
    val id: String,
    val name: String,
    val nativeSubtitle: String,
    val flagCode: String,
    val localeTag: String,
    val accentColor: Color,
    val region: String, // "Popular", "European", "Asian", "World"
    val vocab: List<VocabItem>,
    val offlineSizeMb: Int = 12
)

object CourseGenerator {
    private val unitPalette = listOf(
        Color(0xFF58CC02) to Color(0xFF46A302), // Green
        Color(0xFF1CB0F6) to Color(0xFF1899D6), // Sky Blue
        Color(0xFFA56EFF) to Color(0xFF8549BA), // Purple
        Color(0xFFFFC800) to Color(0xFFDAA500), // Gold
        Color(0xFF00CD9C) to Color(0xFF009B76), // Emerald
        Color(0xFFFF86D0) to Color(0xFFD958AA)  // Pink
    )

    private val unitTopics = listOf(
        "Basics & Greetings",
        "Food & Drinks",
        "Everyday Phrases",
        "Travel & Places",
        "Numbers & Time",
        "People & Life"
    )

    private val unitMoods = listOf(
        PenguinMood.WAVE,
        PenguinMood.HAPPY,
        PenguinMood.EXCITED,
        PenguinMood.STUDY,
        PenguinMood.COOL,
        PenguinMood.QUEST
    )

    /**
     * Generates a rich, playable offline language course with 6 sections × 1 unit × 6 stages = 36 STAGES per course!
     */
    fun buildLanguageCourse(spec: LanguageCourseSpec): CourseData {
        val locale = Locale.forLanguageTag(spec.localeTag)
        val pool = spec.vocab.ifEmpty {
            listOf(
                VocabItem("Hello", "heh-loh", "Hello"),
                VocabItem("Thanks", "thanks", "Thank you"),
                VocabItem("Water", "wah-ter", "Water"),
                VocabItem("Yes", "yes", "Yes"),
                VocabItem("No", "no", "No")
            )
        }

        val sections = List(6) { sIdx ->
            val topic = unitTopics[sIdx % unitTopics.size]
            val (topColor, lipColor) = unitPalette[sIdx % unitPalette.size]
            val sliceStart = (sIdx * 3) % pool.size
            val unitVocab = List(minOf(6, pool.size)) { i -> pool[(sliceStart + i) % pool.size] }
            val sample = unitVocab.first()

            val nodes = List(6) { nIdx ->
                val nodeType = when (nIdx) {
                    0 -> PathNodeType.STAR
                    1 -> PathNodeType.AUDIO
                    2 -> PathNodeType.BOOK
                    3 -> PathNodeType.PENGUIN_CHECKPOINT
                    4 -> PathNodeType.CHEST
                    else -> PathNodeType.TROPHY
                }
                val title = when (nIdx) {
                    0 -> "$topic I"
                    1 -> "Listen & Speak"
                    2 -> "Phrase Builder"
                    3 -> "Pengo Checkpoint"
                    4 -> "Treasure Chest"
                    else -> "$topic Trophy"
                }
                val exercises = if (nodeType == PathNodeType.CHEST) {
                    emptyList()
                } else {
                    buildVocabExercises(
                        idPrefix = "${spec.id}_s${sIdx}_n${nIdx}",
                        unitVocab = unitVocab,
                        allPool = pool,
                        locale = locale,
                        courseName = spec.name,
                        seed = sIdx * 10 + nIdx
                    )
                }
                PathNodeData(
                    index = nIdx,
                    title = title,
                    type = nodeType,
                    exercises = exercises,
                    rewardGems = if (nodeType == PathNodeType.CHEST) 40 else 20,
                    xpReward = if (nodeType == PathNodeType.TROPHY) 30 else 15
                )
            }

            SectionData(
                index = sIdx,
                title = "Section ${sIdx + 1}",
                scoreRangeLabel = "${sIdx * 10 + 1} to ${(sIdx + 1) * 10}",
                sampleTarget = sample.target,
                sampleReading = sample.reading,
                sampleMeaning = sample.meaning,
                mood = unitMoods[sIdx % unitMoods.size],
                units = listOf(
                    UnitData(
                        index = 0,
                        title = topic,
                        subtitle = "Section ${sIdx + 1}, Unit 1",
                        accentColor = topColor,
                        accentLipColor = lipColor,
                        nodes = nodes,
                        guidePhrases = unitVocab.map { GuidePhrase(it.target, it.reading, it.meaning, it.tip) }
                    )
                )
            )
        }

        return CourseData(
            id = spec.id,
            name = spec.name,
            nativeSubtitle = spec.nativeSubtitle,
            kind = CourseKind.LANGUAGE,
            flagCode = spec.flagCode,
            locale = locale,
            accentColor = spec.accentColor,
            offlineSizeMb = spec.offlineSizeMb,
            sections = sections
        )
    }

    private fun buildVocabExercises(
        idPrefix: String,
        unitVocab: List<VocabItem>,
        allPool: List<VocabItem>,
        locale: Locale,
        courseName: String,
        seed: Int
    ): List<Exercise> {
        val main = unitVocab[seed % unitVocab.size]
        val second = unitVocab[(seed + 1) % unitVocab.size]
        val distractorMeanings = allPool
            .filter { it.meaning != main.meaning }
            .map { it.meaning }
            .distinct()
            .ifEmpty { listOf("Hello", "Water", "Friend") }
        val distractorTargets = allPool
            .filter { it.target != second.target }
            .map { it.target }
            .distinct()
            .ifEmpty { listOf("Hola", "Agua", "Si") }

        val mcOptions = (distractorMeanings.drop(seed % distractorMeanings.size) + distractorMeanings)
            .distinct().take(3).plus(main.meaning).distinct().sortedBy { it.hashCode() + seed }
        val revOptions = (distractorTargets.drop(seed % distractorTargets.size) + distractorTargets)
            .distinct().take(3).plus(second.target).distinct().sortedBy { it.hashCode() + seed + 1 }

        val pairItems = (unitVocab + allPool).distinctBy { it.target }.take(5)
        val phraseWords = main.meaning.split(" ").filter { it.isNotBlank() }
        val wordBankPool = (phraseWords + distractorMeanings.take(3).map { it.substringBefore(" ") })
            .distinct().sortedBy { it.hashCode() + seed }

        val list = mutableListOf<Exercise>()

        // 1. Teach EVERY word that will appear in quizzes or match pairs FIRST!
        val wordsToTeach = (listOf(main, second) + pairItems)
            .distinctBy { it.target }
            .take(5)

        wordsToTeach.forEachIndexed { idx, item ->
            list += Exercise(
                id = "${idPrefix}_learn_$idx",
                type = ExerciseType.LEARN_CARD,
                tag = "LEARN FIRST • $courseName",
                prompt = if (idx == 0) "New word to learn" else "Keep going — learn this word",
                targetText = item.target,
                romaji = item.reading,
                speakText = item.target,
                speakLocale = locale,
                correctAnswer = item.meaning,
                hint = item.tip.ifEmpty { "\"${item.target}\" (${item.reading}) means \"${item.meaning}\"." }
            )
        }

        // 2. Now quiz ONLY words that were just taught
        list += Exercise(
            id = "${idPrefix}_mc1",
            type = ExerciseType.MULTIPLE_CHOICE,
            tag = "QUICK CHECK",
            prompt = "What does \"${main.target}\" mean?",
            targetText = main.target,
            romaji = main.reading,
            speakText = main.target,
            speakLocale = locale,
            options = mcOptions,
            correctAnswer = main.meaning,
            hint = "${main.target} (${main.reading}) means \"${main.meaning}\"."
        )
        list += Exercise(
            id = "${idPrefix}_mc2",
            type = ExerciseType.MULTIPLE_CHOICE,
            tag = "TRANSLATE",
            prompt = "Pick \"$courseName\" for \"${second.meaning}\"",
            targetText = second.meaning,
            speakText = second.target,
            speakLocale = locale,
            options = revOptions,
            correctAnswer = second.target,
            hint = "${second.meaning} = ${second.target} (${second.reading})"
        )
        list += Exercise(
            id = "${idPrefix}_listen",
            type = ExerciseType.LISTENING,
            tag = "LISTEN & SELECT",
            prompt = "Tap what you hear",
            targetText = main.target,
            romaji = main.reading,
            speakText = main.target,
            speakLocale = locale,
            options = mcOptions,
            correctAnswer = main.meaning
        )

        if (phraseWords.size >= 2) {
            list += Exercise(
                id = "${idPrefix}_wb",
                type = ExerciseType.WORD_BANK,
                tag = "BUILD PHRASE",
                prompt = "Translate into English",
                targetText = main.target,
                romaji = main.reading,
                speakText = main.target,
                speakLocale = locale,
                wordBankWords = wordBankPool,
                correctWordSequence = phraseWords
            )
        }

        if (wordsToTeach.size >= 4) {
            list += Exercise(
                id = "${idPrefix}_match",
                type = ExerciseType.MATCH_PAIRS,
                tag = "MATCH PAIRS",
                prompt = "Match the words you just learned",
                speakLocale = locale,
                pairs = wordsToTeach.map { MatchPair(it.target, it.meaning, it.target) }
            )
        }
        return list
    }

    /**
     * Generates a 36-stage Quiz / Subject course (Coding, Geography, Astronomy, Biology, History, Logic).
     */
    fun buildQuizSubjectCourse(
        id: String,
        name: String,
        subtitle: String,
        flagCode: String,
        accentColor: Color,
        kind: CourseKind = CourseKind.MATH,
        topics: List<Pair<String, List<Triple<String, String, List<String>>>>> // topic -> list of (question, answer, distractors)
    ): CourseData {
        val sections = topics.take(6).mapIndexed { sIdx, (topicTitle, qList) ->
            val (topColor, lipColor) = unitPalette[sIdx % unitPalette.size]
            val nodes = List(6) { nIdx ->
                val nodeType = when (nIdx) {
                    0 -> PathNodeType.STAR
                    1 -> PathNodeType.PRACTICE
                    2 -> PathNodeType.BOOK
                    3 -> PathNodeType.PENGUIN_CHECKPOINT
                    4 -> PathNodeType.CHEST
                    else -> PathNodeType.TROPHY
                }
                val exList = if (nodeType == PathNodeType.CHEST) {
                    emptyList()
                } else {
                    val rotated = List(minOf(4, qList.size)) { i -> qList[(nIdx + i) % qList.size] }
                    val teachAndQuiz = mutableListOf<Exercise>()
                    rotated.forEachIndexed { qIdx, (q, ans, dist) ->
                        teachAndQuiz += Exercise(
                            id = "${id}_s${sIdx}_n${nIdx}_learn${qIdx}",
                            type = ExerciseType.LEARN_CARD,
                            tag = "LEARN FIRST • ${topicTitle.uppercase(Locale.US)}",
                            prompt = q,
                            targetText = ans,
                            romaji = topicTitle,
                            correctAnswer = ans,
                            hint = "Read and remember this concept before the quick check."
                        )
                        teachAndQuiz += Exercise(
                            id = "${id}_s${sIdx}_n${nIdx}_q${qIdx}",
                            type = ExerciseType.MULTIPLE_CHOICE,
                            tag = topicTitle.uppercase(Locale.US),
                            prompt = q,
                            targetText = topicTitle,
                            options = (dist.take(3) + ans).distinct().sortedBy { it.hashCode() + sIdx + nIdx + qIdx },
                            correctAnswer = ans,
                            hint = "Key takeaway: $ans"
                        )
                    }
                    if (rotated.size >= 4 && nIdx % 2 == 1) {
                        teachAndQuiz + Exercise(
                            id = "${id}_s${sIdx}_n${nIdx}_match",
                            type = ExerciseType.MATCH_PAIRS,
                            tag = "QUICK MATCH",
                            prompt = "Match each concept you just learned",
                            pairs = rotated.map { (q, ans, _) ->
                                MatchPair(q.take(28).trimEnd('?', ' ') + if (q.length > 28) "…" else "", ans)
                            }
                        )
                    } else {
                        teachAndQuiz
                    }
                }
                PathNodeData(
                    index = nIdx,
                    title = when (nIdx) {
                        0 -> "$topicTitle Basics"
                        1 -> "$topicTitle Drill"
                        2 -> "Deep Dive"
                        3 -> "Pengo Checkpoint"
                        4 -> "Treasure Chest"
                        else -> "$topicTitle Master"
                    },
                    type = nodeType,
                    exercises = exList,
                    rewardGems = if (nodeType == PathNodeType.CHEST) 45 else 20,
                    xpReward = if (nodeType == PathNodeType.TROPHY) 30 else 15
                )
            }
            val sampleQ = qList.first()
            SectionData(
                index = sIdx,
                title = "Section ${sIdx + 1}",
                scoreRangeLabel = "${sIdx * 10 + 1} to ${(sIdx + 1) * 10}",
                sampleTarget = topicTitle,
                sampleReading = sampleQ.first,
                sampleMeaning = sampleQ.second,
                mood = unitMoods[sIdx % unitMoods.size],
                units = listOf(
                    UnitData(
                        index = 0,
                        title = topicTitle,
                        subtitle = "Section ${sIdx + 1}, Unit 1",
                        accentColor = topColor,
                        accentLipColor = lipColor,
                        nodes = nodes,
                        guidePhrases = qList.map { GuidePhrase(it.second, it.first, "") }
                    )
                )
            )
        }

        return CourseData(
            id = id,
            name = name,
            nativeSubtitle = subtitle,
            kind = kind,
            flagCode = flagCode,
            locale = Locale.US,
            accentColor = accentColor,
            offlineSizeMb = 7,
            sections = sections
        )
    }

    /**
     * Helper to expand any existing hand-crafted unit list into 36+ stages (6 sections × 6 stages).
     */
    fun expandCourseTo36Stages(
        base: CourseData,
        extraUnitTitles: List<String>,
        exercisePool: List<Exercise>
    ): CourseData {
        val currentTotal = base.sections.sumOf { s -> s.units.sumOf { it.nodes.size } }
        if (currentTotal >= 36) return base

        val neededSections = (6 - base.sections.size).coerceAtLeast(0)
        val combinedSections = base.sections.toMutableList()
        for (i in 0 until neededSections) {
            val sIdx = base.sections.size + i
            val title = extraUnitTitles.getOrElse(i) { "Mastery Round ${i + 1}" }
            val (topColor, lipColor) = unitPalette[sIdx % unitPalette.size]
            val sampleUnit = base.sections.first().units.first()
            val nodes = List(6) { nIdx ->
                val nodeType = when (nIdx) {
                    0 -> PathNodeType.STAR
                    1 -> PathNodeType.AUDIO
                    2 -> PathNodeType.BOOK
                    3 -> PathNodeType.PENGUIN_CHECKPOINT
                    4 -> PathNodeType.CHEST
                    else -> PathNodeType.TROPHY
                }
                // Keep complete teach-first node blocks so LEARN_CARDs always precede questions!
                val lessonBlocks = base.sections.flatMap { s ->
                    s.units.flatMap { u ->
                        u.nodes.map { it.exercises }.filter { it.isNotEmpty() }
                    }
                }
                val slice = if (lessonBlocks.isNotEmpty()) {
                    lessonBlocks[(sIdx + nIdx) % lessonBlocks.size].mapIndexed { k, ex ->
                        ex.copy(id = "${base.id}_ex_${sIdx}_${nIdx}_$k")
                    }
                } else if (exercisePool.isNotEmpty()) {
                    val (learns, quizzes) = exercisePool.partition { it.type == ExerciseType.LEARN_CARD }
                    (learns + quizzes).mapIndexed { k, ex ->
                        ex.copy(id = "${base.id}_ex_${sIdx}_${nIdx}_$k")
                    }
                } else emptyList()
                PathNodeData(
                    index = nIdx,
                    title = if (nodeType == PathNodeType.CHEST) "Treasure Chest" else "$title ${nIdx + 1}",
                    type = nodeType,
                    exercises = if (nodeType == PathNodeType.CHEST) emptyList() else slice,
                    rewardGems = if (nodeType == PathNodeType.CHEST) 45 else 20,
                    xpReward = if (nodeType == PathNodeType.TROPHY) 30 else 15
                )
            }
            combinedSections += SectionData(
                index = sIdx,
                title = "Section ${sIdx + 1}",
                scoreRangeLabel = "${sIdx * 10 + 1} to ${(sIdx + 1) * 10}",
                sampleTarget = sampleUnit.guidePhrases.getOrElse(i % sampleUnit.guidePhrases.size) { GuidePhrase(title, "", "") }.target,
                sampleReading = sampleUnit.guidePhrases.getOrElse(i % sampleUnit.guidePhrases.size) { GuidePhrase("", title, "") }.reading,
                sampleMeaning = title,
                mood = unitMoods[sIdx % unitMoods.size],
                units = listOf(
                    UnitData(
                        index = 0,
                        title = title,
                        subtitle = "Section ${sIdx + 1}, Unit 1",
                        accentColor = topColor,
                        accentLipColor = lipColor,
                        nodes = nodes,
                        guidePhrases = sampleUnit.guidePhrases
                    )
                )
            )
        }
        return base.copy(sections = combinedSections)
    }
}
