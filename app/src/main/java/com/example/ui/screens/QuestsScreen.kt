package com.example.ui.screens

import androidx.compose.animation.core.EaseInOutSine
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.PersonAdd
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.QuestProgressEntity
import com.example.data.model.PenguinMood
import com.example.ui.components.GlossyProgressBar
import com.example.ui.components.PengoButton
import com.example.ui.components.PengoCard
import com.example.ui.components.PenguinArtwork
import com.example.ui.theme.PengoBg
import com.example.ui.theme.PengoBorder
import com.example.ui.theme.PengoGold
import com.example.ui.theme.PengoGreen
import com.example.ui.theme.PengoOrange
import com.example.ui.theme.PengoQuestPurple
import com.example.ui.theme.PengoSurface
import com.example.ui.theme.PengoTextPrimary
import com.example.ui.theme.PengoTextSecondary

@Composable
fun QuestsScreen(
    quests: List<QuestProgressEntity>,
    gems: Int,
    onClaimQuest: (String) -> Unit,
    onStartPractice: () -> Unit
) {
    val friendQuests = quests.filter { it.category == "FRIEND" }
    val dailyQuests = quests.filter { it.category == "DAILY" }
    val milestoneQuests = quests.filter { it.category == "MILESTONE" }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PengoBg)
    ) {
        // Purple Quests Header with soft gradient sheen & rounded bottom
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp))
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFFB07CEB), PengoQuestPurple)
                    )
                )
                .statusBarsPadding()
                .padding(start = 22.dp, end = 12.dp, top = 16.dp, bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    "Quests",
                    style = MaterialTheme.typography.displayLarge.copy(fontSize = 32.sp),
                    color = Color.White
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    "Complete quests to earn free gems & badges!",
                    color = Color.White.copy(alpha = 0.92f),
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    lineHeight = 20.sp
                )
                Spacer(Modifier.height(10.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color.White.copy(alpha = 0.22f))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        "💎 $gems Gems",
                        color = Color.White,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
            PenguinArtwork(
                mood = PenguinMood.QUEST,
                size = 118.dp
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(18.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            if (friendQuests.isNotEmpty()) {
                item {
                    QuestSectionHeader(title = "CHARACTER QUEST", timer = "3H", timerColor = PengoOrange)
                }
                items(friendQuests, key = { it.questId }) { quest ->
                    QuestRowCard(quest, onClaim = { onClaimQuest(quest.questId) })
                }
                item {
                    PengoButton(
                        text = "PRACTICE NOW",
                        onClick = onStartPractice,
                        containerColor = PengoSurface,
                        lipColor = PengoBorder,
                        borderColor = PengoBorder,
                        contentColor = PengoTextPrimary,
                        modifier = Modifier.fillMaxWidth(),
                        leadingContent = {
                            Icon(Icons.Rounded.PersonAdd, contentDescription = null, tint = PengoTextPrimary, modifier = Modifier.size(20.dp))
                        }
                    )
                }
                item { HorizontalDivider(color = PengoBorder, thickness = 1.5.dp) }
            }

            if (dailyQuests.isNotEmpty()) {
                item {
                    QuestSectionHeader(title = "DAILY QUESTS", timer = "5H", timerColor = PengoTextSecondary)
                }
                items(dailyQuests, key = { it.questId }) { quest ->
                    QuestRowCard(quest, onClaim = { onClaimQuest(quest.questId) })
                }
            }

            if (milestoneQuests.isNotEmpty()) {
                item {
                    HorizontalDivider(color = PengoBorder, thickness = 1.5.dp)
                    Spacer(Modifier.height(14.dp))
                    QuestSectionHeader(title = "MILESTONE", timer = "OFFLINE", timerColor = PengoGreen)
                }
                items(milestoneQuests, key = { it.questId }) { quest ->
                    QuestRowCard(quest, onClaim = { onClaimQuest(quest.questId) })
                }
            }
        }
    }
}

@Composable
private fun QuestSectionHeader(title: String, timer: String, timerColor: Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            title,
            color = PengoTextSecondary,
            fontSize = 13.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 1.sp
        )
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            Icon(Icons.Rounded.Schedule, contentDescription = null, tint = timerColor, modifier = Modifier.size(16.dp))
            Text(timer, color = timerColor, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold)
        }
    }
}

@Composable
private fun QuestRowCard(
    quest: QuestProgressEntity,
    onClaim: () -> Unit
) {
    val isReady = quest.currentCount >= quest.targetCount && !quest.isClaimed
    val progress = (quest.currentCount.toFloat() / quest.targetCount.coerceAtLeast(1)).coerceIn(0f, 1f)
    val readyScale = if (isReady) {
        val pulseInf = rememberInfiniteTransition(label = "quest_ready_${quest.questId}")
        val s by pulseInf.animateFloat(
            initialValue = 1f,
            targetValue = 1.022f,
            animationSpec = infiniteRepeatable(tween(900, easing = EaseInOutSine), RepeatMode.Reverse),
            label = "qs"
        )
        s
    } else 1f

    PengoCard(
        containerColor = if (isReady) PengoGold.copy(alpha = 0.08f) else PengoSurface,
        borderColor = if (isReady) PengoGold else PengoBorder,
        borderWidth = if (isReady) 1.5.dp else 1.dp,
        onClick = if (isReady) onClaim else null,
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                scaleX = readyScale
                scaleY = readyScale
            }
            .testTag("quest_${quest.questId}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    quest.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = PengoTextPrimary
                )
                Spacer(Modifier.height(10.dp))
                GlossyProgressBar(
                    progress = progress,
                    fillColor = if (quest.isClaimed) PengoGreen else PengoQuestPurple,
                    trackColor = PengoBorder,
                    height = 18.dp,
                    label = "${quest.currentCount} / ${quest.targetCount}",
                    modifier = Modifier.fillMaxWidth()
                )
                if (isReady) {
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "TAP CHEST TO CLAIM +${quest.rewardGems} GEMS!",
                        color = PengoGold,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                } else if (quest.isClaimed) {
                    Spacer(Modifier.height(6.dp))
                    Text("Claimed! +${quest.rewardGems} gems earned", color = PengoGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }

            val chestWiggle = if (isReady) {
                val inf = rememberInfiniteTransition(label = "chest_wiggle_${quest.questId}")
                val w by inf.animateFloat(
                    initialValue = -7f,
                    targetValue = 7f,
                    animationSpec = infiniteRepeatable(tween(280, easing = EaseInOutSine), RepeatMode.Reverse),
                    label = "wiggle"
                )
                w
            } else 0f
            val chestScale = if (isReady) {
                val inf = rememberInfiniteTransition(label = "chest_scale_${quest.questId}")
                val s by inf.animateFloat(
                    initialValue = 0.96f,
                    targetValue = 1.10f,
                    animationSpec = infiniteRepeatable(tween(520, easing = EaseInOutSine), RepeatMode.Reverse),
                    label = "scale"
                )
                s
            } else 1f

            Box(
                modifier = Modifier
                    .size(58.dp)
                    .graphicsLayer {
                        rotationZ = chestWiggle
                        scaleX = chestScale
                        scaleY = chestScale
                    }
                    .clip(RoundedCornerShape(14.dp))
                    .background(
                        when {
                            quest.isClaimed -> PengoGreen.copy(alpha = 0.2f)
                            isReady -> PengoGold.copy(alpha = 0.28f)
                            else -> PengoBg
                        }
                    )
                    .border(
                        2.dp,
                        when {
                            quest.isClaimed -> PengoGreen
                            isReady -> PengoGold
                            else -> PengoBorder
                        },
                        RoundedCornerShape(14.dp)
                    )
                    .clickable(enabled = isReady, onClick = onClaim),
                contentAlignment = Alignment.Center
            ) {
                if (quest.isClaimed) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = "Claimed", tint = PengoGreen, modifier = Modifier.size(30.dp))
                } else {
                    Icon(
                        Icons.Rounded.Inventory2,
                        contentDescription = if (isReady) "Claim reward chest" else "Quest reward chest",
                        tint = if (isReady) PengoGold else PengoOrange,
                        modifier = Modifier.size(30.dp)
                    )
                }
            }
        }
    }
}
