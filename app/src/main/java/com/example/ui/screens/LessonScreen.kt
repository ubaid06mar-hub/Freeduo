package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AllInclusive
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Terminal
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.TrackChanges
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.PengoAudioEngine
import com.example.data.content.SubjectExplanations
import com.example.data.model.Exercise
import com.example.data.model.ExerciseType
import com.example.data.model.OverlayScreen
import com.example.data.model.PenguinMood
import com.example.ui.components.AnimatedPenguinCanvas
import com.example.ui.components.ArcticAuroraGlow
import com.example.ui.components.ConfettiBurst
import com.example.ui.components.GlossyProgressBar
import com.example.ui.components.PengoButton
import com.example.ui.components.PengoCard
import com.example.ui.theme.PengoBg
import com.example.ui.theme.PengoBlue
import com.example.ui.theme.PengoBlueBgTint
import com.example.ui.theme.PengoBlueLip
import com.example.ui.theme.PengoBorder
import com.example.ui.theme.PengoEmerald
import com.example.ui.theme.PengoGold
import com.example.ui.theme.PengoGreen
import com.example.ui.theme.PengoGreenBgTint
import com.example.ui.theme.PengoGreenLip
import com.example.ui.theme.PengoPink
import com.example.ui.theme.PengoQuestPurple
import com.example.ui.theme.PengoRed
import com.example.ui.theme.PengoRedBgTint
import com.example.ui.theme.PengoRedLip
import com.example.ui.theme.PengoSurface
import com.example.ui.theme.PengoSurfaceAlt
import com.example.ui.theme.PengoSurfaceElevated
import com.example.ui.theme.PengoTextMuted
import com.example.ui.theme.PengoTextPrimary
import com.example.ui.theme.PengoTextSecondary
import kotlin.math.roundToInt

private enum class AnswerState { UNCHECKED, CORRECT, WRONG }

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LessonScreen(
    lesson: OverlayScreen.ActiveLesson,
    avatarHat: String,
    audio: PengoAudioEngine,
    onComplete: (accuracyPercent: Int) -> Unit,
    onClose: () -> Unit
) {
    BackHandler(onBack = onClose)

    val queue = remember(lesson) { mutableStateListOf<Exercise>().apply { addAll(lesson.exercises) } }
    val initialTotal = remember(lesson) { lesson.exercises.size.coerceAtLeast(1) }
    var currentIndex by remember(lesson) { mutableIntStateOf(0) }
    var completedCorrectFirstPass by remember(lesson) { mutableIntStateOf(0) }
    var totalChecks by remember(lesson) { mutableIntStateOf(0) }
    var correctChecks by remember(lesson) { mutableIntStateOf(0) }
    var isLessonFinished by remember(lesson) { mutableStateOf(false) }
    val startTimeMs = remember(lesson) { System.currentTimeMillis() }

    // Per-question state
    var answerState by remember(lesson) { mutableStateOf(AnswerState.UNCHECKED) }
    var selectedOption by remember(lesson) { mutableStateOf<String?>(null) }
    val chosenWords = remember(lesson) { mutableStateListOf<Pair<Int, String>>() }
    var matchedLefts by remember(lesson) { mutableStateOf(setOf<String>()) }
    var selectedLeft by remember(lesson) { mutableStateOf<String?>(null) }
    var selectedRight by remember(lesson) { mutableStateOf<String?>(null) }
    var pairFeedbackWrong by remember(lesson) { mutableStateOf(false) }
    var selectedChessCell by remember(lesson) { mutableStateOf<Pair<Int, Int>?>(null) }
    var musicPlayed by remember(lesson) { mutableStateOf(false) }
    var comboStreak by remember(lesson) { mutableIntStateOf(0) }
    var miniConfetti by remember(lesson) { mutableIntStateOf(0) }
    var showHint by remember(lesson) { mutableStateOf(false) }

    val currentExercise = queue.getOrNull(currentIndex)
    val shakeOffset = remember { Animatable(0f) }

    LaunchedEffect(answerState, pairFeedbackWrong) {
        if (answerState == AnswerState.WRONG || pairFeedbackWrong) {
            listOf(-18f, 18f, -12f, 12f, -6f, 6f, 0f).forEach { target ->
                shakeOffset.animateTo(target, tween(45))
            }
        }
    }

    // Auto-play audio on listening/music/learn-first cards
    LaunchedEffect(currentExercise?.id, currentIndex) {
        answerState = AnswerState.UNCHECKED
        selectedOption = null
        chosenWords.clear()
        matchedLefts = emptySet()
        selectedLeft = null
        selectedRight = null
        pairFeedbackWrong = false
        selectedChessCell = null
        musicPlayed = false
        showHint = false

        val ex = currentExercise ?: return@LaunchedEffect
        if ((ex.type == ExerciseType.LISTENING || ex.type == ExerciseType.LEARN_CARD) && ex.speakText.isNotEmpty()) {
            audio.speak(ex.speakText, ex.speakLocale, slow = false)
        } else if (ex.type == ExerciseType.MUSIC_NOTE && ex.musicFrequenciesHz.isNotEmpty()) {
            audio.playPianoNotes(ex.musicFrequenciesHz)
            musicPlayed = true
        }
    }

    if (isLessonFinished) {
        val elapsedSec = ((System.currentTimeMillis() - startTimeMs) / 1000L).coerceAtLeast(3L)
        val accuracy = if (totalChecks > 0) ((correctChecks * 100f) / totalChecks).roundToInt().coerceIn(20, 100) else 100
        LessonCompleteScreen(
            lessonTitle = lesson.title,
            xpEarned = lesson.xpReward,
            accuracyPercent = accuracy,
            elapsedSec = elapsedSec,
            avatarHat = avatarHat,
            onContinue = onClose
        )
        return
    }

    if (currentExercise == null) {
        LaunchedEffect(Unit) {
            val accuracy = if (totalChecks > 0) ((correctChecks * 100f) / totalChecks).roundToInt().coerceIn(20, 100) else 100
            onComplete(accuracy)
            isLessonFinished = true
        }
        return
    }

    val progressFraction = (completedCorrectFirstPass.toFloat() / initialTotal).coerceIn(0f, 1f)
    val canCheck = when (currentExercise.type) {
        ExerciseType.LEARN_CARD -> true
        ExerciseType.MULTIPLE_CHOICE, ExerciseType.LISTENING, ExerciseType.MUSIC_NOTE -> selectedOption != null
        ExerciseType.WORD_BANK -> chosenWords.isNotEmpty()
        ExerciseType.MATCH_PAIRS -> matchedLefts.size >= currentExercise.pairs.size
        ExerciseType.CHESS_PUZZLE -> selectedChessCell != null
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PengoBg)
            .navigationBarsPadding()
    ) {
        ArcticAuroraGlow(
            primaryColor = PengoBlue.copy(alpha = 0.7f),
            secondaryColor = PengoQuestPurple.copy(alpha = 0.55f),
            accentColor = PengoGreen.copy(alpha = 0.5f)
        )
        Column(modifier = Modifier.fillMaxSize()) {
            // Top Progress Bar + Unlimited Energy Pill
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(
                    onClick = onClose,
                    modifier = Modifier.testTag("lesson_close_button")
                ) {
                    Icon(Icons.Rounded.Close, contentDescription = "Exit lesson", tint = PengoTextSecondary, modifier = Modifier.size(28.dp))
                }
                GlossyProgressBar(
                    progress = progressFraction.coerceAtLeast(0.08f),
                    fillColor = PengoGreen,
                    trackColor = PengoBorder,
                    height = 16.dp,
                    modifier = Modifier.weight(1f)
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(3.dp),
                    modifier = Modifier.padding(end = 8.dp)
                ) {
                    Icon(Icons.Rounded.AllInclusive, contentDescription = "Unlimited tries", tint = PengoPink, modifier = Modifier.size(22.dp))
                }
            }

            // Exercise Body with animated slide transition
            AnimatedContent(
                targetState = currentExercise to currentIndex,
                transitionSpec = {
                    (slideInHorizontally(spring(stiffness = Spring.StiffnessMediumLow)) { it / 3 }) togetherWith
                        (slideOutHorizontally(tween(180)) { -it / 3 })
                },
                label = "exercise_transition",
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .graphicsLayer {
                        translationX = shakeOffset.value
                    }
            ) { (ex, _) ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp, vertical = 8.dp)
                ) {
                    // Lesson stage title + animated combo badge + tag
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = lesson.title,
                                color = PengoTextSecondary,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1
                            )
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = ex.tag,
                                color = PengoQuestPurple,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 1.sp
                            )
                        }
                        AnimatedVisibility(
                            visible = comboStreak >= 2,
                            enter = scaleIn(spring(dampingRatio = 0.48f, stiffness = Spring.StiffnessMedium)) + fadeIn(),
                            exit = scaleOut() + fadeOut()
                        ) {
                            Row(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(PengoGold.copy(alpha = 0.16f))
                                    .border(1.dp, PengoGold.copy(alpha = 0.55f), RoundedCornerShape(12.dp))
                                    .padding(horizontal = 10.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(Icons.Rounded.Bolt, contentDescription = null, tint = PengoGold, modifier = Modifier.size(15.dp))
                                Text(
                                    text = "${comboStreak}x",
                                    color = PengoGold,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = ex.prompt,
                        style = MaterialTheme.typography.headlineMedium,
                        color = PengoTextPrimary
                    )
                    if (ex.type != ExerciseType.LEARN_CARD && ex.hint.isNotEmpty()) {
                        Spacer(Modifier.height(8.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (showHint) PengoBlueBgTint else PengoSurface)
                                .border(
                                    1.dp,
                                    if (showHint) PengoBlue.copy(alpha = 0.55f) else PengoBorder,
                                    RoundedCornerShape(12.dp)
                                )
                                .clickable { showHint = !showHint }
                                .padding(horizontal = 12.dp, vertical = 7.dp)
                        ) {
                            AnimatedContent(
                                targetState = showHint,
                                transitionSpec = { (fadeIn(tween(180)) + scaleIn(initialScale = 0.94f)) togetherWith fadeOut(tween(120)) },
                                label = "hint_reveal"
                            ) { expanded ->
                                Text(
                                    text = if (expanded) ex.hint else "Need a tip?",
                                    color = if (expanded) PengoBlue else PengoTextSecondary,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(18.dp))

                    when (ex.type) {
                        ExerciseType.LEARN_CARD -> LearnCardBody(
                            ex = ex,
                            audio = audio,
                            avatarHat = avatarHat
                        )
                        ExerciseType.MULTIPLE_CHOICE -> MultipleChoiceBody(
                            ex = ex,
                            selectedOption = selectedOption,
                            locked = answerState != AnswerState.UNCHECKED,
                            audio = audio,
                            avatarHat = avatarHat,
                            onSelect = { opt ->
                                audio.playPop()
                                selectedOption = opt
                                if (ex.speakText.isNotEmpty() && ex.targetText != opt) {
                                    audio.speak(opt.substringBefore(" ("), ex.speakLocale, false)
                                }
                            }
                        )
                        ExerciseType.LISTENING -> ListeningBody(
                            ex = ex,
                            selectedOption = selectedOption,
                            locked = answerState != AnswerState.UNCHECKED,
                            audio = audio,
                            onSelect = {
                                audio.playPop()
                                selectedOption = it
                            }
                        )
                        ExerciseType.WORD_BANK -> WordBankBody(
                            ex = ex,
                            chosenWords = chosenWords,
                            locked = answerState != AnswerState.UNCHECKED,
                            audio = audio,
                            avatarHat = avatarHat,
                            onPickWord = { idx, word ->
                                audio.playPop()
                                chosenWords.add(idx to word)
                            },
                            onRemoveWord = { pos ->
                                audio.playPop()
                                chosenWords.removeAt(pos)
                            }
                        )
                        ExerciseType.MATCH_PAIRS -> MatchPairsBody(
                            ex = ex,
                            matchedLefts = matchedLefts,
                            selectedLeft = selectedLeft,
                            selectedRight = selectedRight,
                            wrongFlash = pairFeedbackWrong,
                            audio = audio,
                            onTapLeft = { pair ->
                                if (pair.left in matchedLefts) return@MatchPairsBody
                                pairFeedbackWrong = false
                                selectedLeft = pair.left
                                if (!pair.speakLeft.isNullOrEmpty()) {
                                    audio.speak(pair.speakLeft, ex.speakLocale, false)
                                } else {
                                    audio.playPop()
                                }
                                if (selectedRight != null) {
                                    if (pair.right == selectedRight) {
                                        audio.playCorrect()
                                        matchedLefts = matchedLefts + pair.left
                                        selectedLeft = null
                                        selectedRight = null
                                        if (matchedLefts.size >= ex.pairs.size) {
                                            answerState = AnswerState.CORRECT
                                            totalChecks++
                                            correctChecks++
                                        }
                                    } else {
                                        audio.playWrong()
                                        pairFeedbackWrong = true
                                        selectedLeft = null
                                        selectedRight = null
                                    }
                                }
                            },
                            onTapRight = { rightVal ->
                                val alreadyMatched = ex.pairs.any { it.right == rightVal && it.left in matchedLefts }
                                if (alreadyMatched) return@MatchPairsBody
                                pairFeedbackWrong = false
                                selectedRight = rightVal
                                audio.playPop()
                                val leftMatch = selectedLeft
                                if (leftMatch != null) {
                                    val expected = ex.pairs.firstOrNull { it.left == leftMatch }?.right
                                    if (expected == rightVal) {
                                        audio.playCorrect()
                                        matchedLefts = matchedLefts + leftMatch
                                        selectedLeft = null
                                        selectedRight = null
                                        if (matchedLefts.size >= ex.pairs.size) {
                                            answerState = AnswerState.CORRECT
                                            totalChecks++
                                            correctChecks++
                                        }
                                    } else {
                                        audio.playWrong()
                                        pairFeedbackWrong = true
                                        selectedLeft = null
                                        selectedRight = null
                                    }
                                }
                            }
                        )
                        ExerciseType.MUSIC_NOTE -> MusicNoteBody(
                            ex = ex,
                            selectedOption = selectedOption,
                            locked = answerState != AnswerState.UNCHECKED,
                            onPlay = {
                                audio.playPianoNotes(ex.musicFrequenciesHz)
                                musicPlayed = true
                            },
                            onSelect = {
                                audio.playPop()
                                selectedOption = it
                            }
                        )
                        ExerciseType.CHESS_PUZZLE -> ChessPuzzleBody(
                            ex = ex,
                            selectedCell = selectedChessCell,
                            locked = answerState != AnswerState.UNCHECKED,
                            onSelectCell = { r, c ->
                                audio.playPop()
                                selectedChessCell = r to c
                            }
                        )
                    }

                    Spacer(Modifier.height(140.dp))
                }
            }
        }

        // Mini celebratory confetti on combo hits!
        if (miniConfetti > 0) {
            ConfettiBurst(triggerKey = miniConfetti)
        }

        // Bottom CHECK / GOT IT Button (when unchecked)
        if (answerState == AnswerState.UNCHECKED && currentExercise.type != ExerciseType.MATCH_PAIRS) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .background(PengoBg)
                    .padding(horizontal = 20.dp, vertical = 16.dp)
            ) {
                val isLearn = currentExercise.type == ExerciseType.LEARN_CARD
                PengoButton(
                    text = if (isLearn) "GOT IT" else "CHECK",
                    onClick = {
                        if (isLearn) {
                            audio.playCorrect()
                            completedCorrectFirstPass = (completedCorrectFirstPass + 1).coerceAtMost(initialTotal)
                            if (currentIndex + 1 >= queue.size) {
                                val accuracy = if (totalChecks > 0) ((correctChecks * 100f) / totalChecks).roundToInt().coerceIn(20, 100) else 100
                                onComplete(accuracy)
                                isLessonFinished = true
                            } else {
                                currentIndex++
                            }
                            return@PengoButton
                        }
                        totalChecks++
                        val isCorrect = when (currentExercise.type) {
                            ExerciseType.MULTIPLE_CHOICE, ExerciseType.LISTENING, ExerciseType.MUSIC_NOTE ->
                                selectedOption == currentExercise.correctAnswer
                            ExerciseType.WORD_BANK ->
                                chosenWords.map { it.second } == currentExercise.correctWordSequence
                            ExerciseType.CHESS_PUZZLE ->
                                selectedChessCell == (currentExercise.chessTargetRow to currentExercise.chessTargetCol)
                            ExerciseType.MATCH_PAIRS, ExerciseType.LEARN_CARD -> true
                        }
                        if (isCorrect) {
                            correctChecks++
                            comboStreak++
                            if (comboStreak >= 2) {
                                audio.playComboUp(comboStreak)
                                miniConfetti++
                            } else {
                                audio.playCorrect()
                            }
                            answerState = AnswerState.CORRECT
                        } else {
                            comboStreak = 0
                            audio.playWrong()
                            answerState = AnswerState.WRONG
                            // Re-queue for mastery (unlimited retries!)
                            queue.add(currentExercise)
                        }
                    },
                    enabled = canCheck,
                    shimmer = canCheck,
                    containerColor = if (isLearn) PengoBlue else PengoGreen,
                    lipColor = if (isLearn) PengoBlueLip else PengoGreenLip,
                    tag = "lesson_check_button",
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        // Animated Feedback Drawer (Correct = Green, Wrong = Red)
        AnimatedVisibility(
            visible = answerState != AnswerState.UNCHECKED,
            enter = slideInVertically(spring(dampingRatio = 0.72f, stiffness = Spring.StiffnessMediumLow)) { it } + fadeIn(tween(150)),
            exit = slideOutVertically(tween(180)) { it } + fadeOut(tween(140)),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            val isCorrect = answerState == AnswerState.CORRECT
            val drawerShape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(drawerShape)
                    .background(if (isCorrect) PengoGreenBgTint else PengoRedBgTint)
                    .border(
                        width = 1.dp,
                        color = if (isCorrect) PengoGreen.copy(alpha = 0.45f) else PengoRed.copy(alpha = 0.45f),
                        shape = drawerShape
                    )
                    .padding(horizontal = 20.dp, vertical = 20.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = if (isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Cancel,
                        contentDescription = null,
                        tint = if (isCorrect) PengoGreen else PengoRed,
                        modifier = Modifier.size(32.dp)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isCorrect) {
                                if (comboStreak >= 2) "🔥 $comboStreak in a row! Amazing!" else "Awesome! Spot on!"
                            } else "Keep going — unlimited tries!",
                            color = if (isCorrect) PengoGreen else PengoRed,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                        if (!isCorrect) {
                            val expected = when (currentExercise.type) {
                                ExerciseType.WORD_BANK -> currentExercise.correctWordSequence.joinToString(" ")
                                ExerciseType.CHESS_PUZZLE -> currentExercise.hint.ifEmpty { "Try the highlighted tactic square!" }
                                else -> currentExercise.correctAnswer
                            }
                            Text(
                                text = "Answer: $expected",
                                color = PengoTextPrimary,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    AnimatedPenguinCanvas(
                        size = 54.dp,
                        mood = if (isCorrect) PenguinMood.EXCITED else PenguinMood.ENCOURAGING,
                        hat = avatarHat,
                        celebrating = isCorrect
                    )
                }
                Spacer(Modifier.height(14.dp))
                PengoButton(
                    text = if (isCorrect) "CONTINUE" else "GOT IT",
                    onClick = {
                        if (isCorrect) {
                            completedCorrectFirstPass = (completedCorrectFirstPass + 1).coerceAtMost(initialTotal)
                        }
                        if (currentIndex + 1 >= queue.size) {
                            val accuracy = if (totalChecks > 0) ((correctChecks * 100f) / totalChecks).roundToInt().coerceIn(20, 100) else 100
                            onComplete(accuracy)
                            isLessonFinished = true
                        } else {
                            currentIndex++
                        }
                    },
                    containerColor = if (isCorrect) PengoGreen else PengoRed,
                    lipColor = if (isCorrect) PengoGreenLip else PengoRedLip,
                    contentColor = if (isCorrect) PengoBg else Color.White,
                    tag = "lesson_continue_button",
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun LearnCardBody(
    ex: Exercise,
    audio: PengoAudioEngine,
    avatarHat: String
) {
    val popScale = remember(ex.id) { Animatable(0.90f) }
    val slideOffset = remember(ex.id) { Animatable(18f) }
    LaunchedEffect(ex.id) {
        popScale.animateTo(1f, spring(dampingRatio = 0.62f, stiffness = Spring.StiffnessMediumLow))
    }
    LaunchedEffect(ex.id) {
        slideOffset.animateTo(0f, spring(dampingRatio = 0.78f, stiffness = Spring.StiffnessMediumLow))
    }

    val hasExample = ex.exampleCode.isNotEmpty() || ex.exampleOutput.isNotEmpty()
    val isSubjectConcept = ex.speakText.isEmpty() || hasExample
    val accentColor = if (ex.isCodeConcept) PengoEmerald else PengoBlue
    val badgeLabel = when {
        ex.isCodeConcept -> "CODE CONCEPT"
        hasExample -> "KEY CONCEPT"
        else -> "LEARN FIRST"
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX = popScale.value
                scaleY = popScale.value
                translationY = slideOffset.value
            },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Coach row with crisp rounded bubble
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            AnimatedPenguinCanvas(size = 72.dp, mood = PenguinMood.EXCITED, hat = avatarHat, celebrating = false)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(18.dp))
                    .background(
                        Brush.horizontalGradient(
                            listOf(PengoSurfaceElevated, PengoSurface)
                        )
                    )
                    .border(1.dp, accentColor.copy(alpha = 0.35f), RoundedCornerShape(18.dp))
                    .padding(horizontal = 14.dp, vertical = 12.dp)
            ) {
                Text(
                    text = if (ex.speakText.isNotEmpty()) {
                        "Learn this phrase first — tap the card to hear it spoken."
                    } else {
                        "Read what it does and check the example before your quiz."
                    },
                    color = PengoTextSecondary,
                    fontSize = 13.sp,
                    lineHeight = 18.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        // Redesigned layered teaching card
        val cardShape = RoundedCornerShape(22.dp)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(cardShape)
                .background(
                    Brush.verticalGradient(
                        listOf(PengoSurfaceElevated, PengoSurface)
                    )
                )
                .border(1.5.dp, accentColor.copy(alpha = 0.45f), cardShape)
                .clickable(enabled = ex.speakText.isNotEmpty()) {
                    audio.speak(ex.speakText, ex.speakLocale, slow = false)
                }
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Top badge & topic pill row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(accentColor.copy(alpha = 0.16f))
                        .border(1.dp, accentColor.copy(alpha = 0.45f), RoundedCornerShape(10.dp))
                        .padding(horizontal = 10.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Icon(
                        imageVector = if (ex.isCodeConcept) Icons.Rounded.Code else Icons.Rounded.Lightbulb,
                        contentDescription = null,
                        tint = accentColor,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = badgeLabel,
                        color = accentColor,
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 0.8.sp
                    )
                }
                if (ex.romaji.isNotEmpty() && isSubjectConcept) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(PengoSurfaceAlt)
                            .border(1.dp, PengoBorder, RoundedCornerShape(10.dp))
                            .padding(horizontal = 10.dp, vertical = 5.dp)
                    ) {
                        Text(
                            text = ex.romaji,
                            color = PengoTextSecondary,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1
                        )
                    }
                }
            }

            // Hero concept display (sleek dark terminal header for code concepts)
            if (ex.isCodeConcept) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(PengoBg)
                        .border(1.dp, PengoBorder, RoundedCornerShape(16.dp))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(PengoSurfaceAlt.copy(alpha = 0.6f))
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(Modifier.size(9.dp).clip(CircleShape).background(PengoRed.copy(alpha = 0.85f)))
                        Box(Modifier.size(9.dp).clip(CircleShape).background(PengoGold.copy(alpha = 0.85f)))
                        Box(Modifier.size(9.dp).clip(CircleShape).background(PengoEmerald.copy(alpha = 0.85f)))
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = ex.romaji.ifEmpty { "syntax" },
                            color = PengoTextMuted,
                            fontSize = 11.sp,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    Text(
                        text = ex.targetText,
                        color = PengoEmerald,
                        fontSize = if (ex.targetText.length > 18) 22.sp else 28.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 18.dp)
                    )
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = ex.targetText,
                        color = PengoTextPrimary,
                        fontSize = if (ex.targetText.length > 18) 26.sp else 34.sp,
                        lineHeight = if (ex.targetText.length > 18) 32.sp else 40.sp,
                        fontWeight = FontWeight.ExtraBold,
                        textAlign = TextAlign.Center
                    )
                    if (ex.romaji.isNotEmpty() && !isSubjectConcept) {
                        Text(
                            text = ex.romaji,
                            color = PengoBlue,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            // WHAT IT MEANS / DOES callout box
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        Brush.verticalGradient(
                            listOf(PengoGreen.copy(alpha = 0.14f), PengoGreenBgTint.copy(alpha = 0.85f))
                        )
                    )
                    .border(1.dp, PengoGreen.copy(alpha = 0.50f), RoundedCornerShape(16.dp))
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Text(
                    text = if (isSubjectConcept) {
                        if (ex.isCodeConcept) "WHAT IT DOES" else "WHAT IT MEANS"
                    } else "MEANING",
                    color = PengoGreen,
                    fontSize = 10.5.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 0.9.sp
                )
                Text(
                    text = ex.correctAnswer,
                    color = if (isSubjectConcept) PengoTextPrimary else PengoGreen,
                    fontSize = if (isSubjectConcept) 15.5.sp else 22.sp,
                    lineHeight = if (isSubjectConcept) 22.sp else 28.sp,
                    fontWeight = if (isSubjectConcept) FontWeight.SemiBold else FontWeight.ExtraBold,
                    textAlign = if (isSubjectConcept) TextAlign.Start else TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // EXAMPLE & RESULT nested terminal/example card
            if (hasExample) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(PengoBg)
                        .border(1.dp, PengoGold.copy(alpha = 0.35f), RoundedCornerShape(16.dp))
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = if (ex.isCodeConcept) Icons.Rounded.Terminal else Icons.Rounded.Lightbulb,
                            contentDescription = null,
                            tint = PengoGold,
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = if (ex.isCodeConcept) "EXAMPLE CODE" else "EXAMPLE",
                            color = PengoGold,
                            fontSize = 10.5.sp,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 0.8.sp
                        )
                    }
                    if (ex.exampleCode.isNotEmpty()) {
                        Text(
                            text = ex.exampleCode,
                            color = PengoTextPrimary,
                            fontSize = 14.sp,
                            lineHeight = 20.sp,
                            fontFamily = if (ex.isCodeConcept) FontFamily.Monospace else FontFamily.Default,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    if (ex.exampleOutput.isNotEmpty()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(10.dp))
                                .background(PengoEmerald.copy(alpha = 0.12f))
                                .border(1.dp, PengoEmerald.copy(alpha = 0.40f), RoundedCornerShape(10.dp))
                                .padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = PengoEmerald,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = "Result: ${ex.exampleOutput}",
                                color = PengoEmerald,
                                fontSize = 13.5.sp,
                                lineHeight = 18.sp,
                                fontFamily = if (ex.isCodeConcept) FontFamily.Monospace else FontFamily.Default,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Quick tip footer
            if (ex.hint.isNotEmpty()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 2.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Lightbulb,
                        contentDescription = null,
                        tint = PengoBlue.copy(alpha = 0.8f),
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = ex.hint,
                        color = PengoTextSecondary,
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.Medium,
                        lineHeight = 17.sp
                    )
                }
            }
        }

        // Audio buttons for spoken language cards
        if (ex.speakText.isNotEmpty()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                PengoButton(
                    text = "LISTEN",
                    onClick = { audio.speak(ex.speakText, ex.speakLocale, slow = false) },
                    containerColor = PengoBlue,
                    lipColor = PengoBlueLip,
                    height = 50.dp,
                    modifier = Modifier.weight(1f),
                    leadingContent = {
                        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null, tint = PengoBg, modifier = Modifier.size(22.dp))
                    }
                )
                PengoButton(
                    text = "SLOW",
                    onClick = { audio.speak(ex.speakText, ex.speakLocale, slow = true) },
                    containerColor = PengoSurface,
                    lipColor = PengoBorder,
                    borderColor = PengoBlue,
                    contentColor = PengoBlue,
                    height = 50.dp,
                    modifier = Modifier.width(124.dp),
                    leadingContent = {
                        Icon(Icons.Rounded.SlowMotionVideo, contentDescription = null, tint = PengoBlue, modifier = Modifier.size(22.dp))
                    }
                )
            }
        }
    }
}

@Composable
private fun MultipleChoiceBody(
    ex: Exercise,
    selectedOption: String?,
    locked: Boolean,
    audio: PengoAudioEngine,
    avatarHat: String,
    onSelect: (String) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        AnimatedPenguinCanvas(size = 78.dp, mood = PenguinMood.THINKING, hat = avatarHat)
        Box(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(18.dp))
                .background(Brush.horizontalGradient(listOf(PengoSurfaceElevated, PengoSurface)))
                .border(1.5.dp, PengoBorder, RoundedCornerShape(18.dp))
                .clickable(enabled = ex.speakText.isNotEmpty()) {
                    audio.speak(ex.speakText, ex.speakLocale, false)
                }
                .padding(14.dp)
        ) {
            if (ex.targetText.isNotEmpty()) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (ex.speakText.isNotEmpty()) {
                        Icon(
                            Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = "Speak",
                            tint = PengoBlue,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Column {
                        if (ex.romaji.isNotEmpty()) {
                            Text(ex.romaji, color = PengoBlue, fontSize = 12.5.sp, fontWeight = FontWeight.SemiBold)
                        }
                        Text(
                            text = ex.targetText,
                            color = PengoTextPrimary,
                            fontSize = if (ex.targetText.length > 18) 20.sp else 24.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }
            } else {
                Text(
                    text = "You just learned this — pick the right answer!",
                    color = PengoTextSecondary,
                    fontSize = 13.5.sp,
                    lineHeight = 18.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }

    Spacer(Modifier.height(22.dp))
    val letters = listOf("A", "B", "C", "D")
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        ex.options.forEachIndexed { idx, option ->
            val selected = selectedOption == option
            val isCode = remember(option) { SubjectExplanations.looksLikeCode(option) }
            KeycapOptionCard(
                keyLabel = letters.getOrElse(idx) { "${idx + 1}" },
                text = option,
                selected = selected,
                isCode = isCode,
                enabled = !locked,
                onClick = { onSelect(option) }
            )
        }
    }
}

@Composable
private fun ListeningBody(
    ex: Exercise,
    selectedOption: String?,
    locked: Boolean,
    audio: PengoAudioEngine,
    onSelect: (String) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(14.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically
    ) {
        PengoButton(
            text = "LISTEN",
            onClick = { audio.speak(ex.speakText, ex.speakLocale, slow = false) },
            containerColor = PengoBlue,
            lipColor = PengoBlueLip,
            height = 72.dp,
            modifier = Modifier.weight(1f),
            leadingContent = {
                Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null, tint = PengoBg, modifier = Modifier.size(28.dp))
            }
        )
        PengoButton(
            text = "SLOW",
            onClick = { audio.speak(ex.speakText, ex.speakLocale, slow = true) },
            containerColor = PengoSurface,
            lipColor = PengoBorder,
            borderColor = PengoBlue,
            contentColor = PengoBlue,
            height = 72.dp,
            modifier = Modifier.width(118.dp),
            leadingContent = {
                Icon(Icons.Rounded.SlowMotionVideo, contentDescription = null, tint = PengoBlue, modifier = Modifier.size(24.dp))
            }
        )
    }

    Spacer(Modifier.height(12.dp))
    if (ex.romaji.isNotEmpty()) {
        Text(
            "(${ex.romaji})",
            color = PengoTextMuted,
            fontSize = 13.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
    Spacer(Modifier.height(18.dp))
    val letters = listOf("A", "B", "C", "D")
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        ex.options.forEachIndexed { idx, option ->
            val selected = selectedOption == option
            KeycapOptionCard(
                keyLabel = letters.getOrElse(idx) { "${idx + 1}" },
                text = option,
                selected = selected,
                isCode = false,
                enabled = !locked,
                onClick = { onSelect(option) }
            )
        }
    }
}

@Composable
private fun KeycapOptionCard(
    keyLabel: String,
    text: String,
    selected: Boolean,
    isCode: Boolean,
    enabled: Boolean,
    onClick: () -> Unit
) {
    val scale by animateFloatAsState(
        targetValue = if (selected) 1.015f else 1f,
        animationSpec = spring(dampingRatio = 0.55f, stiffness = Spring.StiffnessMedium),
        label = "mcq_scale"
    )
    val bgColor by animateColorAsState(
        targetValue = if (selected) PengoBlueBgTint else PengoSurface,
        animationSpec = tween(160),
        label = "mcq_bg"
    )
    val borderColor by animateColorAsState(
        targetValue = if (selected) PengoBlue else PengoBorder,
        animationSpec = tween(160),
        label = "mcq_border"
    )
    val badgeBg by animateColorAsState(
        targetValue = if (selected) PengoBlue else PengoSurfaceAlt,
        animationSpec = tween(160),
        label = "mcq_badge_bg"
    )
    val badgeText by animateColorAsState(
        targetValue = if (selected) PengoBg else PengoTextSecondary,
        animationSpec = tween(160),
        label = "mcq_badge_text"
    )

    PengoCard(
        containerColor = bgColor,
        borderColor = borderColor,
        borderWidth = if (selected) 2.dp else 1.5.dp,
        lipDepth = 3.dp,
        onClick = if (enabled) onClick else null,
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(badgeBg)
                    .border(1.dp, if (selected) PengoBlue else PengoBorder, RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = keyLabel,
                    color = badgeText,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
            Text(
                text = text,
                color = if (selected) PengoBlue else PengoTextPrimary,
                fontSize = if (isCode) 16.sp else 17.sp,
                fontFamily = if (isCode) FontFamily.Monospace else FontFamily.Default,
                fontWeight = if (isCode) FontWeight.Bold else FontWeight.ExtraBold,
                modifier = Modifier.weight(1f)
            )
            if (selected) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = "Selected",
                    tint = PengoBlue,
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun WordBankBody(
    ex: Exercise,
    chosenWords: List<Pair<Int, String>>,
    locked: Boolean,
    audio: PengoAudioEngine,
    avatarHat: String,
    onPickWord: (Int, String) -> Unit,
    onRemoveWord: (Int) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        AnimatedPenguinCanvas(size = 86.dp, mood = PenguinMood.WAVE, hat = avatarHat)
        Box(
            modifier = Modifier
                .weight(1f)
                .clip(RoundedCornerShape(16.dp))
                .background(PengoSurface)
                .border(2.dp, PengoBorder, RoundedCornerShape(16.dp))
                .clickable { if (ex.speakText.isNotEmpty()) audio.speak(ex.speakText, ex.speakLocale, false) }
                .padding(14.dp)
        ) {
            Column {
                if (ex.romaji.isNotEmpty()) {
                    Text(ex.romaji, color = PengoTextSecondary, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (ex.speakText.isNotEmpty()) {
                        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Listen", tint = PengoBlue, modifier = Modifier.size(22.dp))
                    }
                    Text(ex.targetText, color = PengoTextPrimary, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
                }
            }
        }
    }

    Spacer(Modifier.height(22.dp))
    // Answer line tray
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(104.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(PengoSurface.copy(alpha = 0.55f))
            .border(2.dp, PengoBorder, RoundedCornerShape(16.dp))
            .padding(12.dp),
        contentAlignment = Alignment.TopStart
    ) {
        if (chosenWords.isEmpty()) {
            Text("Tap words below to build your answer", color = PengoTextMuted, fontSize = 14.sp, modifier = Modifier.align(Alignment.Center))
        } else {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                chosenWords.forEachIndexed { pos, (_, word) ->
                    PengoCard(
                        containerColor = PengoBlueBgTint,
                        borderColor = PengoBlue,
                        lipDepth = 2.dp,
                        cornerRadius = 12.dp,
                        onClick = if (!locked) { { onRemoveWord(pos) } } else null
                    ) {
                        Text(
                            word,
                            color = PengoTextPrimary,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.ExtraBold,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)
                        )
                    }
                }
            }
        }
    }

    Spacer(Modifier.height(26.dp))
    // Available word bank
    val usedIndices = chosenWords.map { it.first }.toSet()
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        ex.wordBankWords.forEachIndexed { idx, word ->
            val used = idx in usedIndices
            if (used) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(PengoBorder.copy(alpha = 0.45f))
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Text(word, color = Color.Transparent, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold)
                }
            } else {
                PengoCard(
                    containerColor = PengoSurface,
                    borderColor = PengoBorder,
                    lipDepth = 3.dp,
                    cornerRadius = 12.dp,
                    onClick = if (!locked) { { onPickWord(idx, word) } } else null
                ) {
                    Text(
                        word,
                        color = PengoTextPrimary,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 11.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun MatchPairsBody(
    ex: Exercise,
    matchedLefts: Set<String>,
    selectedLeft: String?,
    selectedRight: String?,
    wrongFlash: Boolean,
    audio: PengoAudioEngine,
    onTapLeft: (com.example.data.model.MatchPair) -> Unit,
    onTapRight: (String) -> Unit
) {
    val shuffledRight = remember(ex.id) { ex.pairs.map { it.right }.shuffled() }
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            ex.pairs.forEach { pair ->
                val matched = pair.left in matchedLefts
                val selected = selectedLeft == pair.left
                PengoCard(
                    containerColor = when {
                        matched -> PengoGreenBgTint
                        selected -> PengoBlueBgTint
                        else -> PengoSurface
                    },
                    borderColor = when {
                        matched -> PengoGreen.copy(alpha = 0.4f)
                        selected -> PengoBlue
                        else -> PengoBorder
                    },
                    onClick = if (!matched) { { onTapLeft(pair) } } else null,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        pair.left,
                        color = when {
                            matched -> PengoGreen.copy(alpha = 0.6f)
                            selected -> PengoBlue
                            else -> PengoTextPrimary
                        },
                        fontSize = 17.sp,
                        fontWeight = FontWeight.ExtraBold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 18.dp, horizontal = 8.dp)
                    )
                }
            }
        }
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            shuffledRight.forEach { rightText ->
                val matched = ex.pairs.any { it.right == rightText && it.left in matchedLefts }
                val selected = selectedRight == rightText
                PengoCard(
                    containerColor = when {
                        matched -> PengoGreenBgTint
                        selected -> PengoBlueBgTint
                        else -> PengoSurface
                    },
                    borderColor = when {
                        matched -> PengoGreen.copy(alpha = 0.4f)
                        selected -> PengoBlue
                        else -> PengoBorder
                    },
                    onClick = if (!matched) { { onTapRight(rightText) } } else null,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        rightText,
                        color = when {
                            matched -> PengoGreen.copy(alpha = 0.6f)
                            selected -> PengoBlue
                            else -> PengoTextPrimary
                        },
                        fontSize = 16.sp,
                        fontWeight = FontWeight.ExtraBold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 18.dp, horizontal = 8.dp)
                    )
                }
            }
        }
    }
    if (wrongFlash) {
        Spacer(Modifier.height(12.dp))
        Text("Not a match — try again!", color = PengoRed, fontWeight = FontWeight.Bold, fontSize = 14.sp)
    }
}

@Composable
private fun MusicNoteBody(
    ex: Exercise,
    selectedOption: String?,
    locked: Boolean,
    onPlay: () -> Unit,
    onSelect: (String) -> Unit
) {
    val transition = rememberInfiniteTransition(label = "eq")
    val bar by transition.animateFloat(0.4f, 1f, infiniteRepeatable(tween(420)), label = "bar")

    PengoCard(
        containerColor = PengoSurface,
        borderColor = PengoQuestPurple,
        onClick = onPlay,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(PengoQuestPurple),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Rounded.PlayArrow, contentDescription = "Play piano notes", tint = Color.White, modifier = Modifier.size(34.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(ex.musicNoteLabel.ifEmpty { "Tap to play chord" }, color = PengoTextPrimary, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
                Text("Real offline synthesized piano", color = PengoTextSecondary, fontSize = 13.sp)
            }
            Row(horizontalArrangement = Arrangement.spacedBy(3.dp), verticalAlignment = Alignment.Bottom, modifier = Modifier.height(28.dp)) {
                listOf(0.7f, 1f, 0.55f, 0.85f).forEachIndexed { idx, base ->
                    val h = ((base * if (idx % 2 == 0) bar else 1.2f - bar * 0.4f).coerceIn(0.25f, 1f) * 26).dp
                    Box(Modifier.width(5.dp).height(h).clip(CircleShape).background(PengoQuestPurple))
                }
            }
        }
    }

    Spacer(Modifier.height(22.dp))
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        ex.options.forEach { option ->
            val selected = selectedOption == option
            PengoCard(
                containerColor = if (selected) PengoBlueBgTint else PengoSurface,
                borderColor = if (selected) PengoBlue else PengoBorder,
                onClick = if (!locked) { { onSelect(option) } } else null,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(Icons.Rounded.MusicNote, contentDescription = null, tint = if (selected) PengoBlue else PengoQuestPurple)
                    Text(option, color = if (selected) PengoBlue else PengoTextPrimary, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
                }
            }
        }
    }
}

@Composable
private fun ChessPuzzleBody(
    ex: Exercise,
    selectedCell: Pair<Int, Int>?,
    locked: Boolean,
    onSelectCell: (Int, Int) -> Unit
) {
    val n = ex.chessBoardSize
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .border(3.dp, PengoEmerald, RoundedCornerShape(16.dp))
    ) {
        for (r in 0 until n) {
            Row(modifier = Modifier.fillMaxWidth()) {
                for (c in 0 until n) {
                    val isLight = (r + c) % 2 == 0
                    val isFrom = (r == ex.chessFromRow && c == ex.chessFromCol)
                    val isSelected = selectedCell == (r to c)
                    val piece = ex.chessPieces.firstOrNull { it.row == r && it.col == c }
                    val bg = when {
                        isSelected -> PengoBlue
                        isFrom -> PengoGold.copy(alpha = 0.65f)
                        isLight -> Color(0xFFE8EDF0)
                        else -> Color(0xFF4F826A)
                    }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(1f)
                            .background(bg)
                            .clickable(enabled = !locked) { onSelectCell(r, c) },
                        contentAlignment = Alignment.Center
                    ) {
                        if (piece != null) {
                            Text(
                                text = piece.symbol,
                                fontSize = 32.sp,
                                color = if (piece.isWhite) Color.White else Color(0xFF141E24),
                                fontWeight = FontWeight.Bold
                            )
                        } else if (isSelected) {
                            Box(Modifier.size(18.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.8f)))
                        }
                    }
                }
            }
        }
    }
    Spacer(Modifier.height(12.dp))
    Text(
        ex.targetText.ifEmpty { "Tap the winning square!" },
        color = PengoEmerald,
        fontSize = 14.sp,
        fontWeight = FontWeight.ExtraBold,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
private fun LessonCompleteScreen(
    lessonTitle: String,
    xpEarned: Int,
    accuracyPercent: Int,
    elapsedSec: Long,
    avatarHat: String,
    onContinue: () -> Unit
) {
    var revealed by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { revealed = true }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PengoBg)
            .navigationBarsPadding()
    ) {
        ArcticAuroraGlow(
            primaryColor = PengoGold,
            secondaryColor = PengoGreen,
            accentColor = PengoBlue
        )
        ConfettiBurst(triggerKey = lessonTitle)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            AnimatedVisibility(
                visible = revealed,
                enter = scaleIn(
                    initialScale = 0.65f,
                    animationSpec = spring(dampingRatio = 0.50f, stiffness = Spring.StiffnessMediumLow)
                ) + fadeIn(tween(260))
            ) {
                AnimatedPenguinCanvas(
                    size = 160.dp,
                    mood = PenguinMood.EXCITED,
                    hat = avatarHat,
                    celebrating = true
                )
            }
            Spacer(Modifier.height(18.dp))
            AnimatedVisibility(
                visible = revealed,
                enter = slideInVertically(tween(340, delayMillis = 80)) { 28 } + fadeIn(tween(320, delayMillis = 80))
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        "Lesson Complete!",
                        style = MaterialTheme.typography.displayLarge,
                        color = PengoGold,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        lessonTitle,
                        style = MaterialTheme.typography.titleMedium,
                        color = PengoTextSecondary
                    )
                }
            }
            Spacer(Modifier.height(28.dp))

            val animatedXp by animateIntAsState(
                targetValue = if (revealed) xpEarned else 0,
                animationSpec = tween(760, easing = FastOutSlowInEasing),
                label = "xp_count"
            )
            val animatedAcc by animateIntAsState(
                targetValue = if (revealed) accuracyPercent else 0,
                animationSpec = tween(900, easing = FastOutSlowInEasing),
                label = "acc_count"
            )
            val animatedSec by animateIntAsState(
                targetValue = if (revealed) elapsedSec.toInt() else 0,
                animationSpec = tween(700, easing = FastOutSlowInEasing),
                label = "sec_count"
            )

            AnimatedVisibility(
                visible = revealed,
                enter = slideInVertically(spring(dampingRatio = 0.68f, stiffness = Spring.StiffnessMediumLow)) { 42 } + fadeIn(tween(340, delayMillis = 150))
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatResultBox("TOTAL XP", "+$animatedXp", PengoGold, Icons.Rounded.Bolt, Modifier.weight(1f))
                    StatResultBox("ACCURACY", "$animatedAcc%", PengoGreen, Icons.Rounded.TrackChanges, Modifier.weight(1f))
                    StatResultBox("SPEED", "${animatedSec}s", PengoBlue, Icons.Rounded.Timer, Modifier.weight(1f))
                }
            }

            Spacer(Modifier.height(44.dp))
            AnimatedVisibility(
                visible = revealed,
                enter = slideInVertically(tween(360, delayMillis = 220)) { 36 } + fadeIn(tween(300, delayMillis = 220))
            ) {
                PengoButton(
                    text = "CONTINUE",
                    onClick = onContinue,
                    shimmer = true,
                    containerColor = PengoBlue,
                    lipColor = PengoBlueLip,
                    tag = "lesson_finish_continue",
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun StatResultBox(
    label: String,
    value: String,
    color: Color,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(color)
            .padding(2.dp)
    ) {
        Text(
            label,
            color = PengoBg,
            fontSize = 11.sp,
            fontWeight = FontWeight.ExtraBold,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 6.dp)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(PengoBg)
                .padding(vertical = 14.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(18.dp))
                Text(value, color = color, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
            }
        }
    }
}
