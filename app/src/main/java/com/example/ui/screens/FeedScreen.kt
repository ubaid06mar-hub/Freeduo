package com.example.ui.screens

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.ActivityFeedEntity
import com.example.data.db.UserProfileEntity
import com.example.data.model.PenguinMood
import com.example.ui.components.AnimatedPenguinCanvas
import com.example.ui.components.PengoButton
import com.example.ui.components.PengoCard
import com.example.ui.theme.PengoBg
import com.example.ui.theme.PengoBlue
import com.example.ui.theme.PengoBorder
import com.example.ui.theme.PengoGreen
import com.example.ui.theme.PengoOrange
import com.example.ui.theme.PengoPink
import com.example.ui.theme.PengoSurface
import com.example.ui.theme.PengoTextPrimary
import com.example.ui.theme.PengoTextSecondary

@Composable
fun FeedScreen(
    profile: UserProfileEntity,
    feed: List<ActivityFeedEntity>,
    onToggleLike: (ActivityFeedEntity) -> Unit,
    onOpenCourses: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PengoBg)
    ) {
        Text(
            "Feed",
            style = MaterialTheme.typography.headlineLarge,
            color = PengoTextPrimary,
            modifier = Modifier
                .statusBarsPadding()
                .padding(horizontal = 20.dp, vertical = 14.dp)
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Dashed Streak Slots (Matches Screenshot 14!)
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    repeat(5) { idx ->
                        val active = idx < profile.streakDays.coerceAtMost(5)
                        Box(
                            modifier = Modifier
                                .size(54.dp)
                                .clip(CircleShape)
                                .background(if (active) PengoOrange.copy(alpha = 0.2f) else Color.Transparent)
                                .border(2.dp, if (active) PengoOrange else PengoBorder, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            if (active) {
                                Icon(Icons.Rounded.LocalFireDepartment, contentDescription = "Streak day", tint = PengoOrange, modifier = Modifier.size(28.dp))
                            } else {
                                Icon(Icons.Rounded.Add, contentDescription = null, tint = PengoTextSecondary.copy(alpha = 0.5f))
                            }
                        }
                    }
                }
            }

            // Promo Banner Card (Matches Screenshot 14 blue hero card!)
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .background(PengoBlue)
                        .padding(18.dp)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                "Celebrate every\nlearning milestone!",
                                color = Color.White,
                                fontSize = 21.sp,
                                fontWeight = FontWeight.ExtraBold,
                                lineHeight = 26.sp,
                                modifier = Modifier.weight(1f)
                            )
                            AnimatedPenguinCanvas(size = 84.dp, mood = PenguinMood.EXCITED, hat = profile.avatarHat, celebrating = true)
                        }
                        Spacer(Modifier.height(14.dp))
                        PengoButton(
                            text = "EXPLORE COURSES",
                            onClick = onOpenCourses,
                            containerColor = Color.White,
                            lipColor = Color(0xFFD5E6F0),
                            contentColor = PengoBlue,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            item { HorizontalDivider(color = PengoBorder, thickness = 1.5.dp) }

            items(feed, key = { it.id }) { entry ->
                FeedEntryCard(
                    profileName = profile.displayName,
                    entry = entry,
                    onToggleLike = { onToggleLike(entry) }
                )
            }
        }
    }
}

@Composable
private fun FeedEntryCard(
    profileName: String,
    entry: ActivityFeedEntity,
    onToggleLike: () -> Unit
) {
    val minsAgo = ((System.currentTimeMillis() - entry.timestampMillis) / 60_000L).coerceAtLeast(1L)
    val timeLabel = when {
        minsAgo < 60 -> "$minsAgo mins"
        minsAgo < 1440 -> "${minsAgo / 60}h"
        else -> "${minsAgo / 1440}d"
    }

    PengoCard(containerColor = PengoBg, borderColor = PengoBorder, lipDepth = 0.dp) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(PengoGreen),
                    contentAlignment = Alignment.Center
                ) {
                    Text(profileName.take(1).uppercase(), color = PengoBg, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
                }
                Column {
                    Text(profileName, color = PengoTextPrimary, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold)
                    Text(timeLabel, color = PengoTextSecondary, fontSize = 13.sp)
                }
            }
            Spacer(Modifier.height(10.dp))
            Text(entry.message, color = PengoTextPrimary, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .border(1.5.dp, if (entry.isLikedByMe) PengoPink else PengoBorder, RoundedCornerShape(10.dp))
                    .clickable(onClick = onToggleLike)
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = if (entry.isLikedByMe) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                    contentDescription = "Like activity",
                    tint = if (entry.isLikedByMe) PengoPink else PengoTextSecondary,
                    modifier = Modifier.size(18.dp)
                )
                Text("${entry.likes}", color = if (entry.isLikedByMe) PengoPink else PengoTextPrimary, fontSize = 14.sp, fontWeight = FontWeight.ExtraBold)
            }
        }
    }
}
