package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.CourseData
import com.example.data.model.PenguinMood
import com.example.data.model.SectionData
import com.example.ui.components.CourseFlagBadge
import com.example.ui.components.GlossyProgressBar
import com.example.ui.components.PenguinArtwork
import com.example.ui.theme.PengoBg
import com.example.ui.theme.PengoBlue
import com.example.ui.theme.PengoBorder
import com.example.ui.theme.PengoCoolBg
import com.example.ui.theme.PengoGreen
import com.example.ui.theme.PengoQuestPurple
import com.example.ui.theme.PengoStudyBg
import com.example.ui.theme.PengoSurface
import com.example.ui.theme.PengoTextPrimary
import com.example.ui.theme.PengoTextSecondary
import com.example.ui.theme.PengoWaveBg

@Composable
fun SectionsScreen(
    course: CourseData,
    currentSectionIndex: Int,
    onJumpToSection: (Int) -> Unit,
    onClose: () -> Unit
) {
    BackHandler(onBack = onClose)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PengoBg)
            .navigationBarsPadding()
    ) {
        // Header bar (matches screenshots 3, 7, 8, 13, 16, 17!)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .height(60.dp)
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onClose,
                modifier = Modifier.testTag("sections_close_button")
            ) {
                Icon(Icons.Rounded.Close, contentDescription = "Close", tint = PengoTextSecondary, modifier = Modifier.size(28.dp))
            }
            Box(modifier = Modifier.weight(1f), contentAlignment = Alignment.Center) {
                Text(
                    "${course.name} Course",
                    style = MaterialTheme.typography.titleLarge,
                    color = PengoTextSecondary
                )
            }
            Spacer(Modifier.size(48.dp))
        }
        HorizontalDivider(color = PengoBorder, thickness = 1.5.dp)

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(course.sections, key = { it.index }) { section ->
                SectionCard(
                    course = course,
                    section = section,
                    isActive = section.index == currentSectionIndex,
                    onJump = { onJumpToSection(section.index) }
                )
            }

            // Daily Refresh Footer Card (matches screenshot 3!)
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(PengoSurface.copy(alpha = 0.7f))
                        .border(2.dp, PengoBorder, RoundedCornerShape(20.dp))
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    PenguinArtwork(
                        mood = PenguinMood.WAVE,
                        size = 96.dp,
                        circular = true
                    )
                    Spacer(Modifier.height(14.dp))
                    Text(
                        "Daily Refresh",
                        style = MaterialTheme.typography.headlineMedium,
                        color = PengoTextSecondary
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        "Review anything anytime — unlimited & free offline!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = PengoTextSecondary.copy(alpha = 0.8f)
                    )
                }
            }
        }
    }
}

@Composable
private fun SectionCard(
    course: CourseData,
    section: SectionData,
    isActive: Boolean,
    onJump: () -> Unit
) {
    val cardTopBg = when (section.mood) {
        PenguinMood.COOL -> PengoCoolBg
        PenguinMood.STUDY -> PengoStudyBg
        PenguinMood.QUEST, PenguinMood.EXCITED -> PengoQuestPurple
        else -> PengoWaveBg
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(PengoSurface)
            .border(2.dp, if (isActive) PengoBlue else PengoBorder, RoundedCornerShape(20.dp))
    ) {
        // Upper speech bubble + peeking penguin illustration
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(cardTopBg)
                .padding(start = 16.dp, top = 16.dp, end = 8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Speech Bubble
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(bottom = 18.dp, end = 8.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(PengoSurface.copy(alpha = 0.92f))
                        .border(1.5.dp, Color.White.copy(alpha = 0.14f), RoundedCornerShape(16.dp))
                        .padding(horizontal = 14.dp, vertical = 12.dp)
                ) {
                    Text(
                        text = section.sampleReading,
                        color = PengoTextSecondary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = section.sampleTarget,
                        color = PengoTextPrimary,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        lineHeight = 24.sp
                    )
                }

                // Blended Penguin Mascot matching cardTopBg!
                PenguinArtwork(
                    mood = section.mood,
                    size = 116.dp,
                    animateFloat = isActive
                )
            }
        }

        // Bottom info & JUMP HERE button
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    section.title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = PengoTextPrimary
                )
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(PengoBg)
                        .border(1.5.dp, PengoBorder, RoundedCornerShape(10.dp))
                        .padding(horizontal = 10.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    CourseFlagBadge(course.flagCode, width = 20.dp, height = 14.dp, borderColor = Color.Transparent)
                    Text(section.scoreRangeLabel, color = PengoTextPrimary, fontSize = 12.sp, fontWeight = FontWeight.ExtraBold)
                }
            }

            Spacer(Modifier.height(12.dp))
            if (isActive) {
                GlossyProgressBar(
                    progress = 0.22f,
                    fillColor = PengoGreen,
                    trackColor = PengoBorder,
                    height = 14.dp,
                    modifier = Modifier.fillMaxWidth()
                )
            } else {
                Text(
                    text = "JUMP HERE",
                    color = PengoBlue,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 0.9.sp,
                    modifier = Modifier
                        .testTag("jump_section_${section.index}")
                        .clip(RoundedCornerShape(8.dp))
                        .clickable(onClick = onJump)
                        .padding(vertical = 6.dp, horizontal = 2.dp)
                )
            }
        }
    }
}
