package com.example.data.model

import androidx.compose.ui.graphics.Color
import java.util.Locale

enum class CourseKind {
    LANGUAGE, MATH, MUSIC, CHESS
}

enum class PathNodeType {
    STAR, BOOK, AUDIO, CHEST, TROPHY, PENGUIN_CHECKPOINT, PRACTICE
}

enum class ExerciseType {
    LEARN_CARD,
    WORD_BANK,
    MULTIPLE_CHOICE,
    LISTENING,
    MATCH_PAIRS,
    MUSIC_NOTE,
    CHESS_PUZZLE
}

enum class PenguinMood {
    WAVE, HAPPY, EXCITED, THINKING, COOL, ENCOURAGING, STUDY, QUEST
}

data class MatchPair(
    val left: String,
    val right: String,
    val speakLeft: String? = null
)

data class ChessPiecePlacement(
    val row: Int, // 0 = top (rank 4..1 for 4x4 or 5..1 for 5x5)
    val col: Int,
    val symbol: String, // "♔", "♕", "♖", "♗", "♘", "♙", "♚", "♛", "♜", "♝", "♞", "♟"
    val isWhite: Boolean
)

data class Exercise(
    val id: String,
    val type: ExerciseType,
    val tag: String, // e.g. "NEW WORD", "TRANSLATE THIS", "LISTEN & SELECT", "MATE IN 1"
    val prompt: String,
    val targetText: String = "",
    val romaji: String = "",
    val speakText: String = "",
    val speakLocale: Locale = Locale.JAPANESE,
    val options: List<String> = emptyList(),
    val correctAnswer: String = "",
    val wordBankWords: List<String> = emptyList(),
    val correctWordSequence: List<String> = emptyList(),
    val pairs: List<MatchPair> = emptyList(),
    val musicFrequenciesHz: List<Double> = emptyList(),
    val musicNoteLabel: String = "",
    val chessBoardSize: Int = 5,
    val chessPieces: List<ChessPiecePlacement> = emptyList(),
    val chessFromRow: Int = -1,
    val chessFromCol: Int = -1,
    val chessTargetRow: Int = -1,
    val chessTargetCol: Int = -1,
    val hint: String = "",
    val exampleCode: String = "",
    val exampleOutput: String = "",
    val isCodeConcept: Boolean = false
)

data class PathNodeData(
    val index: Int,
    val title: String,
    val type: PathNodeType,
    val exercises: List<Exercise>,
    val rewardGems: Int = 25,
    val xpReward: Int = 15
)

data class GuidePhrase(
    val target: String,
    val reading: String,
    val meaning: String,
    val tip: String = ""
)

data class UnitData(
    val index: Int,
    val title: String,
    val subtitle: String,
    val accentColor: Color,
    val accentLipColor: Color,
    val nodes: List<PathNodeData>,
    val guidePhrases: List<GuidePhrase>
)

data class SectionData(
    val index: Int,
    val title: String,
    val scoreRangeLabel: String,
    val sampleTarget: String,
    val sampleReading: String,
    val sampleMeaning: String,
    val mood: PenguinMood,
    val units: List<UnitData>
)

data class CourseData(
    val id: String,
    val name: String,
    val nativeSubtitle: String,
    val kind: CourseKind,
    val flagCode: String, // "JP", "ES", "FR", "MATH", "MUSIC", "CHESS"
    val locale: Locale,
    val accentColor: Color,
    val offlineSizeMb: Int,
    val sections: List<SectionData>
)

data class CourseDirectoryGroup(
    val title: String,
    val items: List<CourseDirectoryItem>
)

data class CourseDirectoryItem(
    val label: String,
    val flagCode: String,
    val mappedCourseId: String?, // non-null if full playable course is bundled offline
    val badge: String = "FREE OFFLINE"
)

data class CharacterItem(
    val scriptType: String, // "hiragana", "katakana", "kanji"
    val symbol: String,
    val romaji: String,
    val meaning: String = "",
    val rowGroup: String = "",
    val strokeTip: String = ""
)

data class CosmeticItem(
    val id: String,
    val name: String,
    val description: String,
    val kind: String, // "hat" or "color"
    val value: String,
    val priceGems: Int = 0 // 0 = completely free!
)

data class LeagueMember(
    val rank: Int,
    val name: String,
    val xp: Int,
    val avatarColor: Color,
    val isMe: Boolean = false
)

enum class AppTab {
    LEARN, QUESTS, LEAGUES, CHARACTERS, FEED, PROFILE
}

sealed interface OverlayScreen {
    data object None : OverlayScreen
    data object Sections : OverlayScreen
    data object CoursePicker : OverlayScreen
    data object Shop : OverlayScreen
    data class ActiveLesson(
        val courseId: String,
        val sectionIndex: Int,
        val unitIndex: Int,
        val nodeIndex: Int,
        val title: String,
        val exercises: List<Exercise>,
        val xpReward: Int,
        val isCharacterDrill: Boolean = false,
        val practicedChars: List<CharacterItem> = emptyList()
    ) : OverlayScreen
    data class UnitGuidebook(val unit: UnitData, val courseId: String) : OverlayScreen
    data object ChessBotArena : OverlayScreen
    data class SpeedBlitz(val courseId: String) : OverlayScreen
}
