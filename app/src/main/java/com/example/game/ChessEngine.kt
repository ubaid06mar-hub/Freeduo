package com.example.game

import androidx.compose.ui.graphics.Color
import kotlin.math.abs
import kotlin.random.Random

enum class PieceType(val value: Int, val whiteGlyph: String, val blackGlyph: String) {
    PAWN(100, "♙", "♟"),
    KNIGHT(320, "♘", "♞"),
    BISHOP(330, "♗", "♝"),
    ROOK(500, "♖", "♜"),
    QUEEN(900, "♕", "♛"),
    KING(20000, "♔", "♚")
}

data class ChessPiece(val type: PieceType, val isWhite: Boolean) {
    val glyph: String get() = if (isWhite) type.whiteGlyph else type.blackGlyph
}

data class ChessMove(
    val fromRow: Int,
    val fromCol: Int,
    val toRow: Int,
    val toCol: Int,
    val promotion: PieceType? = null
)

data class ChessBotProfile(
    val id: String,
    val name: String,
    val elo: Int,
    val title: String,
    val badgeColor: Color,
    val hat: String,
    val depth: Int,
    val randomness: Float,
    val introLine: String,
    val onMoveLines: List<String>,
    val onCaptureLines: List<String>,
    val onPlayerCaptureLines: List<String>,
    val onCheckLines: List<String>,
    val onWinLine: String,
    val onLoseLine: String
)

object ChessBots {
    val all: List<ChessBotProfile> = listOf(
        ChessBotProfile(
            id = "waddles",
            name = "Waddles",
            elo = 400,
            title = "Sleepy Chick",
            badgeColor = Color(0xFF58CC02),
            hat = "beanie",
            depth = 1,
            randomness = 0.85f,
            introLine = "Hi! I like pushing pawns and taking naps. Be gentle!",
            onMoveLines = listOf("Ooh, this piece looks cozy here!", "Boop!", "Wait... is that legal? Yay!", "Waddle waddle..."),
            onCaptureLines = listOf("Nom nom! I took your shiny piece!", "Oops, did I just grab that?!"),
            onPlayerCaptureLines = listOf("Whoa, nice move!", "Hey! My little guy!", "You're super good at this!"),
            onCheckLines = listOf("Eek! Check?!", "My king is chilly!"),
            onWinLine = "Hehe, I accidentally won! Rematch?",
            onLoseLine = "Yay! You beat me! That was so fun!"
        ),
        ChessBotProfile(
            id = "chilly",
            name = "Chilly",
            elo = 750,
            title = "Snack Hunter",
            badgeColor = Color(0xFF1CB0F6),
            hat = "scarf",
            depth = 1,
            randomness = 0.42f,
            introLine = "If you leave a piece hanging, I WILL eat it like fish!",
            onMoveLines = listOf("Hmm, eyeing your center.", "Watch this slide!", "Calculated... mostly.", "Stay frosty!"),
            onCaptureLines = listOf("YOINK! Free snacks!", "Should've guarded that one!", "Chomp! Thanks for the piece!"),
            onPlayerCaptureLines = listOf("Hey, no fair — that was mine!", "Wait, I didn't see that!", "Okay, okay, respect."),
            onCheckLines = listOf("CHECK! Feeling the breeze?", "Brrr! Your king looks nervous!"),
            onWinLine = "Frozen solid! Want another round?",
            onLoseLine = "Whoa, I got totally outplayed! Ice cold!"
        ),
        ChessBotProfile(
            id = "rookie",
            name = "Rook-ie",
            elo = 1100,
            title = "Castle Guard",
            badgeColor = Color(0xFFFFC800),
            hat = "sunglasses",
            depth = 1,
            randomness = 0.14f,
            introLine = "Solid fundamentals, zero blunders... well, maybe one.",
            onMoveLines = listOf("Controlling the center.", "Developing with tempo.", "Keep your king safe!", "Classic arctic line."),
            onCaptureLines = listOf("That trades nicely for me.", "Material is king!", "Clean capture."),
            onPlayerCaptureLines = listOf("Sharp tactic! Didn't love that.", "Good eye — I owe you one.", "Fair trade... maybe."),
            onCheckLines = listOf("Check! Mind the open file.", "Knock knock — check!"),
            onWinLine = "GG! Strong discipline wins games.",
            onLoseLine = "Impressive tactics! You're leveling up fast."
        ),
        ChessBotProfile(
            id = "frostbite",
            name = "Frostbite",
            elo = 1500,
            title = "Tactical Shark",
            badgeColor = Color(0xFFA56EFF),
            hat = "sunglasses",
            depth = 2,
            randomness = 0.04f,
            introLine = "I calculate two steps ahead and never lose my cool.",
            onMoveLines = listOf("Tightening the position.", "That square belongs to me now.", "Do you see the threat?", "Tick tock..."),
            onCaptureLines = listOf("Precision capture.", "Your defense cracked right there.", "Too slow to guard that!"),
            onPlayerCaptureLines = listOf("Wait... decent move.", "Not bad for a warm-blooded player.", "I'll get that back with interest."),
            onCheckLines = listOf("CHECK. Run while you can.", "The storm is closing in!"),
            onWinLine = "Checkmate. The ice age has arrived.",
            onLoseLine = "Whoa... genuine respect. You cracked my defense!"
        ),
        ChessBotProfile(
            id = "gm_pengo",
            name = "GM Pengo",
            elo = 1900,
            title = "Arctic Legend",
            badgeColor = Color(0xFFFF4B4B),
            hat = "crown",
            depth = 3,
            randomness = 0.01f,
            introLine = "Bow before the Crown. Show me your sharpest chess!",
            onMoveLines = listOf("Optimal.", "A quiet killer move.", "Every square obeys me.", "Read my position if you dare."),
            onCaptureLines = listOf("Inevitable.", "Removed from the board.", "Thanks for the endgame advantage."),
            onPlayerCaptureLines = listOf("...Interesting.", "A rare accurate strike!", "You earned my full attention."),
            onCheckLines = listOf("CHECK. Step aside.", "Your king has few squares left."),
            onWinLine = "Flawless victory. Train and return!",
            onLoseLine = "UNBELIEVABLE! A new Grandmaster rises!"
        )
    )
}

enum class ChessGameResult { ONGOING, WHITE_WIN, BLACK_WIN, STALEMATE }

data class ChessState(
    val board: Array<Array<ChessPiece?>>,
    val whiteToMove: Boolean = true,
    val lastMove: ChessMove? = null,
    val whiteCaptured: List<ChessPiece> = emptyList(),
    val blackCaptured: List<ChessPiece> = emptyList(),
    val moveCount: Int = 0
) {
    override fun equals(other: Any?): Boolean = other is ChessState &&
        whiteToMove == other.whiteToMove &&
        lastMove == other.lastMove &&
        moveCount == other.moveCount &&
        board.contentDeepEquals(other.board)

    override fun hashCode(): Int = board.contentDeepHashCode() * 31 + moveCount

    companion object {
        fun initial(): ChessState {
            val b = Array(8) { Array<ChessPiece?>(8) { null } }
            val back = listOf(
                PieceType.ROOK, PieceType.KNIGHT, PieceType.BISHOP, PieceType.QUEEN,
                PieceType.KING, PieceType.BISHOP, PieceType.KNIGHT, PieceType.ROOK
            )
            for (c in 0..7) {
                b[0][c] = ChessPiece(back[c], isWhite = false)
                b[1][c] = ChessPiece(PieceType.PAWN, isWhite = false)
                b[6][c] = ChessPiece(PieceType.PAWN, isWhite = true)
                b[7][c] = ChessPiece(back[c], isWhite = true)
            }
            return ChessState(board = b)
        }
    }
}

object ChessEngine {
    private val pawnTable = arrayOf(
        intArrayOf(0, 0, 0, 0, 0, 0, 0, 0),
        intArrayOf(50, 50, 50, 50, 50, 50, 50, 50),
        intArrayOf(10, 10, 20, 30, 30, 20, 10, 10),
        intArrayOf(5, 5, 10, 25, 25, 10, 5, 5),
        intArrayOf(0, 0, 0, 24, 24, 0, 0, 0),
        intArrayOf(5, -5, -10, 0, 0, -10, -5, 5),
        intArrayOf(5, 10, 10, -20, -20, 10, 10, 5),
        intArrayOf(0, 0, 0, 0, 0, 0, 0, 0)
    )

    private val knightTable = arrayOf(
        intArrayOf(-50, -40, -30, -30, -30, -30, -40, -50),
        intArrayOf(-40, -20, 0, 0, 0, 0, -20, -40),
        intArrayOf(-30, 0, 15, 20, 20, 15, 0, -30),
        intArrayOf(-30, 5, 20, 25, 25, 20, 5, -30),
        intArrayOf(-30, 0, 20, 25, 25, 20, 0, -30),
        intArrayOf(-30, 5, 15, 20, 20, 15, 5, -30),
        intArrayOf(-40, -20, 0, 5, 5, 0, -20, -40),
        intArrayOf(-50, -40, -30, -30, -30, -30, -40, -50)
    )

    private val centerBonus = arrayOf(
        intArrayOf(-20, -10, -10, -10, -10, -10, -10, -20),
        intArrayOf(-10, 0, 0, 0, 0, 0, 0, -10),
        intArrayOf(-10, 0, 10, 12, 12, 10, 0, -10),
        intArrayOf(-10, 5, 12, 18, 18, 12, 5, -10),
        intArrayOf(-10, 0, 12, 18, 18, 12, 0, -10),
        intArrayOf(-10, 5, 10, 12, 12, 10, 5, -10),
        intArrayOf(-10, 0, 0, 0, 0, 0, 0, -10),
        intArrayOf(-20, -10, -10, -10, -10, -10, -10, -20)
    )

    fun copyBoard(board: Array<Array<ChessPiece?>>): Array<Array<ChessPiece?>> =
        Array(8) { r -> board[r].copyOf() }

    fun applyMove(state: ChessState, move: ChessMove): ChessState {
        val b = copyBoard(state.board)
        val moving = b[move.fromRow][move.fromCol] ?: return state
        val captured = b[move.toRow][move.toCol]
        val finalPiece = when {
            move.promotion != null -> ChessPiece(move.promotion, moving.isWhite)
            moving.type == PieceType.PAWN && (move.toRow == 0 || move.toRow == 7) -> ChessPiece(PieceType.QUEEN, moving.isWhite)
            else -> moving
        }
        b[move.fromRow][move.fromCol] = null
        b[move.toRow][move.toCol] = finalPiece
        val wc = if (captured != null && moving.isWhite) state.whiteCaptured + captured else state.whiteCaptured
        val bc = if (captured != null && !moving.isWhite) state.blackCaptured + captured else state.blackCaptured
        return ChessState(
            board = b,
            whiteToMove = !state.whiteToMove,
            lastMove = move,
            whiteCaptured = wc,
            blackCaptured = bc,
            moveCount = state.moveCount + 1
        )
    }

    fun legalMoves(state: ChessState, forWhite: Boolean = state.whiteToMove): List<ChessMove> {
        val pseudo = mutableListOf<ChessMove>()
        for (r in 0..7) {
            for (c in 0..7) {
                val p = state.board[r][c] ?: continue
                if (p.isWhite != forWhite) continue
                pseudo += pseudoMovesForPiece(state.board, r, c, p)
            }
        }
        return pseudo.filter { mv ->
            val nextBoard = copyBoard(state.board)
            val moving = nextBoard[mv.fromRow][mv.fromCol]
            nextBoard[mv.fromRow][mv.fromCol] = null
            nextBoard[mv.toRow][mv.toCol] = moving
            !isKingInCheck(nextBoard, forWhite)
        }
    }

    fun legalMovesFrom(state: ChessState, row: Int, col: Int): List<ChessMove> {
        val p = state.board[row][col] ?: return emptyList()
        if (p.isWhite != state.whiteToMove) return emptyList()
        return legalMoves(state, p.isWhite).filter { it.fromRow == row && it.fromCol == col }
    }

    fun isKingInCheck(board: Array<Array<ChessPiece?>>, whiteKing: Boolean): Boolean {
        var kr = -1
        var kc = -1
        for (r in 0..7) for (c in 0..7) {
            val p = board[r][c]
            if (p != null && p.type == PieceType.KING && p.isWhite == whiteKing) {
                kr = r; kc = c
            }
        }
        if (kr == -1) return true
        return isSquareAttacked(board, kr, kc, byWhite = !whiteKing)
    }

    fun gameResult(state: ChessState): ChessGameResult {
        val moves = legalMoves(state, state.whiteToMove)
        if (moves.isNotEmpty()) return ChessGameResult.ONGOING
        return if (isKingInCheck(state.board, state.whiteToMove)) {
            if (state.whiteToMove) ChessGameResult.BLACK_WIN else ChessGameResult.WHITE_WIN
        } else ChessGameResult.STALEMATE
    }

    fun materialAdvantageWhite(state: ChessState): Int {
        var score = 0
        for (r in 0..7) for (c in 0..7) {
            val p = state.board[r][c] ?: continue
            if (p.type == PieceType.KING) continue
            score += if (p.isWhite) p.type.value / 100 else -(p.type.value / 100)
        }
        return score
    }

    private fun isSquareAttacked(board: Array<Array<ChessPiece?>>, row: Int, col: Int, byWhite: Boolean): Boolean {
        // Pawns
        val pawnRow = if (byWhite) row + 1 else row - 1
        if (pawnRow in 0..7) {
            for (dc in listOf(-1, 1)) {
                val pc = col + dc
                if (pc in 0..7) {
                    val p = board[pawnRow][pc]
                    if (p != null && p.isWhite == byWhite && p.type == PieceType.PAWN) return true
                }
            }
        }
        // Knights
        val kMoves = listOf(-2 to -1, -2 to 1, -1 to -2, -1 to 2, 1 to -2, 1 to 2, 2 to -1, 2 to 1)
        for ((dr, dc) in kMoves) {
            val nr = row + dr; val nc = col + dc
            if (nr in 0..7 && nc in 0..7) {
                val p = board[nr][nc]
                if (p != null && p.isWhite == byWhite && p.type == PieceType.KNIGHT) return true
            }
        }
        // Kings
        for (dr in -1..1) for (dc in -1..1) {
            if (dr == 0 && dc == 0) continue
            val nr = row + dr; val nc = col + dc
            if (nr in 0..7 && nc in 0..7) {
                val p = board[nr][nc]
                if (p != null && p.isWhite == byWhite && p.type == PieceType.KING) return true
            }
        }
        // Orthogonal (Rook / Queen)
        val orth = listOf(-1 to 0, 1 to 0, 0 to -1, 0 to 1)
        for ((dr, dc) in orth) {
            var nr = row + dr; var nc = col + dc
            while (nr in 0..7 && nc in 0..7) {
                val p = board[nr][nc]
                if (p != null) {
                    if (p.isWhite == byWhite && (p.type == PieceType.ROOK || p.type == PieceType.QUEEN)) return true
                    break
                }
                nr += dr; nc += dc
            }
        }
        // Diagonal (Bishop / Queen)
        val diag = listOf(-1 to -1, -1 to 1, 1 to -1, 1 to 1)
        for ((dr, dc) in diag) {
            var nr = row + dr; var nc = col + dc
            while (nr in 0..7 && nc in 0..7) {
                val p = board[nr][nc]
                if (p != null) {
                    if (p.isWhite == byWhite && (p.type == PieceType.BISHOP || p.type == PieceType.QUEEN)) return true
                    break
                }
                nr += dr; nc += dc
            }
        }
        return false
    }

    private fun pseudoMovesForPiece(board: Array<Array<ChessPiece?>>, r: Int, c: Int, p: ChessPiece): List<ChessMove> {
        val out = mutableListOf<ChessMove>()
        when (p.type) {
            PieceType.PAWN -> {
                val dir = if (p.isWhite) -1 else 1
                val startRow = if (p.isWhite) 6 else 1
                val r1 = r + dir
                if (r1 in 0..7 && board[r1][c] == null) {
                    out += ChessMove(r, c, r1, c)
                    val r2 = r + dir * 2
                    if (r == startRow && board[r2][c] == null) out += ChessMove(r, c, r2, c)
                }
                for (dc in listOf(-1, 1)) {
                    val nc = c + dc
                    if (r1 in 0..7 && nc in 0..7) {
                        val target = board[r1][nc]
                        if (target != null && target.isWhite != p.isWhite) out += ChessMove(r, c, r1, nc)
                    }
                }
            }
            PieceType.KNIGHT -> {
                val jumps = listOf(-2 to -1, -2 to 1, -1 to -2, -1 to 2, 1 to -2, 1 to 2, 2 to -1, 2 to 1)
                for ((dr, dc) in jumps) {
                    val nr = r + dr; val nc = c + dc
                    if (nr in 0..7 && nc in 0..7 && board[nr][nc]?.isWhite != p.isWhite) out += ChessMove(r, c, nr, nc)
                }
            }
            PieceType.BISHOP -> slide(board, r, c, p, listOf(-1 to -1, -1 to 1, 1 to -1, 1 to 1), out)
            PieceType.ROOK -> slide(board, r, c, p, listOf(-1 to 0, 1 to 0, 0 to -1, 0 to 1), out)
            PieceType.QUEEN -> slide(board, r, c, p, listOf(-1 to -1, -1 to 1, 1 to -1, 1 to 1, -1 to 0, 1 to 0, 0 to -1, 0 to 1), out)
            PieceType.KING -> {
                for (dr in -1..1) for (dc in -1..1) {
                    if (dr == 0 && dc == 0) continue
                    val nr = r + dr; val nc = c + dc
                    if (nr in 0..7 && nc in 0..7 && board[nr][nc]?.isWhite != p.isWhite) out += ChessMove(r, c, nr, nc)
                }
            }
        }
        return out
    }

    private fun slide(
        board: Array<Array<ChessPiece?>>,
        r: Int,
        c: Int,
        p: ChessPiece,
        dirs: List<Pair<Int, Int>>,
        out: MutableList<ChessMove>
    ) {
        for ((dr, dc) in dirs) {
            var nr = r + dr; var nc = c + dc
            while (nr in 0..7 && nc in 0..7) {
                val target = board[nr][nc]
                if (target == null) {
                    out += ChessMove(r, c, nr, nc)
                } else {
                    if (target.isWhite != p.isWhite) out += ChessMove(r, c, nr, nc)
                    break
                }
                nr += dr; nc += dc
            }
        }
    }

    private fun evaluateBoard(board: Array<Array<ChessPiece?>>): Int {
        var score = 0
        for (r in 0..7) for (c in 0..7) {
            val p = board[r][c] ?: continue
            val pr = if (p.isWhite) r else 7 - r
            val pos = when (p.type) {
                PieceType.PAWN -> pawnTable[pr][c]
                PieceType.KNIGHT -> knightTable[pr][c]
                PieceType.BISHOP, PieceType.QUEEN -> centerBonus[pr][c]
                PieceType.ROOK -> if (pr == 1) 12 else 0
                PieceType.KING -> if (c in 2..5 && pr == 7) -10 else 0
            }
            val total = p.type.value + pos
            score += if (p.isWhite) total else -total
        }
        return score
    }

    fun chooseBestMove(state: ChessState, bot: ChessBotProfile): ChessMove? {
        val moves = legalMoves(state, state.whiteToMove)
        if (moves.isEmpty()) return null
        if (Random.nextFloat() < bot.randomness) {
            val captures = moves.filter { state.board[it.toRow][it.toCol] != null }
            return if (captures.isNotEmpty() && Random.nextFloat() < 0.45f) captures.random() else moves.random()
        }
        // Order captures first for much faster alpha-beta pruning
        val ordered = moves.sortedByDescending { mv ->
            val cap = state.board[mv.toRow][mv.toCol]
            val moving = state.board[mv.fromRow][mv.fromCol]
            if (cap != null && moving != null) cap.type.value * 10 - moving.type.value else 0
        }
        // Limit branching slightly at depth 3 so it stays snappy on all devices
        val capped = if (bot.depth >= 3 && ordered.size > 26) ordered.take(26) else ordered
        val maximizing = state.whiteToMove
        var bestMove = capped.first()
        var bestScore = if (maximizing) Int.MIN_VALUE / 2 else Int.MAX_VALUE / 2
        var alpha = Int.MIN_VALUE / 2
        var beta = Int.MAX_VALUE / 2

        for (mv in capped) {
            val next = applyMove(state, mv)
            val s = minimax(next, bot.depth - 1, alpha, beta, !maximizing) + Random.nextInt(-6, 7)
            if (maximizing) {
                if (s > bestScore) { bestScore = s; bestMove = mv }
                if (s > alpha) alpha = s
            } else {
                if (s < bestScore) { bestScore = s; bestMove = mv }
                if (s < beta) beta = s
            }
        }
        return bestMove
    }

    private fun minimax(state: ChessState, depth: Int, alphaIn: Int, betaIn: Int, maximizing: Boolean): Int {
        if (depth <= 0) return evaluateBoard(state.board)
        val moves = legalMoves(state, state.whiteToMove)
        if (moves.isEmpty()) {
            return if (isKingInCheck(state.board, state.whiteToMove)) {
                if (maximizing) -100000 - depth else 100000 + depth
            } else 0
        }
        val ordered = moves.sortedByDescending { mv ->
            if (state.board[mv.toRow][mv.toCol] != null) state.board[mv.toRow][mv.toCol]!!.type.value else 0
        }
        val capped = if (depth >= 2 && ordered.size > 18) ordered.take(18) else ordered

        var alpha = alphaIn
        var beta = betaIn
        if (maximizing) {
            var best = Int.MIN_VALUE / 2
            for (mv in capped) {
                val s = minimax(applyMove(state, mv), depth - 1, alpha, beta, false)
                if (s > best) best = s
                if (s > alpha) alpha = s
                if (beta <= alpha) break
            }
            return best
        } else {
            var best = Int.MAX_VALUE / 2
            for (mv in capped) {
                val s = minimax(applyMove(state, mv), depth - 1, alpha, beta, true)
                if (s < best) best = s
                if (s < beta) beta = s
                if (beta <= alpha) break
            }
            return best
        }
    }

    fun formatMove(move: ChessMove): String {
        val files = "abcdefgh"
        val f = "${files[move.fromCol]}${8 - move.fromRow}"
        val t = "${files[move.toCol]}${8 - move.toRow}"
        return "$f → $t"
    }
}
