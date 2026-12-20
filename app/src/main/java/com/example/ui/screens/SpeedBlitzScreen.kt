package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.EaseInOutSine
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.PengoAudioEngine
import com.example.data.content.CourseCatalog
import com.example.data.model.ExerciseType
import com.example.data.model.PenguinMood
import com.example.ui.components.AnimatedPenguinCanvas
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
import com.example.ui.theme.PengoQuestPurple
import com.example.ui.theme.PengoRed
import com.example.ui.theme.PengoSurface
import com.example.ui.theme.PengoTextPrimary
import com.example.ui.theme.PengoTextSecondary
import kotlinx.coroutines.delay

@Composable
fun SpeedBlitzScreen(
    courseId: String,
    audio: PengoAudioEngine,
    onCompleteXp: (Int, String) -> Unit,
    onClose: () -> Unit
) {
    BackHandler(onBack = onClose)
    val course = remember(courseId) { CourseCatalog.byId(courseId) }
    val questions = remember(courseId) {
        course.sections
            .flatMap { s -> s.units.flatMap { u -> u.nodes.flatMap { it.exercises } } }
            .filter { it.type == ExerciseType.MULTIPLE_CHOICE && it.options.size >= 2 }
            .distinctBy { it.prompt + it.targetText }
            .shuffled()
    }

    var secondsLeft by remember { mutableIntStateOf(60) }
    var qIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var combo by remember { mutableIntStateOf(0) }
    var bestCombo by remember { mutableIntStateOf(0) }
    var finished by remember { mutableStateOf(false) }
    var flashColor by remember { mutableStateOf<Color?>(null) }
    var rewarded by remember { mutableStateOf(false) }

    LaunchedEffect(finished) {
        while (!finished && secondsLeft > 0) {
            delay(1000L)
            secondsLeft--
        }
        if (secondsLeft <= 0 && !finished) {
            finished = true
        }
    }

    LaunchedEffect(finished) {
        if (finished && !rewarded) {
            rewarded = true
            audio.playCelebration()
            val earned = (score / 10).coerceAtLeast(10)
            onCompleteXp(earned, "Speed Blitz (${course.name}): $score pts!")
        }
    }

    LaunchedEffect(flashColor) {
        if (flashColor != null) {
            delay(180L)
            flashColor = null
        }
    }

    val currentQ = if (questions.isNotEmpty()) questions[qIndex % questions.size] else null
    val timerPulseInf = rememberInfiniteTransition(label = "blitz_timer")
    val timerScale by timerPulseInf.animateFloat(
        initialValue = 1f,
        targetValue = if (secondsLeft <= 10 && !finished) 1.15f else 1f,
        animationSpec = infiniteRepeatable(tween(340, easing = EaseInOutSine), RepeatMode.Reverse),
        label = "ts"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(flashColor?.copy(alpha = 0.25f) ?: PengoBg)
            .navigationBarsPadding()
    ) {
        ArcticAuroraGlow(primaryColor = PengoOrange, secondaryColor = PengoQuestPurple, accentColor = PengoGold)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 18.dp, vertical = 10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(onClick = onClose) {
                    Icon(Icons.Rounded.Close, contentDescription = "Exit Speed Blitz", tint = PengoTextSecondary)
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    modifier = Modifier.graphicsLayer { scaleX = timerScale; scaleY = timerScale }
                ) {
                    Icon(Icons.Rounded.Timer, null, tint = if (secondsLeft <= 10) PengoRed else PengoOrange)
                    Text(
                        "${secondsLeft}s",
                        color = if (secondsLeft <= 10) PengoRed else PengoOrange,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(Icons.Rounded.Bolt, null, tint = PengoGold)
                    Text("$score", color = PengoGold, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
                }
            }

            GlossyProgressBar(
                progress = secondsLeft / 60f,
                fillColor = if (secondsLeft <= 10) PengoRed else PengoOrange,
                trackColor = PengoBorder,
                height = 12.dp,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(14.dp))

            if (finished || currentQ == null) {
                ConfettiBurst(triggerKey = finished)
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    AnimatedPenguinCanvas(size = 136.dp, mood = PenguinMood.EXCITED, celebrating = true)
                    Spacer(Modifier.height(14.dp))
                    Text("BLITZ COMPLETE!", style = MaterialTheme.typography.displaySmall, color = PengoGold, fontWeight = FontWeight.ExtraBold)
                    Spacer(Modifier.height(8.dp))
                    Text("${course.name} • $score points • Best combo x$bestCombo", color = PengoTextSecondary, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(26.dp))
                    PengoButton(
                        text = "PLAY AGAIN",
                        onClick = {
                            secondsLeft = 60
                            score = 0
                            combo = 0
                            bestCombo = 0
                            qIndex = 0
                            rewarded = false
                            finished = false
                        },
                        containerColor = PengoOrange,
                        lipColor = Color(0xFFCC7000),
                        contentColor = PengoBg,
                        leadingContent = { Icon(Icons.Rounded.Refresh, null, tint = PengoBg) },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(12.dp))
                    PengoButton(
                        text = "BACK TO LEARNING",
                        onClick = onClose,
                        containerColor = PengoGreen,
                        lipColor = PengoGreenLip,
                        contentColor = PengoBg,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            } else {
                // Combo Flame Banner
                if (combo >= 2) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .clip(RoundedCornerShape(12.dp))
                            .background(PengoOrange.copy(alpha = 0.22f))
                            .border(1.5.dp, PengoOrange, RoundedCornerShape(12.dp))
                            .padding(horizontal = 14.dp, vertical = 5.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Icon(Icons.Rounded.LocalFireDepartment, null, tint = PengoOrange, modifier = Modifier.size(18.dp))
                            Text("COMBO x$combo!", color = PengoOrange, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold)
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                }

                AnimatedContent(
                    targetState = qIndex,
                    transitionSpec = { (scaleIn(initialScale = 0.94f) + fadeIn(tween(150))) togetherWith fadeOut(tween(100)) },
                    label = "blitz_q",
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        PengoCard(containerColor = PengoSurface, borderColor = PengoQuestPurple, modifier = Modifier.fillMaxWidth()) {
                            Column(
                                modifier = Modifier.padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(course.name.uppercase(), color = PengoQuestPurple, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp)
                                Spacer(Modifier.height(6.dp))
                                Text(currentQ.prompt, color = PengoTextSecondary, fontSize = 14.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                                if (currentQ.targetText.isNotEmpty() && currentQ.targetText != currentQ.prompt) {
                                    Spacer(Modifier.height(8.dp))
                                    Text(currentQ.targetText, color = PengoTextPrimary, fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, textAlign = TextAlign.Center)
                                }
                                if (currentQ.romaji.isNotEmpty()) {
                                    Text(currentQ.romaji, color = PengoBlue, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }

                        val opts = remember(currentQ.id, qIndex) { currentQ.options.shuffled() }
                        opts.forEach { opt ->
                            PengoCard(
                                containerColor = PengoSurface,
                                borderColor = PengoBorder,
                                lipDepth = 3.dp,
                                onClick = {
                                    if (opt == currentQ.correctAnswer) {
                                        combo++
                                        if (combo > bestCombo) bestCombo = combo
                                        score += 10 * combo.coerceAtMost(5)
                                        flashColor = PengoGreen
                                        audio.playComboUp(combo)
                                    } else {
                                        combo = 0
                                        flashColor = PengoRed
                                        audio.playWrong()
                                    }
                                    qIndex++
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    opt,
                                    color = PengoTextPrimary,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp, horizontal = 12.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
