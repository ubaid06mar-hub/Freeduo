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
    val mathCourse: CourseData = CourseGenerator.buildQuizSubjectCourse(
        id = "math",
        name = "Math",
        subtitle = "Mental Math, Fractions & Algebra",
        flagCode = "MATH",
        accentColor = Color(0xFF25B4F7),
        kind = CourseKind.MATH,
        topics = listOf(
            "Addition & Subtraction" to listOf(
                Triple("What is 27 + 15?", "42", listOf("41", "39", "44")),
                Triple("What is 64 - 28?", "36", listOf("34", "38", "46")),
                Triple("What is 49 + 36?", "85", listOf("84", "75", "86")),
                Triple("What is 100 - 37?", "63", listOf("67", "73", "53")),
                Triple("What is 83 + 19?", "102", listOf("92", "101", "112")),
                Triple("What is 145 - 58?", "87", listOf("83", "97", "77")),
                Triple("What is 76 + 48?", "124", listOf("114", "126", "122")),
                Triple("What is 200 - 126?", "74", listOf("84", "76", "64"))
            ),
            "Multiplication & Division" to listOf(
                Triple("What is 7 × 8?", "56", listOf("54", "48", "64")),
                Triple("What is 9 × 6?", "54", listOf("56", "45", "63")),
                Triple("What is 12 × 7?", "84", listOf("72", "82", "94")),
                Triple("What is 96 ÷ 8?", "12", listOf("11", "14", "16")),
                Triple("What is 15 × 6?", "90", listOf("85", "95", "80")),
                Triple("What is 144 ÷ 12?", "12", listOf("11", "13", "14")),
                Triple("What is 25 × 8?", "200", listOf("180", "225", "160")),
                Triple("What is 135 ÷ 9?", "15", listOf("14", "16", "13"))
            ),
            "Fractions & Percents" to listOf(
                Triple("What percent is 1/2?", "50%", listOf("25%", "40%", "60%")),
                Triple("What percent is 1/4?", "25%", listOf("20%", "30%", "40%")),
                Triple("What percent is 3/4?", "75%", listOf("65%", "80%", "70%")),
                Triple("What is 20% of 150?", "30", listOf("20", "25", "35")),
                Triple("What is 1/2 + 1/4?", "3/4", listOf("2/6", "1/3", "1")),
                Triple("What is 10% of 340?", "34", listOf("3.4", "30", "44")),
                Triple("Which is larger: 2/3 or 3/5?", "2/3", listOf("3/5", "Equal", "Cannot tell")),
                Triple("What is 25% of 80?", "20", listOf("15", "25", "40"))
            ),
            "Order of Ops & Powers" to listOf(
                Triple("Calculate 6 + 3 × 4", "18", listOf("36", "24", "13")),
                Triple("What is 12²?", "144", listOf("124", "132", "156")),
                Triple("What is 2⁵?", "32", listOf("10", "16", "64")),
                Triple("Square root of 81?", "9", listOf("8", "7", "10")),
                Triple("Calculate (5 + 3) × 6", "48", listOf("23", "38", "42")),
                Triple("What is 9² - 1?", "80", listOf("82", "17", "79")),
                Triple("What is 3³?", "27", listOf("9", "18", "81")),
                Triple("Calculate 20 - 12 ÷ 4", "17", listOf("2", "16", "14"))
            ),
            "Pre-Algebra" to listOf(
                Triple("If 2x + 4 = 14, x = ?", "5", listOf("4", "6", "7")),
                Triple("If 3x = 27, x = ?", "9", listOf("8", "7", "6")),
                Triple("If x - 9 = 16, x = ?", "25", listOf("7", "24", "26")),
                Triple("If x / 4 = 7, x = ?", "28", listOf("11", "24", "32")),
                Triple("Solve: 5x - 10 = 15", "5", listOf("3", "4", "6")),
                Triple("Slope in y = 4x + 2?", "4", listOf("2", "6", "x")),
                Triple("y-intercept in y = 3x + 7?", "7", listOf("3", "10", "0")),
                Triple("Simplify: 4a + 2a - a", "5a", listOf("6a", "7a", "3a"))
            ),
            "Geometry" to listOf(
                Triple("Degrees inside any triangle?", "180°", listOf("90°", "360°", "270°")),
                Triple("Area of 8 × 5 rectangle?", "40", listOf("26", "13", "45")),
                Triple("Perimeter of square side 7?", "28", listOf("49", "14", "21")),
                Triple("Degrees in a full circle?", "360°", listOf("180°", "90°", "270°")),
                Triple("Right angle measures?", "90°", listOf("45°", "60°", "120°")),
                Triple("Area of triangle (b=10, h=6)?", "30", listOf("60", "16", "40")),
                Triple("Sides on an octagon?", "8", listOf("6", "7", "10")),
                Triple("Volume of cube with side 3?", "27", listOf("9", "18", "12"))
            )
        )
    )

    val musicCourse: CourseData = CourseData(
        id = "music",
        name = "Music",
        nativeSubtitle = "Ear Training, Chords & Intervals",
        kind = CourseKind.MUSIC,
        flagCode = "MUSIC",
        locale = Locale.US,
        accentColor = Color(0xFF9F70E0),
        offlineSizeMb = 6,
        sections = listOf(
            SectionData(
                index = 0,
                title = "Section 1",
                scoreRangeLabel = "Chords",
                sampleTarget = "♪ C – E – G",
                sampleReading = "Major & Minor Triads",
                sampleMeaning = "Listen to real piano chords.",
                mood = PenguinMood.EXCITED,
                units = listOf(
                    UnitData(
                        index = 0,
                        title = "Major & Minor Chords",
                        subtitle = "Section 1 • 3 unique lessons",
                        accentColor = Color(0xFF9F70E0),
                        accentLipColor = Color(0xFF7B4EC0),
                        guidePhrases = listOf(
                            GuidePhrase("C–E–G", "Major Triad", "Bright, happy sound"),
                            GuidePhrase("C–E♭–G", "Minor Triad", "Moody, thoughtful sound"),
                            GuidePhrase("C–D–E–F–G", "Solfège", "Do – Re – Mi – Fa – Sol")
                        ),
                        nodes = listOf(
                            PathNodeData(
                                0, "Major vs Minor", PathNodeType.STAR,
                                listOf(
                                    Exercise("mu_s0_l0", ExerciseType.LEARN_CARD, "LEARN • TRIADS", "A C Major triad has 3 notes stacked brightly.", "C – E – G", "Do – Mi – Sol", musicFrequenciesHz = listOf(261.63, 329.63, 392.00), musicNoteLabel = "C – E – G", correctAnswer = "Major sounds bright"),
                                    Exercise("mu_s0_q1", ExerciseType.MUSIC_NOTE, "EAR CHECK", "Does this C–E–G chord sound Major or Minor?", "Listen closely", musicFrequenciesHz = listOf(261.63, 329.63, 392.00), musicNoteLabel = "C – E – G", options = listOf("Major (bright)", "Minor (moody)", "Single note", "Octave"), correctAnswer = "Major (bright)"),
                                    Exercise("mu_s0_l1", ExerciseType.LEARN_CARD, "LEARN • TRIADS", "Lowering the middle note by 1 semitone makes it Minor.", "C – E♭ – G", "Do – Me – Sol", musicFrequenciesHz = listOf(261.63, 311.13, 392.00), musicNoteLabel = "C – E♭ – G", correctAnswer = "Minor sounds moody"),
                                    Exercise("mu_s0_q2", ExerciseType.MUSIC_NOTE, "EAR CHECK", "Identify this chord: C – E♭ – G", "Listen closely", musicFrequenciesHz = listOf(261.63, 311.13, 392.00), musicNoteLabel = "C – E♭ – G", options = listOf("Minor (moody)", "Major (bright)", "Going UP", "Flat line"), correctAnswer = "Minor (moody)")
                                ), xpReward = 15
                            ),
                            PathNodeData(
                                1, "Melody Direction", PathNodeType.AUDIO,
                                listOf(
                                    Exercise("mu_s0_n1_l", ExerciseType.LEARN_CARD, "LEARN • MELODY", "Ascending melodies step higher in pitch.", "C → D → E", "Do → Re → Mi", musicFrequenciesHz = listOf(261.63, 293.66, 329.63), musicNoteLabel = "C → D → E", correctAnswer = "Going UP"),
                                    Exercise("mu_s0_n1_q1", ExerciseType.MUSIC_NOTE, "EAR CHECK", "Are these notes going UP or DOWN?", "Listen to the phrase", musicFrequenciesHz = listOf(261.63, 293.66, 329.63), musicNoteLabel = "C → D → E", options = listOf("Going UP", "Going DOWN", "Staying flat"), correctAnswer = "Going UP"),
                                    Exercise("mu_s0_n1_q2", ExerciseType.MUSIC_NOTE, "EAR CHECK", "Now listen to G → F → E. Direction?", "Listen closely", musicFrequenciesHz = listOf(392.00, 349.23, 329.63), musicNoteLabel = "G → F → E", options = listOf("Going DOWN", "Going UP", "Repeating"), correctAnswer = "Going DOWN")
                                ), xpReward = 15
                            ),
                            PathNodeData(2, "Treasure Chest", PathNodeType.CHEST, emptyList(), rewardGems = 40, xpReward = 10),
                            PathNodeData(
                                3, "Solfège Mastery", PathNodeType.TROPHY,
                                listOf(
                                    Exercise("mu_s0_tr_l", ExerciseType.LEARN_CARD, "LEARN • SOLFÈGE", "Standard note syllables", "C=Do • D=Re • E=Mi • F=Fa • G=Sol", "First 5 notes of C major", correctAnswer = "Do Re Mi Fa Sol"),
                                    Exercise("mu_s0_tr_m", ExerciseType.MATCH_PAIRS, "SOLFÈGE PAIRS", "Match letters with solfège", pairs = listOf(
                                        MatchPair("C", "Do"), MatchPair("D", "Re"), MatchPair("E", "Mi"), MatchPair("F", "Fa"), MatchPair("G", "Sol")
                                    ))
                                ), xpReward = 30
                            )
                        )
                    )
                )
            ),
            SectionData(
                index = 1,
                title = "Section 2",
                scoreRangeLabel = "Intervals",
                sampleTarget = "♪ C → G (5th)",
                sampleReading = "Octaves, Fifths & Rhythm",
                sampleMeaning = "Spot distance between notes.",
                mood = PenguinMood.STUDY,
                units = listOf(
                    UnitData(
                        index = 0,
                        title = "Intervals & Rhythm",
                        subtitle = "Section 2 • Ear Training",
                        accentColor = Color(0xFF25B4F7),
                        accentLipColor = Color(0xFF1591CC),
                        guidePhrases = listOf(
                            GuidePhrase("C4 → C5", "Octave", "Frequency doubles (261 Hz → 523 Hz)"),
                            GuidePhrase("C → G", "Perfect 5th", "Strong open sound"),
                            GuidePhrase("4/4 Time", "Common Time", "4 quarter-note beats per bar")
                        ),
                        nodes = listOf(
                            PathNodeData(
                                0, "Fifths & Octaves", PathNodeType.STAR,
                                listOf(
                                    Exercise("mu_s1_l1", ExerciseType.LEARN_CARD, "LEARN • INTERVALS", "An Octave doubles the exact pitch frequency.", "C4 → C5", "261 Hz → 523 Hz", musicFrequenciesHz = listOf(261.63, 523.25), musicNoteLabel = "Octave", correctAnswer = "8 notes apart"),
                                    Exercise("mu_s1_q1", ExerciseType.MUSIC_NOTE, "EAR CHECK", "This wide jump sounds identical yet higher. What is it?", "Listen", musicFrequenciesHz = listOf(261.63, 523.25), musicNoteLabel = "C4 → C5", options = listOf("Octave", "Half step", "Minor 2nd", "Unison"), correctAnswer = "Octave"),
                                    Exercise("mu_s1_l2", ExerciseType.LEARN_CARD, "LEARN • INTERVALS", "A Perfect 5th spans 5 letter notes (C to G).", "C → G", "7 semitones", musicFrequenciesHz = listOf(261.63, 392.00), musicNoteLabel = "Perfect 5th", correctAnswer = "Strong hero-theme leap"),
                                    Exercise("mu_s1_q2", ExerciseType.MULTIPLE_CHOICE, "THEORY CHECK", "How many semitones are in a Perfect 5th?", "Interval distance", options = listOf("7", "5", "12", "3"), correctAnswer = "7")
                                ), xpReward = 20
                            ),
                            PathNodeData(
                                1, "Rhythm & Tempo", PathNodeType.BOOK,
                                listOf(
                                    Exercise("mu_s1_n1_l", ExerciseType.LEARN_CARD, "LEARN • RHYTHM", "BPM measures Beats Per Minute.", "120 BPM", "2 beats every second", correctAnswer = "Tempo speed"),
                                    Exercise("mu_s1_n1_q1", ExerciseType.MULTIPLE_CHOICE, "RHYTHM", "How many beats per bar in 3/4 waltz time?", "Time signature", options = listOf("3", "4", "6", "2"), correctAnswer = "3"),
                                    Exercise("mu_s1_n1_q2", ExerciseType.MULTIPLE_CHOICE, "RHYTHM", "Two eighth notes equal how many quarter notes?", "Note values", options = listOf("1", "2", "4", "1/2"), correctAnswer = "1")
                                ), xpReward = 20
                            ),
                            PathNodeData(2, "Treasure Chest", PathNodeType.CHEST, emptyList(), rewardGems = 45, xpReward = 10),
                            PathNodeData(
                                3, "Theory Trophy", PathNodeType.TROPHY,
                                listOf(
                                    Exercise("mu_s1_tr_m", ExerciseType.MATCH_PAIRS, "MUSIC MATCH", "Match terms to definitions", pairs = listOf(
                                        MatchPair("BPM", "Tempo speed"), MatchPair("Octave", "8 notes apart"), MatchPair("4/4", "4 beats/bar"), MatchPair("Forte (f)", "Play loud")
                                    ))
                                ), xpReward = 30
                            )
                        )
                    )
                )
            )
        )
    )

    val chessCourse: CourseData = CourseData(
        id = "chess",
        name = "Chess",
        nativeSubtitle = "Tactics, Forks & Mates",
        kind = CourseKind.CHESS,
        flagCode = "CHESS",
        locale = Locale.US,
        accentColor = Color(0xFF0FD1A4),
        offlineSizeMb = 5,
        sections = listOf(
            SectionData(
                index = 0,
                title = "Section 1",
                scoreRangeLabel = "Tactics I",
                sampleTarget = "♖ Back-Rank Mate",
                sampleReading = "Mates & Captures",
                sampleMeaning = "Solve unique tactical boards.",
                mood = PenguinMood.COOL,
                units = listOf(
                    UnitData(
                        index = 0,
                        title = "Rook & Queen Tactics",
                        subtitle = "Section 1 • 4 unique boards",
                        accentColor = Color(0xFF0FD1A4),
                        accentLipColor = Color(0xFF099F7D),
                        guidePhrases = listOf(
                            GuidePhrase("♖ Back Rank", "Mate", "Rook traps the king on the top row."),
                            GuidePhrase("♕ Capture", "Free Piece", "Always scan for undefended pieces."),
                            GuidePhrase("♘ Fork", "Double Attack", "Knights hit two pieces at once.")
                        ),
                        nodes = listOf(
                            PathNodeData(
                                0, "Back-Rank Mate", PathNodeType.STAR,
                                listOf(
                                    Exercise("ch_s0_l1", ExerciseType.LEARN_CARD, "LEARN • CHESS", "A Back-Rank Mate traps the King behind its own pawns.", "Slide Rook to Row 0", "File b, top rank", correctAnswer = "White Rook checks King"),
                                    Exercise(
                                        "ch_s0_p1", ExerciseType.CHESS_PUZZLE, "CHECKMATE IN 1",
                                        "Move the White Rook (♖) straight up to deliver checkmate!",
                                        targetText = "Tap row 0, column 1",
                                        chessBoardSize = 5,
                                        chessPieces = listOf(
                                            ChessPiecePlacement(0, 4, "♚", false),
                                            ChessPiecePlacement(1, 3, "♟", false),
                                            ChessPiecePlacement(1, 4, "♟", false),
                                            ChessPiecePlacement(3, 1, "♖", true),
                                            ChessPiecePlacement(4, 3, "♔", true)
                                        ),
                                        chessFromRow = 3, chessFromCol = 1, chessTargetRow = 0, chessTargetCol = 1,
                                        hint = "Slide the rook straight up to the top row (row 0, col 1)."
                                    )
                                ), xpReward = 20
                            ),
                            PathNodeData(
                                1, "Win the Queen", PathNodeType.PRACTICE,
                                listOf(
                                    Exercise("ch_s0_l2", ExerciseType.LEARN_CARD, "LEARN • CHESS", "Always scan for undefended high-value pieces.", "♕ Queen = 9 pts", "Highest value after King", correctAnswer = "Capture along ranks & files"),
                                    Exercise(
                                        "ch_s0_p2", ExerciseType.CHESS_PUZZLE, "WIN MATERIAL",
                                        "Capture the undefended Black Queen (♛) with your Rook!",
                                        targetText = "Tap the Black Queen's square",
                                        chessBoardSize = 5,
                                        chessPieces = listOf(
                                            ChessPiecePlacement(0, 4, "♚", false),
                                            ChessPiecePlacement(2, 3, "♛", false),
                                            ChessPiecePlacement(2, 0, "♖", true),
                                            ChessPiecePlacement(4, 1, "♔", true)
                                        ),
                                        chessFromRow = 2, chessFromCol = 0, chessTargetRow = 2, chessTargetCol = 3,
                                        hint = "Rooks capture horizontally along the same rank."
                                    )
                                ), xpReward = 20
                            ),
                            PathNodeData(2, "Treasure Chest", PathNodeType.CHEST, emptyList(), rewardGems = 45, xpReward = 10),
                            PathNodeData(
                                3, "Piece Values", PathNodeType.TROPHY,
                                listOf(
                                    Exercise("ch_s0_l3", ExerciseType.LEARN_CARD, "LEARN • VALUES", "Standard chess piece point values", "♕=9 • ♖=5 • ♗/♘=3 • ♙=1", "Higher value = stronger piece", correctAnswer = "Queen is worth 9 pawns"),
                                    Exercise("ch_s0_m1", ExerciseType.MATCH_PAIRS, "MATCH VALUES", "Match each piece to its points", pairs = listOf(
                                        MatchPair("Queen (♕)", "9 points"), MatchPair("Rook (♖)", "5 points"), MatchPair("Bishop (♗)", "3 points"), MatchPair("Pawn (♙)", "1 point")
                                    ))
                                ), xpReward = 30
                            )
                        )
                    )
                )
            ),
            SectionData(
                index = 1,
                title = "Section 2",
                scoreRangeLabel = "Tactics II",
                sampleTarget = "♘ Knight Forks",
                sampleReading = "Diagonals & L-Shapes",
                sampleMeaning = "Spot double attacks & skewers.",
                mood = PenguinMood.STUDY,
                units = listOf(
                    UnitData(
                        index = 0,
                        title = "Bishops, Knights & Promotion",
                        subtitle = "Section 2 • 3 unique puzzles",
                        accentColor = Color(0xFFFFC928),
                        accentLipColor = Color(0xFFD69F00),
                        guidePhrases = listOf(
                            GuidePhrase("♗ Diagonal", "Capture", "Bishops glide diagonally forever."),
                            GuidePhrase("♘ L-Shape", "Fork", "Knights jump over other pieces."),
                            GuidePhrase("♙ Promotion", "New Queen", "Reaching the far rank promotes a pawn!")
                        ),
                        nodes = listOf(
                            PathNodeData(
                                0, "Bishop Snipe", PathNodeType.STAR,
                                listOf(
                                    Exercise("ch_s1_l1", ExerciseType.LEARN_CARD, "LEARN • BISHOP", "Bishops slide diagonally to attack far targets.", "♗ Diagonal attack", "Stay on one square color", correctAnswer = "Snipe the Black Rook"),
                                    Exercise(
                                        "ch_s1_p1", ExerciseType.CHESS_PUZZLE, "DIAGONAL WIN",
                                        "Capture the Black Rook (♜) diagonally with your Bishop!",
                                        targetText = "Tap the Black Rook",
                                        chessBoardSize = 5,
                                        chessPieces = listOf(
                                            ChessPiecePlacement(0, 0, "♚", false),
                                            ChessPiecePlacement(1, 3, "♜", false),
                                            ChessPiecePlacement(3, 1, "♗", true),
                                            ChessPiecePlacement(4, 4, "♔", true)
                                        ),
                                        chessFromRow = 3, chessFromCol = 1, chessTargetRow = 1, chessTargetCol = 3,
                                        hint = "Move up-right 2 squares on the diagonal."
                                    )
                                ), xpReward = 20
                            ),
                            PathNodeData(
                                1, "Pawn Promotion", PathNodeType.PRACTICE,
                                listOf(
                                    Exercise("ch_s1_l2", ExerciseType.LEARN_CARD, "LEARN • ENDGAME", "A Pawn reaching the top rank promotes into a Queen!", "♙ → ♕", "Huge endgame win", correctAnswer = "Push straight to row 0"),
                                    Exercise(
                                        "ch_s1_p2", ExerciseType.CHESS_PUZZLE, "PROMOTE NOW",
                                        "Push your White Pawn (♙) forward to promote to a Queen!",
                                        targetText = "Tap the top square (row 0, col 2)",
                                        chessBoardSize = 5,
                                        chessPieces = listOf(
                                            ChessPiecePlacement(0, 4, "♚", false),
                                            ChessPiecePlacement(1, 2, "♙", true),
                                            ChessPiecePlacement(4, 1, "♔", true)
                                        ),
                                        chessFromRow = 1, chessFromCol = 2, chessTargetRow = 0, chessTargetCol = 2,
                                        hint = "Step straight up one square to row 0."
                                    )
                                ), xpReward = 25
                            ),
                            PathNodeData(2, "Treasure Chest", PathNodeType.CHEST, emptyList(), rewardGems = 45, xpReward = 10),
                            PathNodeData(
                                3, "Knight Fork", PathNodeType.TROPHY,
                                listOf(
                                    Exercise("ch_s1_l3", ExerciseType.LEARN_CARD, "LEARN • FORK", "Knights move in an L-shape and can jump over pieces.", "2 + 1 L-Shape", "Hits King & Rook together", correctAnswer = "Jump to row 2, col 2"),
                                    Exercise(
                                        "ch_s1_p3", ExerciseType.CHESS_PUZZLE, "ROYAL FORK",
                                        "Jump your Knight (♘) to fork the Black King and Rook!",
                                        targetText = "Tap row 2, column 2",
                                        chessBoardSize = 5,
                                        chessPieces = listOf(
                                            ChessPiecePlacement(0, 1, "♚", false),
                                            ChessPiecePlacement(0, 3, "♜", false),
                                            ChessPiecePlacement(3, 0, "♘", true),
                                            ChessPiecePlacement(4, 4, "♔", true)
                                        ),
                                        chessFromRow = 3, chessFromCol = 0, chessTargetRow = 2, chessTargetCol = 2,
                                        hint = "Jump 2 right and 1 up to attack both (0,1) and (0,3)!"
                                    )
                                ), xpReward = 35
                            )
                        )
                    )
                )
            )
        )
    )
}
