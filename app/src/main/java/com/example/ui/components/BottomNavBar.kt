package com.example.ui.components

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
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.MoreHoriz
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AppTab
import com.example.ui.theme.PengoBg
import com.example.ui.theme.PengoBlue
import com.example.ui.theme.PengoBlueBgTint
import com.example.ui.theme.PengoBorder
import com.example.ui.theme.PengoGold
import com.example.ui.theme.PengoOrange
import com.example.ui.theme.PengoPink
import com.example.ui.theme.PengoQuestPurple
import com.example.ui.theme.PengoRed

@Composable
fun PengoBottomNavBar(
    currentTab: AppTab,
    onSelectTab: (AppTab) -> Unit,
    hasClaimableQuest: Boolean,
    isJapaneseCourse: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(PengoBg)
    ) {
        HorizontalDivider(color = PengoBorder, thickness = 2.dp)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .height(68.dp)
                .padding(horizontal = 6.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            NavTabItem(
                selected = currentTab == AppTab.LEARN,
                onClick = { onSelectTab(AppTab.LEARN) },
                tag = "nav_learn",
                contentDescription = "Learn"
            ) {
                Icon(Icons.Rounded.Home, contentDescription = null, tint = PengoGold, modifier = Modifier.size(28.dp))
            }
            NavTabItem(
                selected = currentTab == AppTab.QUESTS,
                onClick = { onSelectTab(AppTab.QUESTS) },
                showDot = hasClaimableQuest,
                tag = "nav_quests",
                contentDescription = "Quests"
            ) {
                Icon(Icons.Rounded.Inventory2, contentDescription = null, tint = PengoOrange, modifier = Modifier.size(26.dp))
            }
            NavTabItem(
                selected = currentTab == AppTab.LEAGUES,
                onClick = { onSelectTab(AppTab.LEAGUES) },
                tag = "nav_leagues",
                contentDescription = "Leagues"
            ) {
                Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = Color(0xFFD2934A), modifier = Modifier.size(26.dp))
            }
            NavTabItem(
                selected = currentTab == AppTab.CHARACTERS,
                onClick = { onSelectTab(AppTab.CHARACTERS) },
                tag = "nav_characters",
                contentDescription = "Characters"
            ) {
                if (isJapaneseCourse) {
                    Text("あ", color = PengoBlue, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
                } else {
                    Icon(Icons.Rounded.Translate, contentDescription = null, tint = PengoBlue, modifier = Modifier.size(25.dp))
                }
            }
            NavTabItem(
                selected = currentTab == AppTab.FEED,
                onClick = { onSelectTab(AppTab.FEED) },
                tag = "nav_feed",
                contentDescription = "Feed"
            ) {
                Icon(Icons.Rounded.Favorite, contentDescription = null, tint = PengoPink, modifier = Modifier.size(25.dp))
            }
            NavTabItem(
                selected = currentTab == AppTab.PROFILE,
                onClick = { onSelectTab(AppTab.PROFILE) },
                tag = "nav_more",
                contentDescription = "More and Profile"
            ) {
                Icon(
                    imageVector = Icons.Rounded.MoreHoriz,
                    contentDescription = null,
                    tint = PengoQuestPurple,
                    modifier = Modifier.size(26.dp)
                )
            }
        }
    }
}

@Composable
private fun NavTabItem(
    selected: Boolean,
    onClick: () -> Unit,
    showDot: Boolean = false,
    tag: String,
    contentDescription: String,
    icon: @Composable () -> Unit
) {
    val shape = RoundedCornerShape(14.dp)
    val scale by animateFloatAsState(
        targetValue = if (selected) 1.09f else 0.94f,
        animationSpec = spring(dampingRatio = 0.45f, stiffness = Spring.StiffnessMedium),
        label = "tab_scale"
    )
    val bgColor by animateColorAsState(
        targetValue = if (selected) PengoBlueBgTint else Color.Transparent,
        animationSpec = tween(220),
        label = "tab_bg"
    )
    val borderColor by animateColorAsState(
        targetValue = if (selected) PengoBlue else Color.Transparent,
        animationSpec = tween(220),
        label = "tab_border"
    )
    val dotPulse = if (showDot) {
        val inf = rememberInfiniteTransition(label = "quest_dot")
        val p by inf.animateFloat(
            initialValue = 0.85f,
            targetValue = 1.28f,
            animationSpec = infiniteRepeatable(tween(720, easing = EaseInOutSine), RepeatMode.Reverse),
            label = "dot_scale"
        )
        p
    } else 1f

    Box(
        modifier = Modifier
            .testTag(tag)
            .size(width = 52.dp, height = 48.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(shape)
            .background(bgColor)
            .border(2.dp, borderColor, shape)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        icon()
        if (showDot) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = (-7).dp, y = 7.dp)
                    .size(10.dp)
                    .graphicsLayer {
                        scaleX = dotPulse
                        scaleY = dotPulse
                    }
                    .clip(CircleShape)
                    .background(PengoRed)
                    .border(1.5.dp, PengoBg, CircleShape)
            )
        }
    }
}
