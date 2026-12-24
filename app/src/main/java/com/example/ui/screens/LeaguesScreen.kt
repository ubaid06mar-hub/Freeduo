package com.example.ui.screens

import androidx.compose.animation.core.EaseInOutSine
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.EmojiEvents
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.db.UserProfileEntity
import com.example.data.model.LeagueMember
import com.example.data.model.PenguinMood
import com.example.ui.components.AnimatedPenguinCanvas
import com.example.ui.components.ArcticAuroraGlow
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
import com.example.ui.theme.PengoOrange
import com.example.ui.theme.PengoQuestPurple
import com.example.ui.theme.PengoSurface
import com.example.ui.theme.PengoTextPrimary
import com.example.ui.theme.PengoTextSecondary

@Composable
fun LeaguesScreen(
    profile: UserProfileEntity,
    onJoinLeague: () -> Unit
) {
    if (!profile.leagueJoined) {
        // Matches Screenshot 1 ("Welcome to Leaderboards!")
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(PengoBg)
                .statusBarsPadding()
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.weight(1f))

            // Preview card with 3 cute penguins
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .background(PengoSurface)
                    .border(2.dp, PengoBorder, RoundedCornerShape(22.dp))
            ) {
                LeaguePreviewRow(PengoQuestPurple, PenguinMood.HAPPY, false, "none")
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(PengoSurface.copy(alpha = 0.65f))
                        .border(1.5.dp, PengoBorder)
                ) {
                    LeaguePreviewRow(PengoBlue, PenguinMood.COOL, true, "sunglasses")
                }
                LeaguePreviewRow(PengoGold, PenguinMood.WAVE, false, "beanie")
            }

            Spacer(Modifier.height(34.dp))
            Text(
                "Welcome to Leaderboards!",
                style = MaterialTheme.typography.headlineLarge,
                color = PengoTextPrimary,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(10.dp))
            Text(
                "Do lessons offline to earn XP and climb through Bronze, Silver, Gold, and Diamond tiers!",
                style = MaterialTheme.typography.bodyLarge,
                color = PengoTextSecondary,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.weight(1f))
            PengoButton(
                text = "CONTINUE",
                onClick = onJoinLeague,
                containerColor = PengoBlue,
                lipColor = PengoBlueLip,
                tag = "leagues_continue_button",
                modifier = Modifier.fillMaxWidth()
            )
        }
        return
    }

    val tierName = when {
        profile.totalXp >= 1500 -> "Diamond"
        profile.totalXp >= 900 -> "Obsidian"
        profile.totalXp >= 500 -> "Gold"
        profile.totalXp >= 300 -> "Silver"
        else -> "Bronze"
    }
    val tierColor = when (tierName) {
        "Diamond" -> PengoBlue
        "Obsidian" -> PengoQuestPurple
        "Gold" -> PengoGold
        "Silver" -> Color(0xFFC5D2D8)
        else -> Color(0xFFD2934A)
    }

    val members = listOf(
        LeagueMember(0, "Kaito (Bot)", 620, PengoEmerald),
        LeagueMember(0, "Maya (Bot)", 440, PengoQuestPurple),
        LeagueMember(0, "Arjun (Bot)", 320, PengoOrange),
        LeagueMember(0, profile.displayName, profile.totalXp, parseHexColor(profile.avatarColorHex, PengoBlue), isMe = true),
        LeagueMember(0, "Lina (Bot)", 190, PengoGreen),
        LeagueMember(0, "Momo (Bot)", 120, Color(0xFFFF86D0))
    ).sortedByDescending { it.xp }.mapIndexed { idx, m -> m.copy(rank = idx + 1) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PengoBg)
    ) {
        ArcticAuroraGlow(
            primaryColor = tierColor,
            secondaryColor = PengoQuestPurple,
            accentColor = PengoBlue
        )
        Column(modifier = Modifier.fillMaxSize()) {
            // Tier Banner Header with subtle sheen & rounded bottom
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp))
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(tierColor.copy(alpha = 0.16f), PengoSurface)
                        )
                    )
                    .border(1.dp, tierColor.copy(alpha = 0.25f), RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp))
                    .statusBarsPadding()
                    .padding(horizontal = 20.dp, vertical = 18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
            val trophyInf = rememberInfiniteTransition(label = "tier_pulse")
            val trophyScale by trophyInf.animateFloat(
                initialValue = 0.96f,
                targetValue = 1.09f,
                animationSpec = infiniteRepeatable(tween(950, easing = EaseInOutSine), RepeatMode.Reverse),
                label = "t_scale"
            )
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                listOf(Color(0xFFD2934A), Color(0xFFC5D2D8), PengoGold, PengoQuestPurple, PengoBlue).forEach { c ->
                    val active = c == tierColor
                    Box(
                        modifier = Modifier
                            .size(if (active) 56.dp else 38.dp)
                            .graphicsLayer {
                                if (active) {
                                    scaleX = trophyScale
                                    scaleY = trophyScale
                                }
                            }
                            .clip(RoundedCornerShape(14.dp))
                            .background(c.copy(alpha = if (active) 0.25f else 0.1f))
                            .border(if (active) 2.5.dp else 1.dp, c.copy(alpha = if (active) 1f else 0.35f), RoundedCornerShape(14.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = c, modifier = Modifier.size(if (active) 34.dp else 20.dp))
                    }
                }
            }
            Spacer(Modifier.height(12.dp))
            Text("$tierName League", style = MaterialTheme.typography.headlineMedium, color = tierColor)
            Text("Local Offline Practice Ladder", style = MaterialTheme.typography.bodyMedium, color = PengoTextSecondary)
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(members, key = { it.name }) { member ->
                PengoCard(
                    containerColor = if (member.isMe) PengoBlueBgTint else PengoSurface,
                    borderColor = if (member.isMe) PengoBlue else PengoBorder,
                    lipDepth = 2.dp
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            "${member.rank}",
                            color = when (member.rank) {
                                1 -> PengoGold
                                2 -> Color(0xFFC5D2D8)
                                3 -> Color(0xFFD2934A)
                                else -> PengoTextSecondary
                            },
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            modifier = Modifier.size(width = 24.dp, height = 24.dp),
                            textAlign = TextAlign.Center
                        )
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(member.avatarColor.copy(alpha = 0.28f))
                                .border(2.dp, member.avatarColor, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                member.name.take(1).uppercase(),
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                        Text(
                            if (member.isMe) "${member.name} (You)" else member.name,
                            color = PengoTextPrimary,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.ExtraBold,
                            modifier = Modifier.weight(1f)
                        )
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                            Icon(Icons.Rounded.Bolt, contentDescription = null, tint = PengoGold, modifier = Modifier.size(18.dp))
                            Text("${member.xp} XP", color = PengoTextPrimary, fontSize = 14.sp, fontWeight = FontWeight.ExtraBold)
                        }
                    }
                }
            }
        }
        }
    }
}

@Composable
private fun LeaguePreviewRow(color: Color, mood: PenguinMood, highlighted: Boolean, hat: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Box(Modifier.size(10.dp).clip(CircleShape).background(if (highlighted) PengoGreen else PengoTextSecondary.copy(alpha = 0.6f)))
        Box(
            modifier = Modifier
                .size(54.dp)
                .clip(CircleShape)
                .background(color.copy(alpha = 0.22f))
                .border(2.dp, color, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            AnimatedPenguinCanvas(size = 46.dp, mood = mood, hat = hat)
        }
        Box(
            modifier = Modifier
                .weight(0.75f)
                .height(14.dp)
                .clip(CircleShape)
                .background(PengoBorder.copy(alpha = 0.9f))
        )
        Spacer(Modifier.weight(0.25f))
    }
}
