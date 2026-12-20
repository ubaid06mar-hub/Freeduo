package com.example.data.content

import androidx.compose.ui.graphics.Color
import com.example.data.model.ChessPiecePlacement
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

object NewCoursesContent {
    val mathCourse = CourseData(
        id = "math",
        name = "Math",
        nativeSubtitle = "Mental Math, Fractions & Logic",
        kind = CourseKind.MATH,
        flagCode = "MATH",
        locale = Locale.US,
        accentColor = Color(0xFF1CB0F6),
        offlineSizeMb = 8,
        sections = listOf(
            SectionData(
                index = 0,
                title = "Section 1",
                scoreRangeLabel = "1 to 20",
                sampleTarget = "3/4 = 0.75 = 75%",
                sampleReading = "Fractions, decimals & quick sums",
                sampleMeaning = "Build lightning-fast number intuition.",
                mood = PenguinMood.STUDY,
                units = listOf(
                    UnitData(
                        index = 0,
                        title = "Quick mental math",
                        subtitle = "Section 1, Unit 1",
                        accentColor = Color(0xFF1CB0F6),
                        accentLipColor = Color(0xFF1899D6),
                        guidePhrases = listOf(
                            GuidePhrase("1/2 = 0.5", "50%", "Half of anything"),
                            GuidePhrase("1/4 = 0.25", "25%", "Split into 4 equal slices"),
                            GuidePhrase("7 × 8 = 56", "5-6-7-8!", "Remember 56 = 7 × 8")
                        ),
                        nodes = listOf(
                            PathNodeData(
                                0, "Addition Sprint", PathNodeType.STAR,
                                listOf(
                                    Exercise("m_learn1", ExerciseType.LEARN_CARD, "LEARN FIRST • MATH", "Split numbers to add & multiply fast", "27 + 15 = 42  •  7 × 8 = 56", "Mental trick", correctAnswer = "Break tens & ones apart", hint = "27 + 10 = 37, then + 5 = 42. For order of operations, multiply before adding."),
                                    Exercise("m_learn2", ExerciseType.LEARN_CARD, "LEARN FIRST • FRACTIONS", "Fractions as percentages", "1/2 = 50%  •  1/4 = 25%  •  3/4 = 75%", "1/5 = 20%  •  1 = 100%", correctAnswer = "Divide 100 by the bottom number", hint = "Knowing common fraction-to-percent pairs saves time."),
                                    Exercise("m_1", ExerciseType.MULTIPLE_CHOICE, "SOLVE FAST", "What is 27 + 15?", "27 + 15 = ?", options = listOf("42", "41", "39", "44"), correctAnswer = "42", hint = "27 + 10 = 37, then + 5 = 42."),
                                    Exercise("m_2", ExerciseType.MULTIPLE_CHOICE, "MULTIPLY", "What is 7 × 8?", "7 × 8 = ?", options = listOf("56", "54", "48", "64"), correctAnswer = "56"),
                                    Exercise("m_3", ExerciseType.MATCH_PAIRS, "MATCH EQUALS", "Match equivalent fractions", pairs = listOf(
                                        MatchPair("1/2", "50%"),
                                        MatchPair("1/4", "25%"),
                                        MatchPair("3/4", "75%"),
                                        MatchPair("1/5", "20%"),
                                        MatchPair("1", "100%")
                                    )),
                                    Exercise("m_4", ExerciseType.MULTIPLE_CHOICE, "ORDER OF OPS", "Calculate 6 + 3 × 4", "6 + 3 × 4 = ?", options = listOf("18", "36", "24", "13"), correctAnswer = "18", hint = "Multiply first: 3 × 4 = 12, then 6 + 12.")
                                ), xpReward = 15
                            ),
                            PathNodeData(
                                1, "Fractions & %", PathNodeType.PRACTICE,
                                listOf(
                                    Exercise("m_5", ExerciseType.MULTIPLE_CHOICE, "PERCENTAGE", "What is 20% of 150?", "20% × 150", options = listOf("30", "20", "25", "35"), correctAnswer = "30"),
                                    Exercise("m_6", ExerciseType.MULTIPLE_CHOICE, "DIVISION", "What is 96 ÷ 8?", "96 ÷ 8 = ?", options = listOf("12", "11", "14", "16"), correctAnswer = "12")
                                ), xpReward = 20
                            ),
                            PathNodeData(2, "Treasure Chest", PathNodeType.CHEST, emptyList(), rewardGems = 40, xpReward = 10),
                            PathNodeData(
                                3, "Math Champion", PathNodeType.TROPHY,
                                listOf(
                                    Exercise("m_7", ExerciseType.MULTIPLE_CHOICE, "ALGEBRA", "If 2x + 4 = 14, x = ?", "2x + 4 = 14", options = listOf("5", "4", "6", "7"), correctAnswer = "5"),
                                    Exercise("m_8", ExerciseType.MULTIPLE_CHOICE, "SQUARES", "What is 12²?", "12 × 12 = ?", options = listOf("144", "124", "132", "156"), correctAnswer = "144")
                                ), xpReward = 30
                            )
                        )
                    )
                )
            )
        )
    )

    val musicCourse = CourseData(
        id = "music",
        name = "Music",
        nativeSubtitle = "Ear Training, Notes & Piano",
        kind = CourseKind.MUSIC,
        flagCode = "MUSIC",
        locale = Locale.US,
        accentColor = Color(0xFFCE82FF),
        offlineSizeMb = 6,
        sections = listOf(
            SectionData(
                index = 0,
                title = "Section 1",
                scoreRangeLabel = "1 to 15",
                sampleTarget = "♪ C – E – G",
                sampleReading = "Do – Mi – Sol • Major Triad",
                sampleMeaning = "Listen to real synthesized piano tones!",
                mood = PenguinMood.EXCITED,
                units = listOf(
                    UnitData(
                        index = 0,
                        title = "Hear notes & chords",
                        subtitle = "Section 1, Unit 1",
                        accentColor = Color(0xFFCE82FF),
                        accentLipColor = Color(0xFF9C55CC),
                        guidePhrases = listOf(
                            GuidePhrase("C4 – E4 – G4", "Do – Mi – Sol", "Happy Major Triad"),
                            GuidePhrase("C4 – E♭4 – G4", "Do – Me – Sol", "Emotional Minor Triad"),
                            GuidePhrase("8 notes", "Octave", "From C4 (261 Hz) to C5 (523 Hz)")
                        ),
                        nodes = listOf(
                            PathNodeData(
                                0, "Notes & Rhythm", PathNodeType.STAR,
                                listOf(
                                    Exercise("mu_learn1", ExerciseType.LEARN_CARD, "LEARN FIRST • MUSIC", "Major vs Minor & Solfège", "C–E–G (Major)  •  C–E♭–G (Minor)", "C=Do  D=Re  E=Mi  F=Fa  G=Sol", musicFrequenciesHz = listOf(261.63, 329.63, 392.00), musicNoteLabel = "C – E – G", correctAnswer = "Major sounds bright, Minor sounds moody", hint = "Tap listen to hear a bright Major triad before the ear check."),
                                    Exercise(
                                        "mu_1", ExerciseType.MUSIC_NOTE, "EAR TRAINING",
                                        "Listen to this chord. Does it sound bright (Major) or moody (Minor)?",
                                        targetText = "♫ Press play to hear",
                                        musicFrequenciesHz = listOf(261.63, 329.63, 392.00),
                                        musicNoteLabel = "C – E – G",
                                        options = listOf("Major (bright)", "Minor (moody)", "Single note", "Octave jump"),
                                        correctAnswer = "Major (bright)"
                                    ),
                                    Exercise(
                                        "mu_2", ExerciseType.MUSIC_NOTE, "CHORD CHECK",
                                        "Listen to this second chord. Which type is it?",
                                        targetText = "♫ Press play to hear",
                                        musicFrequenciesHz = listOf(261.63, 311.13, 392.00),
                                        musicNoteLabel = "C – E♭ – G",
                                        options = listOf("Minor (moody)", "Major (bright)", "Same pitch", "Descending scale"),
                                        correctAnswer = "Minor (moody)"
                                    ),
                                    Exercise(
                                        "mu_3", ExerciseType.MUSIC_NOTE, "MELODY DIRECTION",
                                        "Are these three notes going UP or DOWN?",
                                        targetText = "♫ Tap to play melody",
                                        musicFrequenciesHz = listOf(261.63, 293.66, 329.63),
                                        musicNoteLabel = "C → D → E",
                                        options = listOf("Going UP", "Going DOWN", "Staying flat"),
                                        correctAnswer = "Going UP"
                                    ),
                                    Exercise(
                                        "mu_4", ExerciseType.MATCH_PAIRS, "SOLFÈGE PAIRS",
                                        "Match note names with solfège",
                                        pairs = listOf(
                                            MatchPair("C", "Do"),
                                            MatchPair("D", "Re"),
                                            MatchPair("E", "Mi"),
                                            MatchPair("F", "Fa"),
                                            MatchPair("G", "Sol")
                                        )
                                    )
                                ), xpReward = 15
                            ),
                            PathNodeData(2, "Treasure Chest", PathNodeType.CHEST, emptyList(), rewardGems = 40, xpReward = 10)
                        )
                    )
                )
            )
        )
    )

    val chessCourse = CourseData(
        id = "chess",
        name = "Chess",
        nativeSubtitle = "Tactics, Forks & Mates",
        kind = CourseKind.CHESS,
        flagCode = "CHESS",
        locale = Locale.US,
        accentColor = Color(0xFF00CD9C),
        offlineSizeMb = 5,
        sections = listOf(
            SectionData(
                index = 0,
                title = "Section 1",
                scoreRangeLabel = "ELO 400+",
                sampleTarget = "♕ Checkmate in 1!",
                sampleReading = "Back-rank & queen tactics",
                sampleMeaning = "Tap the winning square on the board.",
                mood = PenguinMood.COOL,
                units = listOf(
                    UnitData(
                        index = 0,
                        title = "Winning tactics",
                        subtitle = "Section 1, Unit 1",
                        accentColor = Color(0xFF00CD9C),
                        accentLipColor = Color(0xFF009B76),
                        guidePhrases = listOf(
                            GuidePhrase("♖ Back Rank", "Mate", "Rook traps the king on the top row."),
                            GuidePhrase("♕ Capture", "Free Piece", "Always scan for undefended pieces."),
                            GuidePhrase("♘ Fork", "Double Attack", "Knights leap in an L-shape to hit two pieces.")
                        ),
                        nodes = listOf(
                            PathNodeData(
                                0, "Back-Rank Mate", PathNodeType.STAR,
                                listOf(
                                    Exercise("ch_learn1", ExerciseType.LEARN_CARD, "LEARN FIRST • CHESS", "Piece values & Back-Rank mate", "♕ Queen = 9  •  ♖ Rook = 5  •  ♗/♘ = 3", "Back-rank mate traps the King", correctAnswer = "Slide Rook to row 0 to mate", hint = "Always scan for undefended pieces and open top rows."),
                                    Exercise(
                                        "ch_1", ExerciseType.CHESS_PUZZLE, "CHECKMATE IN 1",
                                        "Move the White Rook (♖) to deliver checkmate on the top rank!",
                                        targetText = "Tap the highlighted target square",
                                        chessBoardSize = 5,
                                        chessPieces = listOf(
                                            ChessPiecePlacement(0, 4, "♚", false),
                                            ChessPiecePlacement(1, 3, "♟", false),
                                            ChessPiecePlacement(1, 4, "♟", false),
                                            ChessPiecePlacement(3, 1, "♖", true),
                                            ChessPiecePlacement(4, 3, "♔", true)
                                        ),
                                        chessFromRow = 3,
                                        chessFromCol = 1,
                                        chessTargetRow = 0,
                                        chessTargetCol = 1,
                                        hint = "Slide the rook straight up to the top row (row 0, col 1)!"
                                    ),
                                    Exercise(
                                        "ch_2", ExerciseType.CHESS_PUZZLE, "WIN THE QUEEN",
                                        "Capture the undefended Black Queen (♛) with your White Rook (♖)!",
                                        targetText = "Tap the Black Queen's square",
                                        chessBoardSize = 5,
                                        chessPieces = listOf(
                                            ChessPiecePlacement(0, 4, "♚", false),
                                            ChessPiecePlacement(2, 3, "♛", false),
                                            ChessPiecePlacement(2, 0, "♖", true),
                                            ChessPiecePlacement(4, 1, "♔", true)
                                        ),
                                        chessFromRow = 2,
                                        chessFromCol = 0,
                                        chessTargetRow = 2,
                                        chessTargetCol = 3,
                                        hint = "Rooks capture horizontally along the same rank."
                                    ),
                                    Exercise(
                                        "ch_3", ExerciseType.MULTIPLE_CHOICE, "PIECE VALUES",
                                        "Which chess piece is worth the MOST points (besides the King)?",
                                        targetText = "Standard piece value",
                                        options = listOf("Queen (9)", "Rook (5)", "Bishop (3)", "Knight (3)"),
                                        correctAnswer = "Queen (9)"
                                    )
                                ), xpReward = 20
                            ),
                            PathNodeData(2, "Treasure Chest", PathNodeType.CHEST, emptyList(), rewardGems = 40, xpReward = 10)
                        )
                    )
                )
            )
        )
    )
}
