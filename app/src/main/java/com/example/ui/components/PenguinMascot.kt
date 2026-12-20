package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.EaseInOutSine
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.PenguinMood
import com.example.ui.theme.PengoBlue
import com.example.ui.theme.PengoCoolBg
import com.example.ui.theme.PengoGold
import com.example.ui.theme.PengoOrange
import com.example.ui.theme.PengoQuestPurple
import com.example.ui.theme.PengoRed
import com.example.ui.theme.PengoStudyBg
import com.example.ui.theme.PengoWaveBg
import kotlinx.coroutines.launch

@Composable
fun PenguinArtwork(
    mood: PenguinMood,
    modifier: Modifier = Modifier,
    size: Dp = 120.dp,
    circular: Boolean = false,
    animateFloat: Boolean = true,
    interactive: Boolean = true
) {
    val scope = rememberCoroutineScope()
    val tapBounce = remember { Animatable(1f) }
    val tapTilt = remember { Animatable(0f) }

    val transition = rememberInfiniteTransition(label = "pengo_art_float")
    val bobY by transition.animateFloat(
        initialValue = if (animateFloat) -4f else 0f,
        targetValue = if (animateFloat) 4f else 0f,
        animationSpec = infiniteRepeatable(tween(2100, easing = EaseInOutSine), RepeatMode.Reverse),
        label = "bob"
    )
    val breatheScale by transition.animateFloat(
        initialValue = if (animateFloat) 0.99f else 1f,
        targetValue = if (animateFloat) 1.02f else 1f,
        animationSpec = infiniteRepeatable(tween(2400, easing = EaseInOutSine), RepeatMode.Reverse),
        label = "breathe"
    )
    val resId = when (mood) {
        PenguinMood.STUDY -> R.drawable.img_penguin_study_1797771841285
        PenguinMood.COOL -> R.drawable.img_penguin_cool_1797771843043
        PenguinMood.QUEST, PenguinMood.EXCITED -> R.drawable.img_penguin_quest_1797771843380
        else -> R.drawable.img_penguin_wave_1797771840441
    }
    val bg = when (mood) {
        PenguinMood.STUDY -> PengoStudyBg
        PenguinMood.COOL -> PengoCoolBg
        PenguinMood.QUEST, PenguinMood.EXCITED -> PengoQuestPurple
        else -> PengoWaveBg
    }

    Box(
        modifier = modifier
            .size(size)
            .offset(y = bobY.dp)
            .graphicsLayer {
                val s = breatheScale * tapBounce.value
                scaleX = s
                scaleY = if (tapBounce.value > 1f) s * 1.04f else s
                rotationZ = tapTilt.value
            }
            .then(if (circular) Modifier.clip(CircleShape) else Modifier)
            .background(bg)
            .then(
                if (interactive) {
                    Modifier.clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        scope.launch {
                            launch {
                                tapBounce.snapTo(0.86f)
                                tapBounce.animateTo(1f, spring(dampingRatio = 0.42f, stiffness = Spring.StiffnessMedium))
                            }
                            launch {
                                tapTilt.snapTo(-8f)
                                tapTilt.animateTo(6f, tween(90))
                                tapTilt.animateTo(0f, spring(dampingRatio = 0.4f, stiffness = Spring.StiffnessMedium))
                            }
                        }
                    }
                } else Modifier
            ),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = resId),
            contentDescription = "Pengo the penguin mascot",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
    }
}

/**
 * Live animated vector Penguin built in Compose Canvas with real blinking eyes,
 * wing flaps, squash-and-stretch jumps, mood head tilts, tap reactions, floating sparkles,
 * and customizable hats/scarves!
 */
@Composable
fun AnimatedPenguinCanvas(
    modifier: Modifier = Modifier,
    size: Dp = 84.dp,
    mood: PenguinMood = PenguinMood.HAPPY,
    hat: String = "none",
    accentRingColor: Color = PengoBlue,
    celebrating: Boolean = false,
    interactive: Boolean = true
) {
    val scope = rememberCoroutineScope()
    val tapJump = remember { Animatable(0f) }
    val tapSquash = remember { Animatable(1f) }
    val tapWiggle = remember { Animatable(0f) }

    val infinite = rememberInfiniteTransition(label = "pengo_canvas")
    val bob by infinite.animateFloat(
        initialValue = if (celebrating) -9f else -2.8f,
        targetValue = if (celebrating) 2.5f else 2.8f,
        animationSpec = infiniteRepeatable(
            tween(if (celebrating) 390 else 1550, easing = EaseInOutSine),
            RepeatMode.Reverse
        ),
        label = "bob"
    )
    val flap by infinite.animateFloat(
        initialValue = if (celebrating) -38f else -9f,
        targetValue = if (celebrating) 25f else 12f,
        animationSpec = infiniteRepeatable(
            tween(if (celebrating) 240 else 1600, easing = EaseInOutSine),
            RepeatMode.Reverse
        ),
        label = "flap"
    )
    val blinkPhase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(3400), RepeatMode.Restart),
        label = "blink"
    )
    val sparklePulse by infinite.animateFloat(
        initialValue = 0.25f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(680, easing = EaseInOutSine), RepeatMode.Reverse),
        label = "sparkle"
    )

    val isBlinking = blinkPhase in 0.92f..0.98f && !celebrating
    val moodTilt = when (mood) {
        PenguinMood.THINKING -> -5f
        PenguinMood.ENCOURAGING -> 4f
        else -> 0f
    }
    val baseScale = if (celebrating) 1.07f else 1f
    val dynamicSquashX = if (celebrating) (if (bob > 0f) 1.06f else 0.96f) else 1f
    val dynamicSquashY = if (celebrating) (if (bob > 0f) 0.94f else 1.05f) else 1f

    Canvas(
        modifier = modifier
            .size(size)
            .offset(y = (bob + tapJump.value).dp)
            .graphicsLayer {
                scaleX = baseScale * dynamicSquashX * (2f - tapSquash.value)
                scaleY = baseScale * dynamicSquashY * tapSquash.value
                rotationZ = moodTilt + tapWiggle.value
            }
            .then(
                if (interactive) {
                    Modifier.clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) {
                        scope.launch {
                            launch {
                                tapJump.animateTo(-14f, tween(110))
                                tapJump.animateTo(0f, spring(dampingRatio = 0.4f, stiffness = Spring.StiffnessMedium))
                            }
                            launch {
                                tapSquash.snapTo(0.84f)
                                tapSquash.animateTo(1f, spring(dampingRatio = 0.45f, stiffness = Spring.StiffnessMedium))
                            }
                            launch {
                                tapWiggle.snapTo(-10f)
                                tapWiggle.animateTo(9f, tween(90))
                                tapWiggle.animateTo(0f, spring(dampingRatio = 0.42f, stiffness = Spring.StiffnessMedium))
                            }
                        }
                    }
                } else Modifier
            )
    ) {
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f

        // Celebration glowing halo
        if (celebrating) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(PengoGold.copy(alpha = 0.34f * sparklePulse), Color.Transparent),
                    center = Offset(cx, h * 0.48f),
                    radius = w * 0.54f
                ),
                radius = w * 0.54f,
                center = Offset(cx, h * 0.48f)
            )
        }

        // Soft ground shadow (scales inversely with jump height!)
        val shadowScale = (1f - ((-bob).coerceAtLeast(0f) / 28f)).coerceIn(0.65f, 1.05f)
        drawOval(
            color = Color.Black.copy(alpha = 0.28f * shadowScale),
            topLeft = Offset(cx - w * 0.32f * shadowScale, h * 0.87f),
            size = Size(w * 0.64f * shadowScale, h * 0.11f)
        )

        // Feet
        drawOval(
            color = PengoOrange,
            topLeft = Offset(cx - w * 0.28f, h * 0.80f),
            size = Size(w * 0.22f, h * 0.11f)
        )
        drawOval(
            color = PengoOrange,
            topLeft = Offset(cx + w * 0.06f, h * 0.80f),
            size = Size(w * 0.22f, h * 0.11f)
        )

        // Left Flipper
        rotate(degrees = -flap, pivot = Offset(cx - w * 0.28f, h * 0.48f)) {
            drawOval(
                color = Color(0xFF1F2B38),
                topLeft = Offset(cx - w * 0.45f, h * 0.44f),
                size = Size(w * 0.22f, h * 0.32f)
            )
        }
        // Right Flipper
        rotate(
            degrees = if (mood == PenguinMood.WAVE) -42f + flap else flap,
            pivot = Offset(cx + w * 0.28f, h * 0.48f)
        ) {
            drawOval(
                color = Color(0xFF1F2B38),
                topLeft = Offset(cx + w * 0.23f, h * 0.44f),
                size = Size(w * 0.22f, h * 0.32f)
            )
        }

        // Body silhouette
        drawOval(
            color = Color(0xFF233242),
            topLeft = Offset(cx - w * 0.34f, h * 0.14f),
            size = Size(w * 0.68f, h * 0.72f)
        )
        // Soft blue head shine
        drawOval(
            color = Color(0xFF456280).copy(alpha = 0.60f),
            topLeft = Offset(cx - w * 0.16f, h * 0.18f),
            size = Size(w * 0.22f, h * 0.08f)
        )

        // Fluffy white belly & face patch
        drawOval(
            color = Color(0xFFF6FAFD),
            topLeft = Offset(cx - w * 0.25f, h * 0.34f),
            size = Size(w * 0.50f, h * 0.49f)
        )
        drawCircle(
            color = Color(0xFFF6FAFD),
            radius = w * 0.15f,
            center = Offset(cx - w * 0.12f, h * 0.37f)
        )
        drawCircle(
            color = Color(0xFFF6FAFD),
            radius = w * 0.15f,
            center = Offset(cx + w * 0.12f, h * 0.37f)
        )

        // Arctic Scarf
        if (hat == "scarf") {
            drawRoundRect(
                color = accentRingColor,
                topLeft = Offset(cx - w * 0.29f, h * 0.51f),
                size = Size(w * 0.58f, h * 0.10f),
                cornerRadius = CornerRadius(12f, 12f)
            )
            drawRoundRect(
                color = accentRingColor.copy(alpha = 0.85f),
                topLeft = Offset(cx + w * 0.08f, h * 0.56f),
                size = Size(w * 0.12f, h * 0.18f),
                cornerRadius = CornerRadius(8f, 8f)
            )
        }

        // Rosy cheeks
        drawOval(
            color = Color(0xFFFF9EBB).copy(alpha = if (celebrating) 0.85f else 0.65f),
            topLeft = Offset(cx - w * 0.23f, h * 0.43f),
            size = Size(w * 0.10f, h * 0.055f)
        )
        drawOval(
            color = Color(0xFFFF9EBB).copy(alpha = if (celebrating) 0.85f else 0.65f),
            topLeft = Offset(cx + w * 0.13f, h * 0.43f),
            size = Size(w * 0.10f, h * 0.055f)
        )

        // Eyes or Sunglasses
        val eyeY = h * 0.36f
        if (hat == "sunglasses" || mood == PenguinMood.COOL) {
            drawRoundRect(
                color = Color(0xFF10161D),
                topLeft = Offset(cx - w * 0.25f, eyeY - h * 0.06f),
                size = Size(w * 0.22f, h * 0.12f),
                cornerRadius = CornerRadius(8f, 8f)
            )
            drawRoundRect(
                color = Color(0xFF10161D),
                topLeft = Offset(cx + w * 0.03f, eyeY - h * 0.06f),
                size = Size(w * 0.22f, h * 0.12f),
                cornerRadius = CornerRadius(8f, 8f)
            )
            drawLine(
                color = Color(0xFF10161D),
                start = Offset(cx - w * 0.05f, eyeY - h * 0.02f),
                end = Offset(cx + w * 0.05f, eyeY - h * 0.02f),
                strokeWidth = w * 0.035f
            )
            drawLine(
                color = Color.White.copy(alpha = 0.72f),
                start = Offset(cx - w * 0.20f, eyeY + h * 0.02f),
                end = Offset(cx - w * 0.13f, eyeY - h * 0.04f),
                strokeWidth = w * 0.022f
            )
        } else if (isBlinking) {
            drawLine(
                color = Color(0xFF141E28),
                start = Offset(cx - w * 0.17f, eyeY),
                end = Offset(cx - w * 0.07f, eyeY),
                strokeWidth = w * 0.035f
            )
            drawLine(
                color = Color(0xFF141E28),
                start = Offset(cx + w * 0.07f, eyeY),
                end = Offset(cx + w * 0.17f, eyeY),
                strokeWidth = w * 0.035f
            )
        } else {
            drawCircle(Color(0xFF141E28), radius = w * 0.065f, center = Offset(cx - w * 0.12f, eyeY))
            drawCircle(Color.White, radius = w * 0.025f, center = Offset(cx - w * 0.14f, eyeY - h * 0.02f))
            drawCircle(Color(0xFF141E28), radius = w * 0.065f, center = Offset(cx + w * 0.12f, eyeY))
            drawCircle(Color.White, radius = w * 0.025f, center = Offset(cx + w * 0.10f, eyeY - h * 0.02f))
        }

        // Cute orange beak
        val beak = Path().apply {
            moveTo(cx - w * 0.09f, h * 0.42f)
            lineTo(cx + w * 0.09f, h * 0.42f)
            lineTo(cx, h * if (celebrating || mood == PenguinMood.EXCITED) 0.515f else 0.49f)
            close()
        }
        drawPath(beak, color = PengoOrange)
        drawLine(
            color = Color(0xFFD97200),
            start = Offset(cx - w * 0.07f, h * 0.43f),
            end = Offset(cx + w * 0.07f, h * 0.43f),
            strokeWidth = w * 0.015f
        )

        // Optional Hats
        when (hat) {
            "crown" -> {
                val crown = Path().apply {
                    moveTo(cx - w * 0.18f, h * 0.19f)
                    lineTo(cx - w * 0.21f, h * 0.05f)
                    lineTo(cx - w * 0.08f, h * 0.12f)
                    lineTo(cx, h * 0.02f)
                    lineTo(cx + w * 0.08f, h * 0.12f)
                    lineTo(cx + w * 0.21f, h * 0.05f)
                    lineTo(cx + w * 0.18f, h * 0.19f)
                    close()
                }
                drawPath(crown, color = PengoGold)
                drawCircle(PengoRed, radius = w * 0.025f, center = Offset(cx, h * 0.14f))
            }
            "beanie" -> {
                drawArc(
                    color = PengoRed,
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = true,
                    topLeft = Offset(cx - w * 0.27f, h * 0.05f),
                    size = Size(w * 0.54f, h * 0.28f)
                )
                drawRoundRect(
                    color = Color.White,
                    topLeft = Offset(cx - w * 0.29f, h * 0.15f),
                    size = Size(w * 0.58f, h * 0.07f),
                    cornerRadius = CornerRadius(10f, 10f)
                )
                drawCircle(Color.White, radius = w * 0.055f, center = Offset(cx, h * 0.04f))
            }
        }

        // Joyful twinkling sparkles when celebrating
        if (celebrating) {
            drawCircle(
                color = PengoGold.copy(alpha = sparklePulse),
                radius = w * 0.04f * sparklePulse,
                center = Offset(cx - w * 0.36f, h * 0.18f)
            )
            drawCircle(
                color = PengoBlue.copy(alpha = 1.1f - sparklePulse),
                radius = w * 0.035f,
                center = Offset(cx + w * 0.38f, h * 0.22f)
            )
        }
    }
}
