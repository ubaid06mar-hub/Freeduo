package com.example.ui.components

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
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.PengoBg
import com.example.ui.theme.PengoBlue
import com.example.ui.theme.PengoBorder
import com.example.ui.theme.PengoBorderDark
import com.example.ui.theme.PengoGreen
import com.example.ui.theme.PengoQuestPurple
import com.example.ui.theme.PengoSurface
import com.example.ui.theme.PengoTextMuted
import kotlin.math.cos
import kotlin.math.sin

/**
 * Tactile 3D button with spring squash-and-stretch press physics and optional glossy shimmer sweep.
 */
@Composable
fun PengoButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = PengoGreen,
    lipColor: Color = Color(0xFF46A302),
    contentColor: Color = PengoBg,
    enabled: Boolean = true,
    height: Dp = 50.dp,
    lipDepth: Dp = 3.dp,
    borderColor: Color? = null,
    shimmer: Boolean = false,
    tag: String = "",
    leadingContent: (@Composable () -> Unit)? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val effectiveLip = if (enabled) lipDepth else 2.dp
    val pressOffset by animateDpAsState(
        targetValue = if (isPressed && enabled) effectiveLip else 0.dp,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessHigh),
        label = "btn_press"
    )
    val pressScaleX by animateFloatAsState(
        targetValue = if (isPressed && enabled) 0.985f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "btn_sx"
    )
    val pressScaleY by animateFloatAsState(
        targetValue = if (isPressed && enabled) 0.96f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "btn_sy"
    )

    val shimmerShift = if (shimmer && enabled) {
        val inf = rememberInfiniteTransition(label = "btn_shimmer")
        val valShift by inf.animateFloat(
            initialValue = -0.6f,
            targetValue = 1.6f,
            animationSpec = infiniteRepeatable(tween(2400, easing = LinearEasing), RepeatMode.Restart),
            label = "shift"
        )
        valShift
    } else -2f

    val bg = if (enabled) containerColor else PengoSurface
    val lip = if (enabled) lipColor else PengoBorderDark
    val fg = if (enabled) contentColor else PengoTextMuted
    val shape = RoundedCornerShape(18.dp)

    Box(
        modifier = modifier
            .then(if (tag.isNotEmpty()) Modifier.testTag(tag) else Modifier)
            .graphicsLayer {
                scaleX = pressScaleX
                scaleY = pressScaleY
            }
            .height(height + lipDepth)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled,
                onClick = onClick
            )
    ) {
        // Bottom 3D lip
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(height)
                .align(Alignment.BottomCenter)
                .clip(shape)
                .background(lip)
        )
        // Top tactile face
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(height)
                .offset(y = pressOffset)
                .clip(shape)
                .background(bg)
                .drawWithContent {
                    drawContent()
                    if (shimmer && enabled && shimmerShift > -1f) {
                        val w = size.width
                        val startX = shimmerShift * w
                        drawRect(
                            brush = Brush.linearGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.White.copy(alpha = 0.24f),
                                    Color.Transparent
                                ),
                                start = Offset(startX - w * 0.25f, 0f),
                                end = Offset(startX + w * 0.15f, size.height)
                            )
                        )
                    }
                }
                .then(
                    if (borderColor != null && enabled) Modifier.border(BorderStroke(2.dp, borderColor), shape)
                    else Modifier
                ),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                if (leadingContent != null) leadingContent()
                Text(
                    text = text,
                    color = fg,
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 0.4.sp
                    )
                )
            }
        }
    }
}

/**
 * Tactile 3D Card with spring depression & bouncy micro-scale on tap.
 */
@Composable
fun PengoCard(
    modifier: Modifier = Modifier,
    containerColor: Color = PengoSurface,
    borderColor: Color = PengoBorder,
    borderWidth: Dp = 1.dp,
    lipDepth: Dp = 2.dp,
    cornerRadius: Dp = 20.dp,
    onClick: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val pressOffset by animateDpAsState(
        targetValue = if (isPressed && onClick != null) lipDepth else 0.dp,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessHigh),
        label = "card_press"
    )
    val pressScale by animateFloatAsState(
        targetValue = if (isPressed && onClick != null) 0.975f else 1f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "card_scale"
    )

    Box(
        modifier = modifier
            .graphicsLayer {
                scaleX = pressScale
                scaleY = pressScale
            }
            .then(
                if (onClick != null) {
                    Modifier.clickable(
                        interactionSource = interactionSource,
                        indication = null,
                        onClick = onClick
                    )
                } else Modifier
            )
    ) {
        if (lipDepth > 0.dp) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .padding(top = lipDepth)
                    .clip(shape)
                    .background(borderColor)
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .offset(y = pressOffset)
                .padding(bottom = lipDepth)
                .clip(shape)
                .background(containerColor)
                .drawWithContent {
                    drawContent()
                    drawRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color.White.copy(alpha = 0.055f), Color.Transparent),
                            startY = 0f,
                            endY = size.height * 0.45f
                        )
                    )
                }
                .border(BorderStroke(borderWidth, borderColor), shape),
            content = content
        )
    }
}

/**
 * Glossy Duolingo-style progress bar with spring fill and gentle animated light shimmer.
 */
@Composable
fun GlossyProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    fillColor: Color = PengoGreen,
    trackColor: Color = PengoBorder,
    height: Dp = 12.dp,
    label: String? = null
) {
    val animated by animateFloatAsState(
        targetValue = progress.coerceIn(0f, 1f),
        animationSpec = spring(dampingRatio = 0.68f, stiffness = Spring.StiffnessMediumLow),
        label = "progress_bar"
    )
    val shimmerInf = rememberInfiniteTransition(label = "prog_shimmer")
    val shimmerPos by shimmerInf.animateFloat(
        initialValue = -0.5f,
        targetValue = 1.6f,
        animationSpec = infiniteRepeatable(tween(2200, easing = LinearEasing), RepeatMode.Restart),
        label = "prog_spos"
    )

    Box(
        modifier = modifier
            .height(height)
            .clip(CircleShape)
            .background(trackColor),
        contentAlignment = Alignment.CenterStart
    ) {
        if (animated > 0.01f) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(animated.coerceAtLeast(0.06f))
                    .fillMaxHeight()
                    .clip(CircleShape)
                    .background(fillColor)
                    .drawWithContent {
                        drawContent()
                        val w = size.width
                        val sx = shimmerPos * w
                        drawRect(
                            brush = Brush.horizontalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.White.copy(alpha = 0.25f),
                                    Color.Transparent
                                ),
                                startX = sx - w * 0.28f,
                                endX = sx + w * 0.28f
                            )
                        )
                    }
            ) {
                // Glossy inner top highlight sheen
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.90f)
                        .height(height * 0.28f)
                        .align(Alignment.TopCenter)
                        .padding(top = 2.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.34f))
                )
            }
        }
        if (label != null) {
            Text(
                text = label,
                color = Color.White,
                fontSize = 11.sp,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier.align(Alignment.Center)
            )
        }
    }
}

/**
 * Subtle breathing Arctic Aurora radial backdrop for Auth, Onboarding & hero screens.
 */
@Composable
fun ArcticAuroraGlow(
    modifier: Modifier = Modifier,
    primaryColor: Color = PengoBlue,
    secondaryColor: Color = PengoQuestPurple,
    accentColor: Color = PengoGreen
) {
    val inf = rememberInfiniteTransition(label = "aurora")
    val drift by inf.animateFloat(
        initialValue = 0f,
        targetValue = (Math.PI * 2).toFloat(),
        animationSpec = infiniteRepeatable(tween(9000, easing = LinearEasing), RepeatMode.Restart),
        label = "aurora_drift"
    )
    val pulse by inf.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(tween(3800, easing = EaseInOutSine), RepeatMode.Reverse),
        label = "aurora_pulse"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val c1 = Offset(w * (0.25f + 0.14f * cos(drift)), h * (0.18f + 0.05f * sin(drift)))
        val c2 = Offset(w * (0.78f + 0.12f * sin(drift)), h * (0.34f + 0.06f * cos(drift)))
        val c3 = Offset(w * (0.50f + 0.10f * cos(drift * 0.8f)), h * (0.80f + 0.05f * sin(drift)))

        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(primaryColor.copy(alpha = 0.14f), Color.Transparent),
                center = c1,
                radius = w * 0.65f * pulse
            ),
            radius = w * 0.65f * pulse,
            center = c1
        )
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(secondaryColor.copy(alpha = 0.12f), Color.Transparent),
                center = c2,
                radius = w * 0.58f
            ),
            radius = w * 0.58f,
            center = c2
        )
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(accentColor.copy(alpha = 0.08f), Color.Transparent),
                center = c3,
                radius = w * 0.62f * pulse
            ),
            radius = w * 0.62f * pulse,
            center = c3
        )
    }
}
