package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.EaseInOutSine
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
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
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.PengoAudioEngine
import com.example.game.ChadChatReply
import com.example.game.TechRivalData
import com.example.ui.components.ArcticAuroraGlow
import com.example.ui.components.ConfettiBurst
import com.example.ui.components.GlossyProgressBar
import com.example.ui.components.PengoButton
import com.example.ui.components.PengoCard
import com.example.ui.theme.PengoBg
import com.example.ui.theme.PengoBlue
import com.example.ui.theme.PengoBorder
import com.example.ui.theme.PengoGold
import com.example.ui.theme.PengoGreen
import com.example.ui.theme.PengoGreenLip
import com.example.ui.theme.PengoOrange
import com.example.ui.theme.PengoRed
import com.example.ui.theme.PengoRedLip
import com.example.ui.theme.PengoSurface
import com.example.ui.theme.PengoTextMuted
import com.example.ui.theme.PengoTextPrimary
import com.example.ui.theme.PengoTextSecondary

private data class RivalChatMessage(
    val userText: String,
    val reply: ChadChatReply
)

@Composable
fun TechRivalScreen(
    initialTopic: String,
    audio: PengoAudioEngine,
    onWinXp: (Int, String) -> Unit,
    onClose: () -> Unit
) {
    BackHandler(onBack = onClose)

    var mode by remember { mutableStateOf("DUEL") } // "DUEL" or "CHAT"
    var topicFilter by remember { mutableStateOf(initialTopic.takeIf { id -> TechRivalData.topics.any { it.first == id } } ?: "all") }

    val deck = remember(topicFilter) {
        val base = if (topicFilter == "all") TechRivalData.allRounds
        else TechRivalData.allRounds.filter { it.topicId == topicFilter }.ifEmpty { TechRivalData.allRounds }
        (base + TechRivalData.allRounds.filter { it !in base }).distinctBy { it.prompt }.take(7)
    }

    var roundIdx by remember(topicFilter) { mutableIntStateOf(0) }
    var playerHp by remember(topicFilter) { mutableIntStateOf(100) }
    var chadHp by remember(topicFilter) { mutableIntStateOf(100) }
    var selectedOpt by remember(topicFilter, roundIdx) { mutableStateOf<String?>(null) }
    var revealed by remember(topicFilter, roundIdx) { mutableStateOf(false) }
    var combo by remember(topicFilter) { mutableIntStateOf(0) }
    var battleOver by remember(topicFilter) { mutableStateOf(false) }
    var confettiKey by remember { mutableStateOf(0) }
    var chadMood by remember { mutableStateOf("SMUG") } // SMUG, RAGE, KO, GLOAT
    val shake = remember { Animatable(0f) }

    // Chat Roast state
    var chatInput by remember { mutableStateOf("") }
    val chatLog = remember {
        mutableStateListOf(
            RivalChatMessage(
                "Hey CHAD.GPT, what's the best way to code?",
                ChadChatReply(
                    "Oh GREAT, it's you. Just paste the error into ChatGPT 14 times, delete all tests, and push straight to main! I'm literally unstoppable.",
                    "Actually: understand the error, fix the root cause, write small tests, and use AI as a learning helper!"
                )
            )
        )
    }

    LaunchedEffect(chadMood, revealed) {
        if (revealed && chadMood == "RAGE") {
            listOf(-16f, 16f, -12f, 12f, -6f, 6f, 0f).forEach { shake.animateTo(it, tween(45)) }
        }
    }

    val currentRound = deck.getOrNull(roundIdx)
    val shuffledOptions = remember(currentRound?.prompt) {
        currentRound?.options?.shuffled() ?: emptyList()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PengoBg)
            .navigationBarsPadding()
    ) {
        ArcticAuroraGlow(primaryColor = PengoRed, secondaryColor = PengoOrange, accentColor = PengoBlue)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .graphicsLayer { translationX = shake.value }
        ) {
            // Top bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onClose, modifier = Modifier.testTag("tech_rival_close")) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back", tint = PengoTextPrimary)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text("VS CHAD.GPT", style = MaterialTheme.typography.titleLarge, color = PengoRed)
                    Text("Your smug rival who uses ChatGPT for EVERYTHING", color = PengoTextSecondary, fontSize = 11.sp)
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(PengoRed.copy(alpha = 0.2f))
                        .border(1.5.dp, PengoRed, RoundedCornerShape(10.dp))
                        .padding(horizontal = 10.dp, vertical = 5.dp)
                ) {
                    Text("RIVAL BOT", color = PengoRed, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold)
                }
            }

            // Mode Toggle: DUEL vs ROAST CHAT
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                listOf("DUEL" to "⚔️ TECH DUEL", "CHAT" to "🔥 ROAST CHAT").forEach { (id, label) ->
                    val active = mode == id
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(14.dp))
                            .background(if (active) PengoRed.copy(alpha = 0.22f) else PengoSurface)
                            .border(2.dp, if (active) PengoRed else PengoBorder, RoundedCornerShape(14.dp))
                            .clickable {
                                audio.playPop()
                                mode = id
                            }
                            .padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(label, color = if (active) PengoRed else PengoTextSecondary, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold)
                    }
                }
            }

            if (mode == "DUEL") {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 6.dp)
                ) {
                    // Topic Chips
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        contentPadding = PaddingValues(vertical = 4.dp)
                    ) {
                        items(TechRivalData.topics) { (id, label) ->
                            val active = topicFilter == id
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(if (active) PengoOrange.copy(alpha = 0.22f) else PengoSurface)
                                    .border(1.5.dp, if (active) PengoOrange else PengoBorder, RoundedCornerShape(10.dp))
                                    .clickable {
                                        audio.playPop()
                                        topicFilter = id
                                        roundIdx = 0
                                        playerHp = 100
                                        chadHp = 100
                                        combo = 0
                                        battleOver = false
                                        selectedOpt = null
                                        revealed = false
                                        chadMood = "SMUG"
                                    }
                                    .padding(horizontal = 12.dp, vertical = 6.dp)
                            ) {
                                Text(label, color = if (active) PengoOrange else PengoTextSecondary, fontSize = 12.sp, fontWeight = FontWeight.ExtraBold)
                            }
                        }
                    }

                    Spacer(Modifier.height(8.dp))

                    // Scoreboard: YOU vs CHAD.GPT
                    PengoCard(
                        containerColor = PengoSurface,
                        borderColor = if (chadMood == "RAGE" || chadMood == "KO") PengoRed else PengoBorder,
                        lipDepth = 3.dp,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            ChadGptAvatar(size = 76.dp, mood = chadMood)
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text("CHAD.GPT EGO", color = PengoRed, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
                                    Text("$chadHp%", color = PengoRed, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
                                }
                                GlossyProgressBar(progress = chadHp / 100f, fillColor = PengoRed, trackColor = PengoBg, height = 12.dp)
                                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text("YOUR CRED", color = PengoGreen, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
                                    Text(if (combo > 1) "$playerHp% • 🔥x$combo" else "$playerHp%", color = PengoGreen, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
                                }
                                GlossyProgressBar(progress = playerHp / 100f, fillColor = PengoGreen, trackColor = PengoBg, height = 12.dp)
                            }
                        }
                    }

                    Spacer(Modifier.height(14.dp))

                    if (battleOver || currentRound == null) {
                        val won = chadHp <= 0 || playerHp >= chadHp
                        PengoCard(
                            containerColor = PengoSurface,
                            borderColor = if (won) PengoGold else PengoRed,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(22.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                ChadGptAvatar(size = 104.dp, mood = if (won) "KO" else "GLOAT")
                                Spacer(Modifier.height(12.dp))
                                Text(
                                    if (won) "CHAD.GPT UNINSTALLED!" else "CHAD.GPT WON?! NOOO!",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = if (won) PengoGold else PengoRed,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    if (won) "\"Whatever! My Wi-Fi lagged and ChatGPT was down! Rematch me right now!!\""
                                    else "\"HAHA! See? Who needs real coding when I can copy-paste bugs at light speed?!\"",
                                    color = PengoTextSecondary,
                                    textAlign = TextAlign.Center,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Spacer(Modifier.height(18.dp))
                                PengoButton(
                                    text = "REMATCH CHAD.GPT",
                                    onClick = {
                                        audio.playPop()
                                        roundIdx = 0
                                        playerHp = 100
                                        chadHp = 100
                                        combo = 0
                                        battleOver = false
                                        selectedOpt = null
                                        revealed = false
                                        chadMood = "SMUG"
                                    },
                                    containerColor = PengoGreen,
                                    lipColor = PengoGreenLip,
                                    leadingContent = { Icon(Icons.Rounded.Refresh, null, tint = PengoBg) },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    } else {
                        AnimatedContent(
                            targetState = currentRound,
                            transitionSpec = { fadeIn(tween(200)) togetherWith fadeOut(tween(140)) },
                            label = "duel_round"
                        ) { round ->
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(
                                    Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        "ROUND ${roundIdx + 1} / ${deck.size} • ${round.topicLabel.uppercase()}",
                                        color = PengoOrange,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        letterSpacing = 0.8.sp
                                    )
                                    Text("VS CHAD.GPT", color = PengoRed, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
                                }
                                Text(round.prompt, style = MaterialTheme.typography.headlineSmall, color = PengoTextPrimary, fontWeight = FontWeight.ExtraBold)

                                // CHAD's horrible preview card
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(PengoRed.copy(alpha = 0.12f))
                                        .border(1.5.dp, PengoRed.copy(alpha = 0.55f), RoundedCornerShape(14.dp))
                                        .padding(12.dp)
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Icon(Icons.Rounded.Warning, null, tint = PengoRed, modifier = Modifier.size(20.dp))
                                        Column {
                                            Text("CHAD.GPT'S \"GENIUS\" MOVE:", color = PengoRed, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold)
                                            Text(round.chadBadMove, color = PengoTextPrimary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }

                                Spacer(Modifier.height(2.dp))

                                shuffledOptions.forEach { opt ->
                                    val isSel = selectedOpt == opt
                                    val isRight = opt == round.correctOption
                                    val bg = when {
                                        revealed && isRight -> PengoGreen.copy(alpha = 0.22f)
                                        revealed && isSel && !isRight -> PengoRed.copy(alpha = 0.22f)
                                        isSel -> PengoBlue.copy(alpha = 0.2f)
                                        else -> PengoSurface
                                    }
                                    val border = when {
                                        revealed && isRight -> PengoGreen
                                        revealed && isSel && !isRight -> PengoRed
                                        isSel -> PengoBlue
                                        else -> PengoBorder
                                    }
                                    PengoCard(
                                        containerColor = bg,
                                        borderColor = border,
                                        lipDepth = 3.dp,
                                        onClick = if (!revealed) {
                                            {
                                                audio.playPop()
                                                selectedOpt = opt
                                            }
                                        } else null,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(opt, color = PengoTextPrimary, fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.weight(1f))
                                            if (revealed && isRight) {
                                                Icon(Icons.Rounded.CheckCircle, null, tint = PengoGreen)
                                            }
                                        }
                                    }
                                }

                                AnimatedVisibility(visible = revealed, enter = slideInVertically { it / 2 } + fadeIn()) {
                                    val wonRound = selectedOpt == round.correctOption
                                    PengoCard(
                                        containerColor = if (wonRound) PengoGreen.copy(alpha = 0.14f) else PengoRed.copy(alpha = 0.14f),
                                        borderColor = if (wonRound) PengoGreen else PengoRed,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                            Text(
                                                if (wonRound) "YOU CRUSHED CHAD.GPT! -20 EGO" else "CHAD.GPT GLOATS! -20 CRED",
                                                color = if (wonRound) PengoGreen else PengoRed,
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.ExtraBold
                                            )
                                            Text(
                                                "CHAD.GPT: \"${if (wonRound) round.chadRoastOnLose else round.chadGloatOnWin}\"",
                                                color = PengoTextPrimary,
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Text(
                                                "Real fix: ${round.realExplanation}",
                                                color = PengoTextSecondary,
                                                fontSize = 12.sp
                                            )
                                        }
                                    }
                                }

                                Spacer(Modifier.height(4.dp))

                                if (!revealed) {
                                    PengoButton(
                                        text = "ATTACK WITH REAL TECH!",
                                        enabled = selectedOpt != null,
                                        shimmer = selectedOpt != null,
                                        containerColor = PengoOrange,
                                        lipColor = Color(0xFFCC7000),
                                        contentColor = PengoBg,
                                        leadingContent = { Icon(Icons.Rounded.Bolt, null, tint = PengoBg) },
                                        onClick = {
                                            val wonRound = selectedOpt == round.correctOption
                                            revealed = true
                                            if (wonRound) {
                                                combo++
                                                val dmg = 20 + (combo - 1).coerceAtMost(2) * 5
                                                chadHp = (chadHp - dmg).coerceAtLeast(0)
                                                chadMood = if (chadHp <= 0) "KO" else "RAGE"
                                                audio.playComboUp(combo)
                                            } else {
                                                combo = 0
                                                playerHp = (playerHp - 20).coerceAtLeast(0)
                                                chadMood = "GLOAT"
                                                audio.playRivalRoast()
                                            }
                                        },
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                } else {
                                    PengoButton(
                                        text = if (chadHp <= 0 || playerHp <= 0 || roundIdx + 1 >= deck.size) "SEE FINAL RESULT" else "NEXT ROUND",
                                        containerColor = PengoGreen,
                                        lipColor = PengoGreenLip,
                                        onClick = {
                                            if (chadHp <= 0 || playerHp <= 0 || roundIdx + 1 >= deck.size) {
                                                battleOver = true
                                                if (chadHp <= 0 || playerHp >= chadHp) {
                                                    confettiKey++
                                                    audio.playCelebration()
                                                    onWinXp(45, "Defeated CHAD.GPT in Tech Duel!")
                                                }
                                            } else {
                                                roundIdx++
                                                selectedOpt = null
                                                revealed = false
                                                chadMood = "SMUG"
                                            }
                                        },
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(24.dp))
                }
            } else {
                // ROAST CHAT mode
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        ChadGptAvatar(size = 64.dp, mood = "SMUG")
                        Text(
                            "Ask me anything and I'll give you the WORST possible ChatGPT-obsessed advice... plus the real fix so you don't break prod!",
                            color = PengoTextSecondary,
                            fontSize = 12.sp
                        )
                    }

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(TechRivalData.quickRoastPrompts) { q ->
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(PengoSurface)
                                    .border(1.5.dp, PengoRed.copy(alpha = 0.6f), RoundedCornerShape(12.dp))
                                    .clickable {
                                        audio.playRivalRoast()
                                        chatLog.add(0, RivalChatMessage(q, TechRivalData.replyToChat(q)))
                                    }
                                    .padding(horizontal = 12.dp, vertical = 8.dp)
                            ) {
                                Text(q, color = PengoTextPrimary, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    chatLog.forEach { msg ->
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(0.86f)
                                    .align(Alignment.End)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(PengoBlue.copy(alpha = 0.22f))
                                    .border(1.5.dp, PengoBlue, RoundedCornerShape(14.dp))
                                    .padding(12.dp)
                            ) {
                                Text(msg.userText, color = PengoTextPrimary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                            }
                            PengoCard(
                                containerColor = PengoRed.copy(alpha = 0.14f),
                                borderColor = PengoRed,
                                lipDepth = 2.dp,
                                modifier = Modifier.fillMaxWidth(0.94f)
                            ) {
                                Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text("CHAD.GPT (WRONG ON PURPOSE)", color = PengoRed, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold)
                                    Text(msg.reply.chadTerribleAdvice, color = PengoTextPrimary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                                }
                            }
                            PengoCard(
                                containerColor = PengoGreen.copy(alpha = 0.12f),
                                borderColor = PengoGreen,
                                lipDepth = 2.dp,
                                modifier = Modifier.fillMaxWidth(0.94f)
                            ) {
                                Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text("✅ REAL ENGINEER FIX", color = PengoGreen, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold)
                                    Text(msg.reply.realEngineerFix, color = PengoTextPrimary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                }

                // Bottom Chat Input
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(PengoBg)
                        .border(1.dp, PengoBorder)
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = chatInput,
                        onValueChange = { chatInput = it },
                        placeholder = { Text("Ask CHAD.GPT anything…", color = PengoTextMuted, fontSize = 13.sp) },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = PengoSurface,
                            unfocusedContainerColor = PengoSurface,
                            focusedBorderColor = PengoRed,
                            unfocusedBorderColor = PengoBorder,
                            focusedTextColor = PengoTextPrimary,
                            unfocusedTextColor = PengoTextPrimary
                        ),
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(
                        onClick = {
                            val q = chatInput.trim()
                            if (q.isNotEmpty()) {
                                audio.playRivalRoast()
                                chatLog.add(0, RivalChatMessage(q, TechRivalData.replyToChat(q)))
                                chatInput = ""
                            }
                        },
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(PengoRed)
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.Send, contentDescription = "Send", tint = Color.White)
                    }
                }
            }
        }

        if (confettiKey > 0) {
            ConfettiBurst(triggerKey = confettiKey)
        }
    }
}

/**
 * Animated rival robot-penguin avatar "CHAD.GPT" with glowing red visor,
 * angry eyebrows, glitch flicker, rage wobble, and KO X-eyes!
 */
@Composable
fun ChadGptAvatar(
    size: Dp = 76.dp,
    mood: String = "SMUG",
    modifier: Modifier = Modifier
) {
    val inf = rememberInfiniteTransition(label = "chad_anim")
    val bob by inf.animateFloat(
        initialValue = if (mood == "RAGE") -4f else -2f,
        targetValue = if (mood == "RAGE") 4f else 2f,
        animationSpec = infiniteRepeatable(tween(if (mood == "RAGE") 160 else 950, easing = EaseInOutSine), RepeatMode.Reverse),
        label = "chad_bob"
    )
    val glow by inf.animateFloat(
        initialValue = 0.4f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(if (mood == "RAGE") 220 else 750, easing = EaseInOutSine), RepeatMode.Reverse),
        label = "chad_glow"
    )

    Canvas(
        modifier = modifier
            .size(size)
            .offset(y = bob.dp)
            .graphicsLayer { rotationZ = if (mood == "KO") -18f else if (mood == "RAGE") bob * 1.6f else 0f }
    ) {
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f

        // Rage glow halo
        drawCircle(
            brush = Brush.radialGradient(
                listOf(PengoRed.copy(alpha = if (mood == "RAGE") 0.55f * glow else 0.25f * glow), Color.Transparent),
                center = Offset(cx, h * 0.5f),
                radius = w * 0.58f
            ),
            radius = w * 0.58f,
            center = Offset(cx, h * 0.5f)
        )

        // Antenna
        drawLine(Color(0xFF94A3B8), Offset(cx, h * 0.14f), Offset(cx, h * 0.04f), strokeWidth = w * 0.045f)
        drawCircle(PengoRed.copy(alpha = glow), radius = w * 0.065f, center = Offset(cx, h * 0.04f))

        // Metallic Head
        drawRoundRect(
            color = Color(0xFF1F2937),
            topLeft = Offset(w * 0.12f, h * 0.16f),
            size = Size(w * 0.76f, h * 0.68f),
            cornerRadius = CornerRadius(w * 0.22f, w * 0.22f)
        )
        // Border highlight
        drawRoundRect(
            color = if (mood == "RAGE") PengoRed else Color(0xFF475569),
            topLeft = Offset(w * 0.14f, h * 0.18f),
            size = Size(w * 0.72f, h * 0.64f),
            cornerRadius = CornerRadius(w * 0.20f, w * 0.20f),
            style = androidx.compose.ui.graphics.drawscope.Stroke(width = w * 0.035f)
        )

        // Glowing Red Visor Screen
        drawRoundRect(
            color = Color(0xFF0F172A),
            topLeft = Offset(w * 0.20f, h * 0.30f),
            size = Size(w * 0.60f, h * 0.28f),
            cornerRadius = CornerRadius(w * 0.08f, w * 0.08f)
        )

        if (mood == "KO") {
            // X eyes
            val stroke = w * 0.05f
            drawLine(PengoRed, Offset(w * 0.29f, h * 0.37f), Offset(w * 0.43f, h * 0.51f), stroke)
            drawLine(PengoRed, Offset(w * 0.43f, h * 0.37f), Offset(w * 0.29f, h * 0.51f), stroke)
            drawLine(PengoRed, Offset(w * 0.57f, h * 0.37f), Offset(w * 0.71f, h * 0.51f), stroke)
            drawLine(PengoRed, Offset(w * 0.71f, h * 0.37f), Offset(w * 0.57f, h * 0.51f), stroke)
        } else {
            // Glowing angry eyes
            drawRoundRect(
                color = if (mood == "GLOAT") PengoOrange else PengoRed,
                topLeft = Offset(w * 0.27f, h * 0.38f),
                size = Size(w * 0.16f, h * 0.10f),
                cornerRadius = CornerRadius(6f, 6f)
            )
            drawRoundRect(
                color = if (mood == "GLOAT") PengoOrange else PengoRed,
                topLeft = Offset(w * 0.57f, h * 0.38f),
                size = Size(w * 0.16f, h * 0.10f),
                cornerRadius = CornerRadius(6f, 6f)
            )
            // Slanted angry eyebrows
            drawLine(Color.White, Offset(w * 0.24f, h * 0.33f), Offset(w * 0.45f, h * 0.39f), strokeWidth = w * 0.045f)
            drawLine(Color.White, Offset(w * 0.76f, h * 0.33f), Offset(w * 0.55f, h * 0.39f), strokeWidth = w * 0.045f)
        }

        // Smug / Rage mouth
        if (mood == "RAGE") {
            drawRoundRect(
                color = PengoRed,
                topLeft = Offset(w * 0.30f, h * 0.66f),
                size = Size(w * 0.40f, h * 0.09f),
                cornerRadius = CornerRadius(8f, 8f)
            )
        } else {
            drawLine(
                color = PengoOrange,
                start = Offset(w * 0.32f, h * 0.71f),
                end = Offset(w * 0.68f, if (mood == "KO") h * 0.73f else h * 0.65f),
                strokeWidth = w * 0.05f
            )
        }
    }
}
