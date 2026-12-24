package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.PengoAudioEngine
import com.example.data.content.CourseCatalog
import com.example.data.content.SubjectExplanations
import com.example.data.model.CourseKind
import com.example.data.model.UnitData
import com.example.ui.components.PengoCard
import com.example.ui.theme.PengoBg
import com.example.ui.theme.PengoBlue
import com.example.ui.theme.PengoBorder
import com.example.ui.theme.PengoEmerald
import com.example.ui.theme.PengoGold
import com.example.ui.theme.PengoGreen
import com.example.ui.theme.PengoSurfaceAlt
import com.example.ui.theme.PengoTextPrimary
import com.example.ui.theme.PengoTextSecondary

@Composable
fun UnitGuidebookScreen(
    unit: UnitData,
    courseId: String,
    audio: PengoAudioEngine,
    onClose: () -> Unit
) {
    BackHandler(onBack = onClose)
    val course = CourseCatalog.byId(courseId)
    val isLanguage = course.kind == CourseKind.LANGUAGE

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PengoBg)
            .navigationBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .height(64.dp)
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onClose) {
                Icon(Icons.Rounded.Close, contentDescription = "Close Guidebook", tint = PengoTextSecondary, modifier = Modifier.size(28.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
                Text("${unit.subtitle} Guidebook", style = MaterialTheme.typography.titleLarge, color = PengoTextPrimary)
                Text(unit.title, style = MaterialTheme.typography.bodyMedium, color = PengoTextSecondary)
            }
        }
        HorizontalDivider(color = PengoBorder, thickness = 1.5.dp)

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = if (isLanguage) "KEY PHRASES" else "KEY CONCEPTS",
                    style = MaterialTheme.typography.labelLarge,
                    color = if (isLanguage) PengoBlue else PengoEmerald,
                    letterSpacing = 0.8.sp
                )
                Spacer(Modifier.height(4.dp))
            }
            items(unit.guidePhrases) { phrase ->
                val isCode = !isLanguage && SubjectExplanations.looksLikeCode(phrase.target)
                PengoCard(
                    onClick = if (isLanguage) {
                        { audio.speak(phrase.target, course.locale, slow = false) }
                    } else null,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(RoundedCornerShape(11.dp))
                                    .background((if (isLanguage) PengoBlue else if (isCode) PengoEmerald else PengoGold).copy(alpha = 0.14f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = when {
                                        isLanguage -> Icons.AutoMirrored.Rounded.VolumeUp
                                        isCode -> Icons.Rounded.Code
                                        else -> Icons.Rounded.Lightbulb
                                    },
                                    contentDescription = if (isLanguage) "Play pronunciation" else "Concept",
                                    tint = if (isLanguage) PengoBlue else if (isCode) PengoEmerald else PengoGold,
                                    modifier = Modifier.size(21.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = phrase.target,
                                    color = if (isCode) PengoEmerald else PengoTextPrimary,
                                    fontSize = if (isCode) 17.sp else 18.sp,
                                    fontFamily = if (isCode) FontFamily.Monospace else FontFamily.Default,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                if (phrase.reading.isNotEmpty()) {
                                    Text(
                                        text = phrase.reading,
                                        color = if (isLanguage) PengoBlue else PengoTextSecondary,
                                        fontSize = 12.5.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                        }

                        // Meaning callout
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(PengoGreen.copy(alpha = 0.10f))
                                .border(1.dp, PengoGreen.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
                                .padding(horizontal = 12.dp, vertical = 10.dp)
                        ) {
                            Text(
                                text = phrase.meaning,
                                color = if (isLanguage) PengoGreen else PengoTextPrimary,
                                fontSize = 14.5.sp,
                                lineHeight = 20.sp,
                                fontWeight = if (isLanguage) FontWeight.Bold else FontWeight.Medium
                            )
                        }

                        if (phrase.tip.isNotEmpty()) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(11.dp))
                                    .background(PengoSurfaceAlt)
                                    .border(1.dp, PengoBorder, RoundedCornerShape(11.dp))
                                    .padding(horizontal = 12.dp, vertical = 8.dp)
                            ) {
                                Text(
                                    text = if (isLanguage) "Tip: ${phrase.tip}" else "Example: ${phrase.tip}",
                                    color = PengoGold,
                                    fontSize = 12.5.sp,
                                    lineHeight = 18.sp,
                                    fontFamily = if (isCode) FontFamily.Monospace else FontFamily.Default,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
