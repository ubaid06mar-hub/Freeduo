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
    val region: String,
    val vocab: List<VocabItem>,
    val offlineSizeMb: Int = 12
)

object CourseGenerator {
    private val unitPalette = listOf(
        Color(0xFF58CC02) to Color(0xFF43A002),
        Color(0xFF25B4F7) to Color(0xFF1591CC),
        Color(0xFF9F70E0) to Color(0xFF7B4EC0),
        Color(0xFFFFC928) to Color(0xFFD69F00),
        Color(0xFF0FD1A4) to Color(0xFF099F7D),
        Color(0xFFFF88CE) to Color(0xFFD958AA)
    )

    private val sectionTopicNames = listOf(
        "Greetings & Basics",
        "Food & Drink",
        "Places & Travel",
        "People & Life",
        "Numbers & Time",
        "Everyday Phrases"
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
     * Builds a language course with ZERO fake repetition.
     * Every stage teaches a strictly non-overlapping batch of fresh words from `spec.vocab`,
     * followed by focused checks on ONLY those fresh words, plus a Treasure Chest and
     * a section Trophy Match review covering the section's words.
     */
    fun buildLanguageCourse(spec: LanguageCourseSpec): CourseData {
        val locale = Locale.forLanguageTag(spec.localeTag)
        val pool = spec.vocab.distinctBy { it.target }.ifEmpty {
            listOf(
                VocabItem("Hello", "heh-loh", "Hello"),
                VocabItem("Thanks", "thanks", "Thank you"),
                VocabItem("Water", "wah-ter", "Water"),
                VocabItem("Yes", "yes", "Yes")
            )
        }

        // Partition unique vocab into balanced sections (6-8 words each) with zero overlap
        // and no tiny leftover section.
        val sectionSize = when {
            pool.size >= 24 -> 8
            pool.size >= 16 -> 8
            pool.size >= 12 -> 6
            else -> pool.size
        }
        val sectionChunks = mergeSmallTail(pool.chunked(sectionSize), minTail = 4)

        val sections = sectionChunks.mapIndexed { sIdx, secWords ->
            val topic = sectionTopicNames.getOrElse(sIdx) { "Unit ${sIdx + 1}" }
            val (topColor, lipColor) = unitPalette[sIdx % unitPalette.size]
            val targetBatch = if (secWords.size >= 8) 4 else 3
            val lessonChunks = mergeSmallTail(secWords.chunked(targetBatch), minTail = 2)
            val nodes = mutableListOf<PathNodeData>()

            lessonChunks.forEachIndexed { lIdx, batch ->
                val nodeType = when (lIdx % 3) {
                    0 -> PathNodeType.STAR
                    1 -> PathNodeType.AUDIO
                    else -> PathNodeType.BOOK
                }
                val batchLabel = batch.take(2).joinToString(" & ") { it.meaning.substringBefore(" /") }
                nodes += PathNodeData(
                    index = nodes.size,
                    title = batchLabel,
                    type = nodeType,
                    exercises = buildFreshBatchExercises(
                        idPrefix = "${spec.id}_s${sIdx}_l${lIdx}",
                        stageNumber = lIdx + 1,
                        batch = batch,
                        allPool = pool,
                        locale = locale,
                        courseName = spec.name,
                        seed = sIdx * 31 + lIdx * 7
                    ),
                    rewardGems = 20,
                    xpReward = 15
                )
            }

            // Reward chest
            nodes += PathNodeData(
                index = nodes.size,
                title = "Treasure Chest",
                type = PathNodeType.CHEST,
                exercises = emptyList(),
                rewardGems = 40,
                xpReward = 10
            )

            // Final section review trophy — matches ALL words taught in THIS section (no new untaught words!)
            if (secWords.size >= 4) {
                nodes += PathNodeData(
                    index = nodes.size,
                    title = "$topic Review",
                    type = PathNodeType.TROPHY,
                    exercises = buildSectionReviewExercises(
                        idPrefix = "${spec.id}_s${sIdx}_rev",
                        secWords = secWords,
                        allPool = pool,
                        locale = locale,
                        courseName = spec.name,
                        seed = sIdx * 19
                    ),
                    rewardGems = 30,
                    xpReward = 30
                )
            }

            val sample = secWords.first()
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
                        subtitle = "Section ${sIdx + 1} • ${secWords.size} words",
                        accentColor = topColor,
                        accentLipColor = lipColor,
                        nodes = nodes,
                        guidePhrases = secWords.map { GuidePhrase(it.target, it.reading, it.meaning, it.tip) }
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

    private fun buildFreshBatchExercises(
        idPrefix: String,
        stageNumber: Int,
        batch: List<VocabItem>,
        allPool: List<VocabItem>,
        locale: Locale,
        courseName: String,
        seed: Int
    ): List<Exercise> {
        val list = mutableListOf<Exercise>()

        // 1. Teach EVERY word in this fresh batch FIRST
        batch.forEachIndexed { idx, item ->
            list += Exercise(
                id = "${idPrefix}_learn_$idx",
                type = ExerciseType.LEARN_CARD,
                tag = "STAGE $stageNumber • LEARN $courseName".uppercase(Locale.US),
                prompt = "New word ${idx + 1} of ${batch.size}",
                targetText = item.target,
                romaji = item.reading,
                speakText = item.target,
                speakLocale = locale,
                correctAnswer = item.meaning,
                hint = item.tip.ifEmpty { "Pronounced \"${item.reading}\" — means \"${item.meaning}\"." }
            )
        }

        // 2. Quiz each word from THIS batch with varied question formats
        batch.forEachIndexed { idx, item ->
            val distractorMeanings = allPool
                .filter { it.meaning != item.meaning }
                .map { it.meaning }
                .distinct()
            val distractorTargets = allPool
                .filter { it.target != item.target }
                .map { it.target }
                .distinct()

            when ((idx + seed) % 3) {
                0 -> {
                    val opts = (distractorMeanings.drop((seed + idx) % distractorMeanings.size.coerceAtLeast(1)) + distractorMeanings)
                        .distinct().take(3).plus(item.meaning).distinct().sortedBy { (it + idPrefix + idx).hashCode() }
                    list += Exercise(
                        id = "${idPrefix}_mc_$idx",
                        type = ExerciseType.MULTIPLE_CHOICE,
                        tag = "QUICK CHECK",
                        prompt = "What does \"${item.target}\" mean?",
                        targetText = item.target,
                        romaji = item.reading,
                        speakText = item.target,
                        speakLocale = locale,
                        options = opts,
                        correctAnswer = item.meaning,
                        hint = "${item.target} (${item.reading}) = ${item.meaning}"
                    )
                }
                1 -> {
                    val opts = (distractorTargets.drop((seed + idx) % distractorTargets.size.coerceAtLeast(1)) + distractorTargets)
                        .distinct().take(3).plus(item.target).distinct().sortedBy { (it + idPrefix + idx).hashCode() }
                    list += Exercise(
                        id = "${idPrefix}_rev_$idx",
                        type = ExerciseType.MULTIPLE_CHOICE,
                        tag = "TRANSLATE",
                        prompt = "How do you say \"${item.meaning}\" in $courseName?",
                        targetText = item.meaning,
                        speakText = item.target,
                        speakLocale = locale,
                        options = opts,
                        correctAnswer = item.target,
                        hint = "Sounds like \"${item.reading}\""
                    )
                }
                else -> {
                    val opts = (distractorMeanings.drop((seed + idx * 2) % distractorMeanings.size.coerceAtLeast(1)) + distractorMeanings)
                        .distinct().take(3).plus(item.meaning).distinct().sortedBy { (it + idPrefix + idx).hashCode() }
                    list += Exercise(
                        id = "${idPrefix}_listen_$idx",
                        type = ExerciseType.LISTENING,
                        tag = "LISTEN & SELECT",
                        prompt = "Tap what you hear",
                        targetText = item.target,
                        romaji = item.reading,
                        speakText = item.target,
                        speakLocale = locale,
                        options = opts,
                        correctAnswer = item.meaning,
                        hint = "Pronounced \"${item.reading}\""
                    )
                }
            }
        }

        // 3. Match pairs for ONLY the words just taught in this batch
        if (batch.size >= 3) {
            list += Exercise(
                id = "${idPrefix}_match",
                type = ExerciseType.MATCH_PAIRS,
                tag = "MATCH PAIRS",
                prompt = "Match the words you just learned",
                speakLocale = locale,
                pairs = batch.map { MatchPair(it.target, it.meaning, it.target) }
            )
        }
        return list
    }

    private fun buildSectionReviewExercises(
        idPrefix: String,
        secWords: List<VocabItem>,
        allPool: List<VocabItem>,
        locale: Locale,
        courseName: String,
        seed: Int
    ): List<Exercise> {
        val list = mutableListOf<Exercise>()
        // Quick Match pairs covering ALL words taught in this section without dropping any remainder
        val matchChunks = mergeSmallTail(secWords.chunked(4), minTail = 3)
        matchChunks.forEachIndexed { idx, chunk ->
            list += Exercise(
                id = "${idPrefix}_match_$idx",
                type = ExerciseType.MATCH_PAIRS,
                tag = "SECTION REVIEW",
                prompt = if (idx == 0) "Match words from this section" else "Match the remaining words",
                speakLocale = locale,
                pairs = chunk.map { MatchPair(it.target, it.meaning, it.target) }
            )
        }
        // Listening & word-bank finale using phrases from this section
        val highlight = secWords.last()
        val phraseWords = highlight.meaning.split(" ").filter { it.isNotBlank() }
        if (phraseWords.size >= 2) {
            val distWords = allPool.filter { it.meaning != highlight.meaning }
                .map { it.meaning.substringBefore(" ") }
                .distinct().take(3)
            list += Exercise(
                id = "${idPrefix}_wb",
                type = ExerciseType.WORD_BANK,
                tag = "BUILD PHRASE",
                prompt = "Translate into English",
                targetText = highlight.target,
                romaji = highlight.reading,
                speakText = highlight.target,
                speakLocale = locale,
                wordBankWords = (phraseWords + distWords).distinct().sortedBy { (it + idPrefix).hashCode() },
                correctWordSequence = phraseWords,
                hint = "${highlight.target} (${highlight.reading})"
            )
        } else {
            val opts = allPool.filter { it.meaning != highlight.meaning }.map { it.meaning }.distinct()
                .take(3).plus(highlight.meaning).sortedBy { (it + seed).hashCode() }
            list += Exercise(
                id = "${idPrefix}_final",
                type = ExerciseType.LISTENING,
                tag = "FINAL LISTEN",
                prompt = "Final check — tap what you hear",
                targetText = highlight.target,
                romaji = highlight.reading,
                speakText = highlight.target,
                speakLocale = locale,
                options = opts,
                correctAnswer = highlight.meaning,
                hint = "Sounds like \"${highlight.reading}\""
            )
        }
        return list
    }

    /**
     * Generates a subject/tech course with ZERO duplicate questions across stages!
     * Splits each topic's questions into strictly non-overlapping chunks (4 per lesson stage).
     * Every stage teaches each concept with a LEARN_CARD right before its quiz check.
     */
    fun buildQuizSubjectCourse(
        id: String,
        name: String,
        subtitle: String,
        flagCode: String,
        accentColor: Color,
        kind: CourseKind = CourseKind.MATH,
        topics: List<Pair<String, List<Triple<String, String, List<String>>>>>
    ): CourseData {
        val sections = topics.take(6).mapIndexed { sIdx, (topicTitle, qList) ->
            val (topColor, lipColor) = unitPalette[sIdx % unitPalette.size]
            val chunks = qList.chunked(4).filter { it.isNotEmpty() }
            val nodes = mutableListOf<PathNodeData>()

            chunks.forEachIndexed { cIdx, qBatch ->
                val nodeType = when (cIdx) {
                    0 -> PathNodeType.STAR
                    1 -> PathNodeType.PRACTICE
                    2 -> PathNodeType.BOOK
                    else -> PathNodeType.PENGUIN_CHECKPOINT
                }
                val exList = mutableListOf<Exercise>()
                qBatch.forEachIndexed { qIdx, (q, ans, dist) ->
                    val exp = SubjectExplanations.lookup(id, topicTitle, q, ans)
                    exList += Exercise(
                        id = "${id}_s${sIdx}_c${cIdx}_learn$qIdx",
                        type = ExerciseType.LEARN_CARD,
                        tag = "STAGE ${cIdx + 1} • LEARN ${topicTitle.uppercase(Locale.US)}",
                        prompt = q,
                        targetText = ans,
                        romaji = topicTitle,
                        correctAnswer = exp.meaning,
                        hint = "Remember how $ans works before your quick check.",
                        exampleCode = exp.example,
                        exampleOutput = exp.result,
                        isCodeConcept = exp.isCode
                    )
                    exList += Exercise(
                        id = "${id}_s${sIdx}_c${cIdx}_q$qIdx",
                        type = ExerciseType.MULTIPLE_CHOICE,
                        tag = "STAGE ${cIdx + 1} • ${topicTitle.uppercase(Locale.US)}",
                        prompt = q,
                        targetText = "",
                        options = (dist.take(3) + ans).distinct().sortedBy { (it + id + sIdx + cIdx + qIdx).hashCode() },
                        correctAnswer = ans,
                        hint = exp.meaning
                    )
                }
                val firstClean = qBatch.first().second
                    .substringBefore(" /")
                    .substringBefore(" (")
                    .trim()
                val shortCandidate = cleanShortLabel(firstClean, maxChars = 20).trimEnd('&', ',', ' ', '-', ':')
                val stageTitle = if (shortCandidate.length >= 6) shortCandidate else "$topicTitle ${cIdx + 1}"
                nodes += PathNodeData(
                    index = nodes.size,
                    title = stageTitle,
                    type = nodeType,
                    exercises = exList,
                    rewardGems = 20,
                    xpReward = 15 + cIdx * 5
                )
            }

            // Reward chest
            nodes += PathNodeData(
                index = nodes.size,
                title = "Treasure Chest",
                type = PathNodeType.CHEST,
                exercises = emptyList(),
                rewardGems = 45,
                xpReward = 10
            )

            // Final Trophy Match pairing concepts across the topic
            val matchSets = qList.chunked(4).filter { it.size >= 4 }.take(2)
            if (matchSets.isNotEmpty()) {
                val matchExercises = matchSets.mapIndexed { mIdx, group ->
                    Exercise(
                        id = "${id}_s${sIdx}_trophy_m$mIdx",
                        type = ExerciseType.MATCH_PAIRS,
                        tag = "TOPIC REVIEW",
                        prompt = if (mIdx == 0) "Match concepts to answers (Round 1)" else "Match concepts to answers (Round 2)",
                        pairs = group.map { (q, ans, _) ->
                            MatchPair(q.take(30).trimEnd('?', ' ', ':') + if (q.length > 30) "…" else "", ans)
                        }
                    )
                }
                nodes += PathNodeData(
                    index = nodes.size,
                    title = "$topicTitle Trophy",
                    type = PathNodeType.TROPHY,
                    exercises = matchExercises,
                    rewardGems = 35,
                    xpReward = 30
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
                        subtitle = "Section ${sIdx + 1} • ${qList.size} concepts",
                        accentColor = topColor,
                        accentLipColor = lipColor,
                        nodes = nodes,
                        guidePhrases = qList.map { (q, ans, _) ->
                            val exp = SubjectExplanations.lookup(id, topicTitle, q, ans)
                            GuidePhrase(
                                target = ans,
                                reading = q,
                                meaning = exp.meaning,
                                tip = if (exp.example.isNotEmpty() && exp.result.isNotEmpty()) "${exp.example} → ${exp.result}" else ""
                            )
                        }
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
            offlineSizeMb = 9,
            sections = sections
        )
    }

    private fun <T> mergeSmallTail(chunks: List<List<T>>, minTail: Int): List<List<T>> {
        if (chunks.size <= 1) return chunks
        val mutable = chunks.toMutableList()
        if (mutable.last().size < minTail) {
            val tail = mutable.removeAt(mutable.lastIndex)
            val prev = mutable.removeAt(mutable.lastIndex)
            mutable.add(prev + tail)
        }
        return mutable
    }

    private fun cleanShortLabel(raw: String, maxChars: Int): String {
        val text = raw.replace(Regex("\\s+"), " ").trim()
        if (text.length <= maxChars) return text
        val words = text.split(" ")
        val sb = StringBuilder()
        for (w in words) {
            val nextLen = if (sb.isEmpty()) w.length else sb.length + 1 + w.length
            if (nextLen > maxChars) break
            if (sb.isNotEmpty()) sb.append(' ')
            sb.append(w)
        }
        return sb.toString().ifBlank { words.first().take(maxChars) }
    }
}
