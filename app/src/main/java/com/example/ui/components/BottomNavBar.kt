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
            .background(PengoBg.copy(alpha = 0.96f))
    ) {
        HorizontalDivider(color = PengoBorder.copy(alpha = 0.8f), thickness = 1.dp)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .height(64.dp)
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            val inactive = Color(0xFF6B818E)
            NavTabItem(
                selected = currentTab == AppTab.LEARN,
                onClick = { onSelectTab(AppTab.LEARN) },
                accentColor = PengoBlue,
                tag = "nav_learn",
                contentDescription = "Learn"
            ) {
                Icon(
                    Icons.Rounded.Home,
                    contentDescription = null,
                    tint = if (currentTab == AppTab.LEARN) PengoBlue else inactive,
                    modifier = Modifier.size(25.dp)
                )
            }
            NavTabItem(
                selected = currentTab == AppTab.QUESTS,
                onClick = { onSelectTab(AppTab.QUESTS) },
                accentColor = PengoOrange,
                showDot = hasClaimableQuest,
                tag = "nav_quests",
                contentDescription = "Quests"
            ) {
                Icon(
                    Icons.Rounded.Inventory2,
                    contentDescription = null,
                    tint = if (currentTab == AppTab.QUESTS) PengoOrange else inactive,
                    modifier = Modifier.size(23.dp)
                )
            }
            NavTabItem(
                selected = currentTab == AppTab.LEAGUES,
                onClick = { onSelectTab(AppTab.LEAGUES) },
                accentColor = PengoGold,
                tag = "nav_leagues",
                contentDescription = "Leagues"
            ) {
                Icon(
                    Icons.Rounded.EmojiEvents,
                    contentDescription = null,
                    tint = if (currentTab == AppTab.LEAGUES) PengoGold else inactive,
                    modifier = Modifier.size(23.dp)
                )
            }
            NavTabItem(
                selected = currentTab == AppTab.CHARACTERS,
                onClick = { onSelectTab(AppTab.CHARACTERS) },
                accentColor = PengoBlue,
                tag = "nav_characters",
                contentDescription = "Characters"
            ) {
                if (isJapaneseCourse) {
                    Text(
                        "あ",
                        color = if (currentTab == AppTab.CHARACTERS) PengoBlue else inactive,
                        fontSize = 21.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                } else {
                    Icon(
                        Icons.Rounded.Translate,
                        contentDescription = null,
                        tint = if (currentTab == AppTab.CHARACTERS) PengoBlue else inactive,
                        modifier = Modifier.size(23.dp)
                    )
                }
            }
            NavTabItem(
                selected = currentTab == AppTab.FEED,
                onClick = { onSelectTab(AppTab.FEED) },
                accentColor = PengoPink,
                tag = "nav_feed",
                contentDescription = "Feed"
            ) {
                Icon(
                    Icons.Rounded.Favorite,
                    contentDescription = null,
                    tint = if (currentTab == AppTab.FEED) PengoPink else inactive,
                    modifier = Modifier.size(22.dp)
                )
            }
            NavTabItem(
                selected = currentTab == AppTab.PROFILE,
                onClick = { onSelectTab(AppTab.PROFILE) },
                accentColor = PengoQuestPurple,
                tag = "nav_more",
                contentDescription = "More and Profile"
            ) {
                Icon(
                    imageVector = Icons.Rounded.MoreHoriz,
                    contentDescription = null,
                    tint = if (currentTab == AppTab.PROFILE) PengoQuestPurple else inactive,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}

@Composable
private fun NavTabItem(
    selected: Boolean,
    onClick: () -> Unit,
    accentColor: Color = PengoBlue,
    showDot: Boolean = false,
    tag: String,
    contentDescription: String,
    icon: @Composable () -> Unit
) {
    val shape = RoundedCornerShape(16.dp)
    val scale by animateFloatAsState(
        targetValue = if (selected) 1.09f else 0.95f,
        animationSpec = spring(dampingRatio = 0.48f, stiffness = Spring.StiffnessMedium),
        label = "tab_scale"
    )
    val liftY by animateFloatAsState(
        targetValue = if (selected) -2.5f else 0f,
        animationSpec = spring(dampingRatio = 0.52f, stiffness = Spring.StiffnessMedium),
        label = "tab_lift"
    )
    val indicatorWidth by animateFloatAsState(
        targetValue = if (selected) 1f else 0f,
        animationSpec = spring(dampingRatio = 0.6f, stiffness = Spring.StiffnessMedium),
        label = "tab_indicator"
    )
    val bgColor by animateColorAsState(
        targetValue = if (selected) accentColor.copy(alpha = 0.16f) else Color.Transparent,
        animationSpec = tween(220),
        label = "tab_bg"
    )
    val dotPulse = if (showDot) {
        val inf = rememberInfiniteTransition(label = "quest_dot")
        val p by inf.animateFloat(
            initialValue = 0.85f,
            targetValue = 1.24f,
            animationSpec = infiniteRepeatable(tween(760, easing = EaseInOutSine), RepeatMode.Reverse),
            label = "dot_scale"
        )
        p
    } else 1f

    Box(
        modifier = Modifier
            .testTag(tag)
            .size(width = 50.dp, height = 48.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
                translationY = liftY
            }
            .clip(shape)
            .background(bgColor)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Box(modifier = Modifier.offset(y = if (selected) (-1).dp else 0.dp)) {
            icon()
        }
        if (indicatorWidth > 0.05f) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 4.dp)
                    .size(width = (18.dp * indicatorWidth), height = 3.dp)
                    .clip(CircleShape)
                    .background(accentColor.copy(alpha = indicatorWidth))
            )
        }
        if (showDot) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = (-9).dp, y = 9.dp)
                    .size(9.dp)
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
