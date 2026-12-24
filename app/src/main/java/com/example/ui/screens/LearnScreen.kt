package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.EaseInOutSine
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AllInclusive
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PersonAdd
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.content.CourseCatalog
import com.example.data.db.EnrolledCourseEntity
import com.example.data.db.LessonProgressEntity
import com.example.data.db.UserProfileEntity
import com.example.data.model.CourseData
import com.example.data.model.PathNodeData
import com.example.data.model.PathNodeType
import com.example.data.model.PenguinMood
import com.example.data.model.UnitData
import com.example.ui.components.AnimatedPenguinCanvas
import com.example.ui.components.ArcticAuroraGlow
import com.example.ui.components.CourseFlagBadge
import com.example.ui.components.GlossyProgressBar
import com.example.ui.components.PengoCard
import com.example.ui.components.SnowParticles
import com.example.ui.theme.PengoBg
import com.example.ui.theme.PengoBlue
import com.example.ui.theme.PengoBlueBgTint
import com.example.ui.theme.PengoBorder
import com.example.ui.theme.PengoBorderDark
import com.example.ui.theme.PengoGold
import com.example.ui.theme.PengoGoldLip
import com.example.ui.theme.PengoGreen
import com.example.ui.theme.PengoGreenLip
import com.example.ui.theme.PengoOrange
import com.example.ui.theme.PengoPink
import com.example.ui.theme.PengoSnow
import com.example.ui.theme.PengoSurface
import com.example.ui.theme.PengoSurfaceElevated
import com.example.ui.theme.PengoTextMuted
import com.example.ui.theme.PengoTextPrimary
import com.example.ui.theme.PengoTextSecondary
import java.util.Locale
import kotlin.math.sin

@Composable
fun LearnScreen(
    profile: UserProfileEntity,
    course: CourseData,
    enrolledCourses: List<EnrolledCourseEntity>,
    lessonProgressMap: Map<String, LessonProgressEntity>,
    courseSwitcherOpen: Boolean,
    onToggleCourseSwitcher: () -> Unit,
    onSwitchCourse: (String) -> Unit,
    onOpenCoursePicker: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenSections: () -> Unit,
    onOpenGuidebook: (UnitData) -> Unit,
    onOpenNode: (Int, Int, PathNodeData) -> Unit,
    onOpenShop: () -> Unit,
    onOpenChessBots: () -> Unit,
    onOpenSpeedBlitz: () -> Unit
) {
    val activeEnrollment = enrolledCourses.firstOrNull { it.courseId == course.id }
    val sectionIndex = (activeEnrollment?.currentSectionIndex ?: 0).coerceIn(0, course.sections.lastIndex)
    val courseScore = activeEnrollment?.score ?: 1.0
    val totalStages = CourseCatalog.totalStageCount(course)

    // Build ordered list of ALL units across the entire course starting at current section
    val orderedSections = remember(course.id, sectionIndex) {
        course.sections.drop(sectionIndex) + course.sections.take(sectionIndex)
    }
    val allEntries = remember(orderedSections) {
        orderedSections.flatMap { sec -> sec.units.map { u -> Triple(sec.index, u.index, u) } }
    }
    val listState = rememberLazyListState()
    LaunchedEffect(course.id, sectionIndex) {
        listState.scrollToItem(0)
    }
    val firstIncomplete = allEntries.firstNotNullOfOrNull { (sIdx, uIdx, unit) ->
        unit.nodes.firstOrNull { node ->
            val key = "${course.id}_s${sIdx}_u${uIdx}_n${node.index}"
            (lessonProgressMap[key]?.completedCount ?: 0) == 0
        }?.let { node -> Triple(sIdx, uIdx, node.index) }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PengoBg)
    ) {
        ArcticAuroraGlow()
        // Ambient drifting winter snowfall (matches reference screenshots!)
        SnowParticles(enabled = profile.snowfallEnabled)

        Column(modifier = Modifier.fillMaxSize()) {
            // Sticky top stats bar
            LearnTopBar(
                profile = profile,
                course = course,
                courseScore = courseScore,
                onAvatarClick = onOpenProfile,
                onCourseClick = onToggleCourseSwitcher,
                onUnlimitedClick = onOpenShop
            )

            // Expandable Course Switcher panel (matches screenshot 5!)
            AnimatedVisibility(
                visible = courseSwitcherOpen,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                CourseSwitcherDrawer(
                    activeCourse = course,
                    courseScore = courseScore,
                    enrolledCourses = enrolledCourses,
                    onSelectCourse = onSwitchCourse,
                    onAddCourse = onOpenCoursePicker
                )
            }

            // Scrolling Learning Path — unique non-repeating stages
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(top = 8.dp, bottom = 100.dp, start = 16.dp, end = 16.dp)
            ) {
                // Crisp Course Progress Summary Header Card
                item(key = "course_progress_summary") {
                    val playableNodes = remember(allEntries) {
                        allEntries.flatMap { (sIdx, uIdx, unit) ->
                            unit.nodes.filter { it.exercises.isNotEmpty() || it.type == PathNodeType.CHEST }
                                .map { node -> Triple(sIdx, uIdx, node) }
                        }
                    }
                    val totalPlayable = playableNodes.size.coerceAtLeast(1)
                    val completedNodes = playableNodes.count { (sIdx, uIdx, node) ->
                        val key = "${course.id}_s${sIdx}_u${uIdx}_n${node.index}"
                        (lessonProgressMap[key]?.completedCount ?: 0) > 0
                    }
                    val pct = ((completedNodes * 100f) / totalPlayable).toInt().coerceIn(0, 100)
                    val resumeTarget = playableNodes.firstOrNull { (sIdx, uIdx, node) ->
                        val key = "${course.id}_s${sIdx}_u${uIdx}_n${node.index}"
                        (lessonProgressMap[key]?.completedCount ?: 0) == 0
                    } ?: playableNodes.firstOrNull()

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(
                                Brush.horizontalGradient(
                                    listOf(PengoSurfaceElevated, PengoSurface)
                                )
                            )
                            .border(1.dp, PengoBlue.copy(alpha = 0.35f), RoundedCornerShape(20.dp))
                            .padding(14.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                CourseFlagBadge(flagCode = course.flagCode, width = 42.dp, height = 30.dp)
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = course.name,
                                        color = PengoTextPrimary,
                                        fontSize = 15.5.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = "$completedNodes/$totalPlayable stages • $pct% complete",
                                        color = PengoTextSecondary,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                                if (resumeTarget != null) {
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(
                                                Brush.horizontalGradient(
                                                    listOf(PengoBlue, Color(0xFF19A0E8))
                                                )
                                            )
                                            .clickable {
                                                onOpenNode(resumeTarget.first, resumeTarget.second, resumeTarget.third)
                                            }
                                            .padding(horizontal = 14.dp, vertical = 9.dp)
                                            .testTag("resume_active_stage_button")
                                    ) {
                                        Text(
                                            text = if (completedNodes == 0) "Start" else "Resume",
                                            color = PengoBg,
                                            fontSize = 12.5.sp,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                    }
                                }
                            }
                            GlossyProgressBar(
                                progress = completedNodes.toFloat() / totalPlayable.toFloat(),
                                fillColor = if (pct >= 100) PengoGold else PengoGreen,
                                height = 10.dp
                            )
                        }
                    }
                }

                // Minimal Quick-Action Row: Chess Bots (only bot!) & Speed Blitz
                item(key = "arcade_strip") {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        MinimalActionPill(
                            title = "Chess Bots",
                            subtitle = "5 offline levels",
                            accent = Color(0xFF0FD1A4),
                            onClick = onOpenChessBots,
                            modifier = Modifier.weight(1f).testTag("arcade_chess_bots")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.EmojiEvents,
                                contentDescription = null,
                                tint = Color(0xFF0FD1A4),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        MinimalActionPill(
                            title = "60s Blitz",
                            subtitle = "Quick review",
                            accent = PengoBlue,
                            onClick = onOpenSpeedBlitz,
                            modifier = Modifier.weight(1f).testTag("arcade_speed_blitz")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Star,
                                contentDescription = null,
                                tint = PengoBlue,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }

                // Subtle contextual Chess Bot banner when inside the Chess course
                if (course.id == "chess") {
                    item(key = "chess_hero_banner") {
                        PengoCard(
                            containerColor = Color(0xFF0FD1A4).copy(alpha = 0.10f),
                            borderColor = Color(0xFF0FD1A4).copy(alpha = 0.45f),
                            borderWidth = 1.dp,
                            lipDepth = 2.dp,
                            onClick = onOpenChessBots,
                            modifier = Modifier.fillMaxWidth().padding(bottom = 14.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth().padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                AnimatedPenguinCanvas(size = 50.dp, mood = PenguinMood.COOL, hat = "crown", celebrating = true, interactive = false)
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("Play Chess Bots", color = PengoTextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                                    Text("8×8 offline • 400 to 1900 ELO", color = PengoTextSecondary, fontSize = 12.sp)
                                }
                            }
                        }
                    }
                }

                allEntries.forEachIndexed { globalUnitPos, (sIdx, uIdx, unit) ->
                    item(key = "banner_${course.id}_${sIdx}_${uIdx}") {
                        SnowCappedUnitBanner(
                            unit = unit,
                            showSnow = profile.snowfallEnabled,
                            onClickTitle = onOpenSections,
                            onClickGuidebook = { onOpenGuidebook(unit) },
                            modifier = Modifier.padding(top = if (globalUnitPos > 0) 24.dp else 4.dp, bottom = 16.dp)
                        )
                    }

                    // Winding S-curve nodes
                    unit.nodes.forEachIndexed { idx, node ->
                        item(key = "node_${course.id}_${sIdx}_${uIdx}_${node.index}") {
                            val lessonKey = "${course.id}_s${sIdx}_u${uIdx}_n${node.index}"
                            val progress = lessonProgressMap[lessonKey]
                            val isCompleted = (progress?.completedCount ?: 0) > 0
                            val isCurrent = (firstIncomplete == Triple(sIdx, uIdx, node.index)) ||
                                (firstIncomplete == null && globalUnitPos == 0 && idx == 0)
                            val xOffsetDp = (sin((globalUnitPos * 6 + idx) * 1.1) * 58.0).dp
                            val nextXOffsetDp = if (idx < unit.nodes.lastIndex) {
                                (sin((globalUnitPos * 6 + idx + 1) * 1.1) * 58.0).dp
                            } else null

                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(if (idx == 2) 156.dp else 138.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                // Smooth curved S-bezier path connector with glow & marching flow on active node
                                if (nextXOffsetDp != null) {
                                    val dashPhase = if (isCurrent) {
                                        val flowInf = rememberInfiniteTransition(label = "path_flow")
                                        val p by flowInf.animateFloat(
                                            initialValue = 34f,
                                            targetValue = 0f,
                                            animationSpec = infiniteRepeatable(tween(1100, easing = LinearEasing), RepeatMode.Restart),
                                            label = "dash_phase"
                                        )
                                        p
                                    } else 0f
                                    Canvas(modifier = Modifier.fillMaxSize()) {
                                        val cx = size.width / 2f
                                        val startX = cx + xOffsetDp.toPx()
                                        val startY = size.height * 0.56f
                                        val endX = cx + nextXOffsetDp.toPx()
                                        val endY = size.height * 1.48f
                                        val midY = (startY + endY) / 2f
                                        val path = Path().apply {
                                            moveTo(startX, startY)
                                            cubicTo(startX, midY, endX, midY, endX, endY)
                                        }
                                        if (isCompleted) {
                                            drawPath(
                                                path = path,
                                                color = PengoGold.copy(alpha = 0.22f),
                                                style = Stroke(width = 12.dp.toPx(), cap = StrokeCap.Round)
                                            )
                                            drawPath(
                                                path = path,
                                                color = PengoGold.copy(alpha = 0.78f),
                                                style = Stroke(width = 5.5.dp.toPx(), cap = StrokeCap.Round)
                                            )
                                        } else {
                                            drawPath(
                                                path = path,
                                                color = if (isCurrent) unit.accentColor.copy(alpha = 0.72f) else PengoBorder.copy(alpha = 0.85f),
                                                style = Stroke(
                                                    width = if (isCurrent) 5.dp.toPx() else 4.dp.toPx(),
                                                    cap = StrokeCap.Round,
                                                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(18f, 16f), dashPhase)
                                                )
                                            )
                                        }
                                    }
                                }

                                // Peeking animated Penguin beside the path on every unit!
                                if (idx == 2) {
                                    Box(
                                        modifier = Modifier
                                            .align(if (xOffsetDp > 0.dp) Alignment.CenterStart else Alignment.CenterEnd)
                                            .padding(horizontal = 18.dp)
                                            .clickable { onOpenNode(sIdx, uIdx, node) }
                                    ) {
                                        AnimatedPenguinCanvas(
                                            size = 94.dp,
                                            mood = if (isCompleted) PenguinMood.EXCITED else if (globalUnitPos % 2 == 0) PenguinMood.WAVE else PenguinMood.COOL,
                                            hat = profile.avatarHat,
                                            celebrating = isCompleted
                                        )
                                    }
                                }

                                // Winding path node with optional floating START pill
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier.offset(x = xOffsetDp)
                                ) {
                                    if (isCurrent) {
                                        FloatingStartPill(
                                            text = if (node.type == PathNodeType.CHEST) "OPEN!" else "START",
                                            color = unit.accentColor
                                        )
                                    }
                                    PathCircleNode(
                                        node = node,
                                        isCurrent = isCurrent,
                                        isCompleted = isCompleted,
                                        accentColor = unit.accentColor,
                                        accentLipColor = unit.accentLipColor,
                                        stars = progress?.stars ?: 0,
                                        onClick = { onOpenNode(sIdx, uIdx, node) },
                                        tag = "path_node_${sIdx}_${uIdx}_${node.index}"
                                    )
                                    // Crisp compact stage label so every level is clearly distinct
                                    Box(
                                        modifier = Modifier
                                            .padding(top = 2.dp)
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(PengoSurface.copy(alpha = 0.92f))
                                            .border(
                                                width = 1.dp,
                                                color = if (isCurrent) unit.accentColor.copy(alpha = 0.65f) else PengoBorder.copy(alpha = 0.7f),
                                                shape = RoundedCornerShape(8.dp)
                                            )
                                            .clickable { onOpenNode(sIdx, uIdx, node) }
                                            .padding(horizontal = 8.dp, vertical = 3.dp)
                                    ) {
                                        Text(
                                            text = if (node.type == PathNodeType.CHEST) "Chest" else "${idx + 1}. ${node.title}",
                                            color = if (isCurrent) unit.accentColor else PengoTextSecondary,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Bottom Offline Freedom Banner
                item(key = "offline_banner") {
                    Spacer(Modifier.height(20.dp))
                    PengoCard(
                        containerColor = PengoSurface,
                        borderColor = PengoBorder,
                        onClick = onOpenSections,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(PengoBlueBgTint),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Rounded.CloudDone, contentDescription = null, tint = PengoBlue)
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    "All ${course.sections.size} sections • $totalStages stages unlocked",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = PengoTextPrimary
                                )
                                Text(
                                    "Unlimited lessons • 100% free • Saved offline",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = PengoTextSecondary
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LearnTopBar(
    profile: UserProfileEntity,
    course: CourseData,
    courseScore: Double,
    onAvatarClick: () -> Unit,
    onCourseClick: () -> Unit,
    onUnlimitedClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(PengoBg.copy(alpha = 0.90f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .height(60.dp)
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
        // Profile Avatar Button
        Box(
            modifier = Modifier
                .testTag("topbar_avatar")
                .size(48.dp)
                .clip(CircleShape)
                .clickable(onClick = onAvatarClick),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(parseHexColor(profile.avatarColorHex, PengoBlue).copy(alpha = 0.25f))
                    .border(2.dp, parseHexColor(profile.avatarColorHex, PengoBlue), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Rounded.PersonAdd, contentDescription = "Open Profile", tint = PengoBlue, modifier = Modifier.size(20.dp))
            }
        }

        // Course Flag + Score
        Row(
            modifier = Modifier
                .testTag("topbar_course_switcher")
                .clip(RoundedCornerShape(12.dp))
                .clickable(onClick = onCourseClick)
                .padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            CourseFlagBadge(course.flagCode, width = 30.dp, height = 22.dp)
            Text(
                text = String.format(Locale.US, "%.1f", courseScore),
                color = PengoTextPrimary,
                fontSize = 15.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }

        // Animated Streak Flame
        val flameInf = rememberInfiniteTransition(label = "streak_flame")
        val flameScale by flameInf.animateFloat(
            initialValue = 0.94f,
            targetValue = 1.12f,
            animationSpec = infiniteRepeatable(tween(680, easing = EaseInOutSine), RepeatMode.Reverse),
            label = "flame_s"
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier.padding(horizontal = 6.dp)
        ) {
            Icon(
                Icons.Rounded.LocalFireDepartment,
                contentDescription = "Streak",
                tint = PengoOrange,
                modifier = Modifier
                    .size(24.dp)
                    .graphicsLayer {
                        scaleX = flameScale
                        scaleY = flameScale
                    }
            )
            Text(
                text = "${profile.streakDays}",
                color = PengoOrange,
                fontSize = 15.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }

        // UNLIMITED FREE Energy / Hearts (replaces paywalled battery!)
        Row(
            modifier = Modifier
                .testTag("topbar_unlimited_badge")
                .clip(RoundedCornerShape(12.dp))
                .clickable(onClick = onUnlimitedClick)
                .padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(PengoPink.copy(alpha = 0.14f))
                    .padding(horizontal = 6.dp, vertical = 3.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Rounded.AllInclusive, contentDescription = "Unlimited Energy", tint = PengoPink, modifier = Modifier.size(16.dp))
            }
            Text(
                text = "Free",
                color = PengoPink,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )
        }
        }
        HorizontalDivider(color = PengoBorder.copy(alpha = 0.55f), thickness = 1.dp)
    }
}

@Composable
private fun CourseSwitcherDrawer(
    activeCourse: CourseData,
    courseScore: Double,
    enrolledCourses: List<EnrolledCourseEntity>,
    onSelectCourse: (String) -> Unit,
    onAddCourse: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(PengoSurface)
            .padding(horizontal = 16.dp, vertical = 14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val list = if (enrolledCourses.isNotEmpty()) {
                enrolledCourses.map { CourseCatalog.byId(it.courseId) }.distinctBy { it.id }.take(3)
            } else listOf(activeCourse)

            list.forEach { c ->
                val isSelected = c.id == activeCourse.id
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { onSelectCourse(c.id) }
                        .padding(4.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(width = 68.dp, height = 52.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .border(
                                if (isSelected) 3.dp else 2.dp,
                                if (isSelected) PengoBlue else PengoBorder,
                                RoundedCornerShape(14.dp)
                            )
                            .padding(5.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CourseFlagBadge(c.flagCode, width = 56.dp, height = 40.dp, borderColor = Color.Transparent)
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(
                        c.name,
                        color = if (isSelected) PengoTextPrimary else PengoTextSecondary,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }

            // + Course button
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .testTag("add_course_button")
                    .clip(RoundedCornerShape(14.dp))
                    .clickable(onClick = onAddCourse)
                    .padding(4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(width = 68.dp, height = 52.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .border(2.dp, PengoBorder, RoundedCornerShape(14.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Rounded.Add, contentDescription = "Add course", tint = PengoTextSecondary, modifier = Modifier.size(28.dp))
                }
                Spacer(Modifier.height(6.dp))
                Text("Course", color = PengoTextSecondary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(Modifier.height(14.dp))
        // Score progress card (matching screenshot 5!)
        PengoCard(
            containerColor = PengoBg,
            borderColor = PengoBorder,
            lipDepth = 2.dp
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(String.format(Locale.US, "%.1f", courseScore), color = PengoTextSecondary, fontWeight = FontWeight.ExtraBold, fontSize = 13.sp)
                    GlossyProgressBar(
                        progress = ((courseScore % 1.0).toFloat()).coerceAtLeast(0.12f),
                        fillColor = PengoGold,
                        trackColor = PengoBorder,
                        height = 14.dp,
                        modifier = Modifier.weight(1f)
                    )
                    Text(String.format(Locale.US, "%.1f", courseScore + 0.1), color = PengoTextSecondary, fontWeight = FontWeight.ExtraBold, fontSize = 13.sp)
                }
                Spacer(Modifier.height(10.dp))
                Text(
                    "ALL OFFLINE • ${activeCourse.offlineSizeMb} MB SAVED • NO LIMITS",
                    color = PengoBlue,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 0.8.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        HorizontalDivider(color = PengoBorder.copy(alpha = 0.65f), thickness = 1.dp)
    }
}

@Composable
private fun SnowCappedUnitBanner(
    unit: UnitData,
    showSnow: Boolean,
    onClickTitle: () -> Unit,
    onClickGuidebook: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxWidth()) {
        // 3D green banner card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {
            // Lip
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(78.dp)
                    .offset(y = 3.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(unit.accentLipColor)
            )
            // Face with soft diagonal sheen
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(78.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(unit.accentColor, unit.accentColor.copy(alpha = 0.88f))
                        )
                    )
                    .drawWithContent {
                        drawContent()
                        drawRect(
                            brush = Brush.verticalGradient(
                                colors = listOf(Color.White.copy(alpha = 0.16f), Color.Transparent),
                                startY = 0f,
                                endY = size.height * 0.52f
                            )
                        )
                    },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .testTag("unit_banner_sections")
                        .clickable(onClick = onClickTitle)
                        .padding(horizontal = 18.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        unit.subtitle,
                        color = Color.White.copy(alpha = 0.82f),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = 0.3.sp
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        unit.title,
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                // Vertical divider + Guidebook button
                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .height(48.dp)
                        .background(Color.White.copy(alpha = 0.24f))
                )
                Box(
                    modifier = Modifier
                        .testTag("unit_guidebook_button")
                        .size(width = 62.dp, height = 78.dp)
                        .clickable(onClick = onClickGuidebook),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.MenuBook,
                        contentDescription = "Open Unit Guidebook",
                        tint = Color.White,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }
        }

        // Soft minimalist snow accent
        if (showSnow) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(16.dp)
                    .align(Alignment.TopCenter)
            ) {
                val w = size.width
                val snowPath = Path().apply {
                    moveTo(w * 0.05f, 14f)
                    cubicTo(w * 0.14f, 0f, w * 0.25f, 4f, w * 0.33f, 12f)
                    cubicTo(w * 0.43f, -2f, w * 0.56f, 0f, w * 0.65f, 12f)
                    cubicTo(w * 0.72f, 4f, w * 0.78f, 5f, w * 0.80f, 14f)
                    lineTo(w * 0.05f, 14f)
                    close()
                }
                drawPath(snowPath, color = Color(0xFFDCEEF8).copy(alpha = 0.90f))
            }
        }
    }
}

@Composable
private fun FloatingStartPill(text: String, color: Color) {
    val transition = rememberInfiniteTransition(label = "start_bounce")
    val bounceY by transition.animateFloat(
        initialValue = 0f,
        targetValue = -6f,
        animationSpec = infiniteRepeatable(tween(750, easing = EaseInOutSine), RepeatMode.Reverse),
        label = "bounce"
    )
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .offset(y = bounceY.dp)
            .padding(bottom = 4.dp)
    ) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .background(PengoSurface)
                .border(2.dp, color.copy(alpha = 0.72f), RoundedCornerShape(12.dp))
                .padding(horizontal = 14.dp, vertical = 6.dp)
        ) {
            Text(
                text = text,
                color = color,
                fontSize = 12.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 1.sp
            )
        }
        // Crisp downward speech-bubble pointer
        Canvas(modifier = Modifier.size(width = 14.dp, height = 7.dp)) {
            val tri = Path().apply {
                moveTo(0f, 0f)
                lineTo(size.width, 0f)
                lineTo(size.width / 2f, size.height)
                close()
            }
            drawPath(tri, color = color.copy(alpha = 0.72f))
        }
    }
}

@Composable
private fun PathCircleNode(
    node: PathNodeData,
    isCurrent: Boolean,
    isCompleted: Boolean,
    accentColor: Color,
    accentLipColor: Color,
    stars: Int,
    onClick: () -> Unit,
    tag: String
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val pressOffset by animateDpAsState(
        targetValue = if (isPressed) 6.dp else 0.dp,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessHigh),
        label = "node_press"
    )
    val pressScale by animateFloatAsState(
        targetValue = if (isPressed) 0.91f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "node_scale"
    )

    val topColor = when {
        isCompleted && node.type != PathNodeType.CHEST -> PengoGold
        isCurrent -> accentColor
        node.type == PathNodeType.CHEST -> PengoSurfaceElevated
        else -> PengoBorder
    }
    val lipColor = when {
        isCompleted && node.type != PathNodeType.CHEST -> PengoGoldLip
        isCurrent -> accentLipColor
        node.type == PathNodeType.CHEST -> PengoBorderDark
        else -> PengoBorderDark
    }
    val iconTint = when {
        isCompleted || isCurrent -> Color.White
        node.type == PathNodeType.CHEST -> PengoGold
        else -> PengoTextMuted
    }

    Box(
        modifier = Modifier
            .testTag(tag)
            .size(100.dp)
            .graphicsLayer {
                scaleX = pressScale
                scaleY = pressScale
            }
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        // Animated rotating ring + soft radial glow aura on the active node
        if (isCurrent) {
            val ringInf = rememberInfiniteTransition(label = "node_ring")
            val rotationDeg by ringInf.animateFloat(
                initialValue = 0f,
                targetValue = 360f,
                animationSpec = infiniteRepeatable(tween(9000, easing = LinearEasing), RepeatMode.Restart),
                label = "ring_rot"
            )
            val pulseScale by ringInf.animateFloat(
                initialValue = 0.96f,
                targetValue = 1.09f,
                animationSpec = infiniteRepeatable(tween(1100, easing = EaseInOutSine), RepeatMode.Reverse),
                label = "ring_pulse"
            )
            Canvas(
                modifier = Modifier
                    .size(100.dp)
                    .graphicsLayer {
                        scaleX = pulseScale
                        scaleY = pulseScale
                    }
            ) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(accentColor.copy(alpha = 0.28f), Color.Transparent),
                        radius = size.minDimension * 0.52f
                    )
                )
                val stroke = Stroke(width = 6.dp.toPx(), cap = StrokeCap.Round)
                rotate(degrees = rotationDeg) {
                    listOf(-80f, 10f, 100f, 190f).forEach { start ->
                        drawArc(
                            color = accentColor.copy(alpha = 0.92f),
                            startAngle = start,
                            sweepAngle = 68f,
                            useCenter = false,
                            style = stroke
                        )
                    }
                }
            }
        }

        // 3D oval bottom lip
        Box(
            modifier = Modifier
                .size(width = 72.dp, height = 62.dp)
                .offset(y = 7.dp)
                .clip(CircleShape)
                .background(lipColor)
        )
        // 3D top face
        Box(
            modifier = Modifier
                .size(width = 72.dp, height = 62.dp)
                .offset(y = pressOffset)
                .clip(CircleShape)
                .background(topColor),
            contentAlignment = Alignment.Center
        ) {
            // Soft top gloss reflection
            Box(
                modifier = Modifier
                    .size(width = 42.dp, height = 12.dp)
                    .align(Alignment.TopCenter)
                    .padding(top = 6.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = if (isCurrent || isCompleted) 0.25f else 0.06f))
            )

            val icon = when (node.type) {
                PathNodeType.STAR -> Icons.Rounded.Star
                PathNodeType.BOOK -> Icons.Rounded.AutoStories
                PathNodeType.AUDIO -> Icons.Rounded.Headphones
                PathNodeType.CHEST -> Icons.Rounded.Inventory2
                PathNodeType.TROPHY -> Icons.Rounded.EmojiEvents
                PathNodeType.PENGUIN_CHECKPOINT -> Icons.Rounded.Star
                PathNodeType.PRACTICE -> Icons.Rounded.Star
            }
            if (isCompleted && node.type == PathNodeType.CHEST) {
                Icon(Icons.Rounded.Check, contentDescription = "Opened chest", tint = PengoGreen, modifier = Modifier.size(30.dp))
            } else {
                Icon(icon, contentDescription = node.title, tint = iconTint, modifier = Modifier.size(32.dp))
            }
        }

        // Little star badge below completed node
        if (isCompleted && stars > 0 && node.type != PathNodeType.CHEST) {
            Row(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .offset(y = (-2).dp),
                horizontalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                repeat(stars.coerceAtMost(3)) {
                    Icon(Icons.Rounded.Star, contentDescription = null, tint = PengoGold, modifier = Modifier.size(14.dp))
                }
            }
        }
    }
}

@Composable
private fun MinimalActionPill(
    title: String,
    subtitle: String,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: @Composable () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.95f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "pill_scale"
    )
    Row(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(RoundedCornerShape(16.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(accent.copy(alpha = 0.14f), PengoSurface)
                )
            )
            .border(1.dp, accent.copy(alpha = 0.35f), RoundedCornerShape(16.dp))
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = 12.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(
            modifier = Modifier
                .size(34.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(accent.copy(alpha = 0.18f)),
            contentAlignment = Alignment.Center
        ) {
            icon()
        }
        Column {
            Text(title, color = PengoTextPrimary, fontSize = 13.sp, fontWeight = FontWeight.Bold, maxLines = 1)
            Text(subtitle, color = PengoTextMuted, fontSize = 11.sp, maxLines = 1)
        }
    }
}

fun parseHexColor(hex: String, fallback: Color = PengoBlue): Color = try {
    Color(android.graphics.Color.parseColor(hex))
} catch (_: Exception) {
    fallback
}
