package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.EaseInOutSine
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Undo
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.PengoAudioEngine
import com.example.data.model.PenguinMood
import com.example.game.ChessBotProfile
import com.example.game.ChessBots
import com.example.game.ChessEngine
import com.example.game.ChessGameResult
import com.example.game.ChessMove
import com.example.game.ChessState
import com.example.ui.components.AnimatedPenguinCanvas
import com.example.ui.components.ArcticAuroraGlow
import com.example.ui.components.ConfettiBurst
import com.example.ui.components.PengoButton
import com.example.ui.components.PengoCard
import com.example.ui.theme.PengoBg
import com.example.ui.theme.PengoBlue
import com.example.ui.theme.PengoBorder
import com.example.ui.theme.PengoEmerald
import com.example.ui.theme.PengoGold
import com.example.ui.theme.PengoGreen
import com.example.ui.theme.PengoGreenLip
import com.example.ui.theme.PengoRed
import com.example.ui.theme.PengoSurface
import com.example.ui.theme.PengoTextMuted
import com.example.ui.theme.PengoTextPrimary
import com.example.ui.theme.PengoTextSecondary
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun ChessBotArenaScreen(
    audio: PengoAudioEngine,
    onWinXp: (Int, String) -> Unit,
    onClose: () -> Unit
) {
    BackHandler(onBack = onClose)
    val scope = rememberCoroutineScope()

    var selectedBot by remember { mutableStateOf(ChessBots.all[1]) } // Default: Chilly (750)
    var playerIsWhite by remember { mutableStateOf(true) }
    var state by remember { mutableStateOf(ChessState.initial()) }
    val history = remember { mutableStateListOf<ChessState>() }
    var selectedSquare by remember { mutableStateOf<Pair<Int, Int>?>(null) }
    var hintMove by remember { mutableStateOf<ChessMove?>(null) }
    var botThinking by remember { mutableStateOf(false) }
    var botLine by remember { mutableStateOf(selectedBot.introLine) }
    var result by remember { mutableStateOf(ChessGameResult.ONGOING) }
    var confettiKey by remember { mutableStateOf(0) }
    var rewardedThisGame by remember { mutableStateOf(false) }

    val legalFromSelected = remember(state, selectedSquare) {
        selectedSquare?.let { (r, c) -> ChessEngine.legalMovesFrom(state, r, c) } ?: emptyList()
    }
    val inCheckWhite = remember(state) { ChessEngine.isKingInCheck(state.board, true) }
    val inCheckBlack = remember(state) { ChessEngine.isKingInCheck(state.board, false) }

    fun resetGame(bot: ChessBotProfile = selectedBot, asWhite: Boolean = playerIsWhite) {
        selectedBot = bot
        playerIsWhite = asWhite
        state = ChessState.initial()
        history.clear()
        selectedSquare = null
        hintMove = null
        botThinking = false
        result = ChessGameResult.ONGOING
        rewardedThisGame = false
        botLine = bot.introLine
    }

    // Trigger bot move automatically whenever it's the bot's turn
    LaunchedEffect(state.moveCount, state.whiteToMove, selectedBot.id, playerIsWhite, result) {
        if (result != ChessGameResult.ONGOING) return@LaunchedEffect
        val isBotTurn = state.whiteToMove != playerIsWhite
        if (!isBotTurn) return@LaunchedEffect
        botThinking = true
        delay(320L)
        val move = withContext(Dispatchers.Default) {
            ChessEngine.chooseBestMove(state, selectedBot)
        }
        if (move != null) {
            val captured = state.board[move.toRow][move.toCol] != null
            history.add(state)
            val next = ChessEngine.applyMove(state, move)
            state = next
            val nextResult = ChessEngine.gameResult(next)
            val putsPlayerCheck = ChessEngine.isKingInCheck(next.board, next.whiteToMove)
            when {
                nextResult != ChessGameResult.ONGOING -> {
                    result = nextResult
                    val playerWon = (nextResult == ChessGameResult.WHITE_WIN && playerIsWhite) ||
                        (nextResult == ChessGameResult.BLACK_WIN && !playerIsWhite)
                    botLine = if (playerWon) selectedBot.onLoseLine else selectedBot.onWinLine
                    if (!playerWon) audio.playWrong()
                }
                putsPlayerCheck -> {
                    audio.playChessCheck()
                    botLine = selectedBot.onCheckLines.random()
                }
                captured -> {
                    audio.playChessCapture()
                    botLine = selectedBot.onCaptureLines.random()
                }
                else -> {
                    audio.playChessMove()
                    botLine = selectedBot.onMoveLines.random()
                }
            }
        }
        botThinking = false
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PengoBg)
            .navigationBarsPadding()
    ) {
        ArcticAuroraGlow(primaryColor = PengoEmerald, secondaryColor = PengoBlue, accentColor = selectedBot.badgeColor)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 24.dp)
        ) {
            // Top bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onClose, modifier = Modifier.testTag("chess_arena_close")) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back", tint = PengoTextPrimary)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text("Chess Bot Arena", style = MaterialTheme.typography.titleLarge, color = PengoTextPrimary)
                    Text("Play real 8×8 chess offline vs 5 penguin bots", color = PengoTextSecondary, fontSize = 12.sp)
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(PengoEmerald.copy(alpha = 0.2f))
                        .border(1.5.dp, PengoEmerald, RoundedCornerShape(10.dp))
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                ) {
                    Text("OFFLINE", color = PengoEmerald, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold)
                }
            }

            // Bot selector carousel
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(ChessBots.all, key = { it.id }) { bot ->
                    val active = bot.id == selectedBot.id
                    val scale by animateFloatAsState(if (active) 1.04f else 0.96f, spring(), label = "bot_s")
                    PengoCard(
                        containerColor = if (active) bot.badgeColor.copy(alpha = 0.14f) else PengoSurface,
                        borderColor = if (active) bot.badgeColor.copy(alpha = 0.8f) else PengoBorder,
                        borderWidth = 1.dp,
                        lipDepth = 2.dp,
                        onClick = {
                            audio.playPop()
                            resetGame(bot = bot, asWhite = playerIsWhite)
                        },
                        modifier = Modifier
                            .width(120.dp)
                            .graphicsLayer { scaleX = scale; scaleY = scale }
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            AnimatedPenguinCanvas(
                                size = 44.dp,
                                mood = if (active) PenguinMood.COOL else PenguinMood.HAPPY,
                                hat = bot.hat,
                                accentRingColor = bot.badgeColor,
                                interactive = false
                            )
                            Text(bot.name, color = PengoTextPrimary, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text("${bot.elo} ELO", color = bot.badgeColor, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
                        }
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            // Bot live speech bubble
            PengoCard(
                containerColor = PengoSurface,
                borderColor = selectedBot.badgeColor.copy(alpha = 0.7f),
                lipDepth = 2.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    AnimatedPenguinCanvas(
                        size = 54.dp,
                        mood = if (botThinking) PenguinMood.THINKING else PenguinMood.COOL,
                        hat = selectedBot.hat,
                        accentRingColor = selectedBot.badgeColor,
                        celebrating = result != ChessGameResult.ONGOING
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(selectedBot.name, color = selectedBot.badgeColor, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold)
                            Text("• ${selectedBot.title} (${selectedBot.elo})", color = PengoTextMuted, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                        AnimatedContent(
                            targetState = if (botThinking) "Hmm... calculating my next arctic move..." else botLine,
                            transitionSpec = { fadeIn(tween(180)) togetherWith fadeOut(tween(120)) },
                            label = "bot_line"
                        ) { text ->
                            Text(text, color = PengoTextPrimary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, lineHeight = 17.sp)
                        }
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            // Material & captured row
            val adv = ChessEngine.materialAdvantageWhite(state)
            val playerAdv = if (playerIsWhite) adv else -adv
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                val turnLabel = when {
                    result == ChessGameResult.WHITE_WIN -> if (playerIsWhite) "CHECKMATE — YOU WIN!" else "CHECKMATE — ${selectedBot.name.uppercase()} WINS"
                    result == ChessGameResult.BLACK_WIN -> if (!playerIsWhite) "CHECKMATE — YOU WIN!" else "CHECKMATE — ${selectedBot.name.uppercase()} WINS"
                    result == ChessGameResult.STALEMATE -> "STALEMATE — DRAW"
                    botThinking -> "${selectedBot.name} is thinking..."
                    state.whiteToMove == playerIsWhite -> "Your turn (${if (playerIsWhite) "White" else "Black"})"
                    else -> "${selectedBot.name}'s turn"
                }
                Text(
                    turnLabel,
                    color = if (result != ChessGameResult.ONGOING) PengoGold else if (inCheckWhite || inCheckBlack) PengoRed else PengoEmerald,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    when {
                        playerAdv > 0 -> "+$playerAdv Material"
                        playerAdv < 0 -> "$playerAdv Material"
                        else -> "Even"
                    },
                    color = if (playerAdv > 0) PengoGreen else if (playerAdv < 0) PengoRed else PengoTextSecondary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            // 8x8 Interactive Board
            val checkPulseInf = rememberInfiniteTransition(label = "check_pulse")
            val checkAlpha by checkPulseInf.animateFloat(
                0.45f, 0.92f,
                infiniteRepeatable(tween(420, easing = EaseInOutSine), RepeatMode.Reverse),
                label = "check_a"
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 6.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.5.dp, PengoBorder, RoundedCornerShape(16.dp))
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    val rows = if (playerIsWhite) (0..7) else (7 downTo 0)
                    val cols = if (playerIsWhite) (0..7) else (7 downTo 0)
                    for (r in rows) {
                        Row(modifier = Modifier.fillMaxWidth()) {
                            for (c in cols) {
                                val piece = state.board[r][c]
                                val isLight = (r + c) % 2 == 0
                                val isSelected = selectedSquare == (r to c)
                                val isLastFrom = state.lastMove?.let { it.fromRow == r && it.fromCol == c } ?: false
                                val isLastTo = state.lastMove?.let { it.toRow == r && it.toCol == c } ?: false
                                val isHintSq = hintMove?.let { (it.fromRow == r && it.fromCol == c) || (it.toRow == r && it.toCol == c) } ?: false
                                val targetMove = legalFromSelected.firstOrNull { it.toRow == r && it.toCol == c }
                                val isCheckedKing = piece != null && piece.type.name == "KING" &&
                                    ((piece.isWhite && inCheckWhite) || (!piece.isWhite && inCheckBlack))

                                val baseColor = if (isLight) Color(0xFFD2DDD8) else Color(0xFF4A6F62)
                                val bgColor by animateColorAsState(
                                    targetValue = when {
                                        isCheckedKing -> PengoRed.copy(alpha = checkAlpha)
                                        isSelected -> PengoBlue
                                        isHintSq -> PengoGold.copy(alpha = 0.85f)
                                        isLastFrom || isLastTo -> Color(0xFFF3D86B).copy(alpha = if (isLight) 0.85f else 0.72f)
                                        else -> baseColor
                                    },
                                    animationSpec = tween(160),
                                    label = "sq_bg"
                                )

                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .aspectRatio(1f)
                                        .background(bgColor)
                                        .clickable(enabled = !botThinking && result == ChessGameResult.ONGOING && state.whiteToMove == playerIsWhite) {
                                            val sel = selectedSquare
                                            if (sel != null) {
                                                val chosen = legalFromSelected.firstOrNull { it.toRow == r && it.toCol == c }
                                                if (chosen != null) {
                                                    val captured = state.board[r][c] != null
                                                    history.add(state)
                                                    val next = ChessEngine.applyMove(state, chosen)
                                                    state = next
                                                    selectedSquare = null
                                                    hintMove = null
                                                    val nextResult = ChessEngine.gameResult(next)
                                                    val botInCheck = ChessEngine.isKingInCheck(next.board, next.whiteToMove)
                                                    when {
                                                        nextResult != ChessGameResult.ONGOING -> {
                                                            result = nextResult
                                                            val won = (nextResult == ChessGameResult.WHITE_WIN && playerIsWhite) ||
                                                                (nextResult == ChessGameResult.BLACK_WIN && !playerIsWhite)
                                                            botLine = if (won) selectedBot.onLoseLine else selectedBot.onWinLine
                                                            if (won && !rewardedThisGame) {
                                                                rewardedThisGame = true
                                                                confettiKey++
                                                                audio.playCelebration()
                                                                val bonusXp = (selectedBot.elo / 25).coerceAtLeast(20)
                                                                onWinXp(bonusXp, "Beat ${selectedBot.name} (${selectedBot.elo} ELO)!")
                                                            }
                                                        }
                                                        botInCheck -> {
                                                            audio.playChessCheck()
                                                            botLine = "Whoa! Check! Give me a second..."
                                                        }
                                                        captured -> {
                                                            audio.playChessCapture()
                                                            botLine = selectedBot.onPlayerCaptureLines.random()
                                                        }
                                                        else -> audio.playChessMove()
                                                    }
                                                    return@clickable
                                                }
                                            }
                                            if (piece != null && piece.isWhite == playerIsWhite) {
                                                audio.playPop()
                                                selectedSquare = r to c
                                            } else {
                                                selectedSquare = null
                                            }
                                        },
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (piece != null) {
                                        Text(
                                            text = piece.glyph,
                                            fontSize = 28.sp,
                                            color = if (piece.isWhite) Color(0xFFFFFFFF) else Color(0xFF101920),
                                            style = MaterialTheme.typography.headlineMedium.copy(
                                                shadow = if (piece.isWhite) androidx.compose.ui.graphics.Shadow(
                                                    color = Color(0xAA0E181D),
                                                    offset = androidx.compose.ui.geometry.Offset(0f, 1.5f),
                                                    blurRadius = 3f
                                                ) else null
                                            ),
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    if (targetMove != null) {
                                        if (piece != null) {
                                            Box(
                                                Modifier
                                                    .fillMaxSize()
                                                    .padding(2.dp)
                                                    .border(3.dp, PengoRed.copy(alpha = 0.85f), CircleShape)
                                            )
                                        } else {
                                            Box(
                                                Modifier
                                                    .size(13.dp)
                                                    .clip(CircleShape)
                                                    .background(Color(0xFF141E24).copy(alpha = 0.36f))
                                            )
                                        }
                                    }
                                    // Rank/File corner coordinates
                                    if (c == cols.first) {
                                        Text(
                                            "${8 - r}",
                                            color = if (isLight) Color(0xFF4A6F62) else Color(0xFFD2DDD8),
                                            fontSize = 8.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            modifier = Modifier.align(Alignment.TopStart).padding(2.dp)
                                        )
                                    }
                                    if (r == rows.last) {
                                        Text(
                                            "${"abcdefgh"[c]}",
                                            color = if (isLight) Color(0xFF4A6F62) else Color(0xFFD2DDD8),
                                            fontSize = 8.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            modifier = Modifier.align(Alignment.BottomEnd).padding(2.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Captured piece strips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 2.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    "You took: " + (if (playerIsWhite) state.whiteCaptured else state.blackCaptured).joinToString("") { it.glyph }.ifEmpty { "—" },
                    color = PengoTextSecondary,
                    fontSize = 13.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    "${selectedBot.name}: " + (if (playerIsWhite) state.blackCaptured else state.whiteCaptured).joinToString("") { it.glyph }.ifEmpty { "—" },
                    color = PengoTextMuted,
                    fontSize = 13.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.End,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(10.dp))

            // Action Controls (Hint, Undo, Flip Side, New Game)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PengoButton(
                    text = "HINT",
                    onClick = {
                        if (botThinking || result != ChessGameResult.ONGOING) return@PengoButton
                        scope.launch {
                            val mv = withContext(Dispatchers.Default) {
                                ChessEngine.chooseBestMove(state, ChessBots.all.last().copy(depth = 2, randomness = 0f))
                            }
                            if (mv != null) {
                                hintMove = mv
                                audio.playPop()
                                botLine = "Hint: try ${ChessEngine.formatMove(mv)}!"
                            }
                        }
                    },
                    containerColor = PengoGold,
                    lipColor = Color(0xFFDAA500),
                    contentColor = PengoBg,
                    height = 46.dp,
                    modifier = Modifier.weight(1f),
                    leadingContent = { Icon(Icons.Rounded.Lightbulb, null, tint = PengoBg, modifier = Modifier.size(18.dp)) }
                )
                PengoButton(
                    text = "UNDO",
                    onClick = {
                        if (history.size >= 2) {
                            history.removeAt(history.lastIndex)
                            state = history.removeAt(history.lastIndex)
                            result = ChessGameResult.ONGOING
                            selectedSquare = null
                            hintMove = null
                            audio.playPop()
                        } else if (history.isNotEmpty()) {
                            state = history.removeAt(history.lastIndex)
                            result = ChessGameResult.ONGOING
                            selectedSquare = null
                            hintMove = null
                            audio.playPop()
                        }
                    },
                    enabled = history.isNotEmpty() && !botThinking,
                    containerColor = PengoSurface,
                    lipColor = PengoBorder,
                    borderColor = PengoBorder,
                    contentColor = PengoTextPrimary,
                    height = 46.dp,
                    modifier = Modifier.weight(1f),
                    leadingContent = { Icon(Icons.AutoMirrored.Rounded.Undo, null, tint = PengoTextPrimary, modifier = Modifier.size(18.dp)) }
                )
            }
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PengoButton(
                    text = if (playerIsWhite) "SWITCH BLACK" else "SWITCH WHITE",
                    onClick = {
                        audio.playPop()
                        resetGame(asWhite = !playerIsWhite)
                    },
                    containerColor = PengoSurface,
                    lipColor = PengoBorder,
                    borderColor = PengoBlue,
                    contentColor = PengoBlue,
                    height = 46.dp,
                    modifier = Modifier.weight(1f),
                    leadingContent = { Icon(Icons.Rounded.SwapHoriz, null, tint = PengoBlue, modifier = Modifier.size(18.dp)) }
                )
                PengoButton(
                    text = "NEW GAME",
                    onClick = {
                        audio.playPop()
                        resetGame()
                    },
                    containerColor = PengoGreen,
                    lipColor = PengoGreenLip,
                    contentColor = PengoBg,
                    height = 46.dp,
                    modifier = Modifier.weight(1f),
                    leadingContent = { Icon(Icons.Rounded.Refresh, null, tint = PengoBg, modifier = Modifier.size(18.dp)) }
                )
            }
        }

        if (confettiKey > 0) {
            ConfettiBurst(triggerKey = confettiKey)
        }
    }
}
