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

        // Soft celebration aura
        if (celebrating) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(PengoGold.copy(alpha = 0.28f * sparklePulse), Color.Transparent),
                    center = Offset(cx, h * 0.50f),
                    radius = w * 0.54f
                ),
                radius = w * 0.54f,
                center = Offset(cx, h * 0.50f)
            )
        }

        // Ground shadow scales smoothly with bounce
        val shadowScale = (1f - ((-bob).coerceAtLeast(0f) / 28f)).coerceIn(0.68f, 1.04f)
        drawOval(
            color = Color.Black.copy(alpha = 0.22f * shadowScale),
            topLeft = Offset(cx - w * 0.30f * shadowScale, h * 0.875f),
            size = Size(w * 0.60f * shadowScale, h * 0.095f)
        )

        // Cute chubby webbed feet
        val footColor = Color(0xFFFFA024)
        val footShade = Color(0xFFE07F08)
        drawOval(
            color = footShade,
            topLeft = Offset(cx - w * 0.29f, h * 0.805f),
            size = Size(w * 0.22f, h * 0.11f)
        )
        drawOval(
            color = footColor,
            topLeft = Offset(cx - w * 0.28f, h * 0.79f),
            size = Size(w * 0.20f, h * 0.095f)
        )
        drawOval(
            color = footShade,
            topLeft = Offset(cx + w * 0.07f, h * 0.805f),
            size = Size(w * 0.22f, h * 0.11f)
        )
        drawOval(
            color = footColor,
            topLeft = Offset(cx + w * 0.08f, h * 0.79f),
            size = Size(w * 0.20f, h * 0.095f)
        )

        val bodyBrush = Brush.verticalGradient(
            colors = listOf(Color(0xFF31485C), Color(0xFF1E2E3D)),
            startY = h * 0.12f,
            endY = h * 0.88f
        )

        // Stubby rounded left flipper
        rotate(degrees = -flap - 8f, pivot = Offset(cx - w * 0.27f, h * 0.52f)) {
            drawOval(
                color = Color(0xFF20303F),
                topLeft = Offset(cx - w * 0.455f, h * 0.46f),
                size = Size(w * 0.21f, h * 0.29f)
            )
            drawOval(
                color = Color(0xFF3A536A).copy(alpha = 0.45f),
                topLeft = Offset(cx - w * 0.415f, h * 0.49f),
                size = Size(w * 0.075f, h * 0.15f)
            )
        }
        // Stubby rounded right flipper (waves warmly!)
        rotate(
            degrees = if (mood == PenguinMood.WAVE) -46f + flap else flap + 8f,
            pivot = Offset(cx + w * 0.27f, h * 0.52f)
        ) {
            drawOval(
                color = Color(0xFF20303F),
                topLeft = Offset(cx + w * 0.245f, h * 0.46f),
                size = Size(w * 0.21f, h * 0.29f)
            )
            drawOval(
                color = Color(0xFF3A536A).copy(alpha = 0.45f),
                topLeft = Offset(cx + w * 0.34f, h * 0.49f),
                size = Size(w * 0.075f, h * 0.15f)
            )
        }

        // Little fluffy head tuft (two cute curved feathers!)
        rotate(degrees = -14f, pivot = Offset(cx, h * 0.16f)) {
            drawOval(
                color = Color(0xFF31485C),
                topLeft = Offset(cx - w * 0.055f, h * 0.095f),
                size = Size(w * 0.085f, h * 0.10f)
            )
        }
        rotate(degrees = 18f, pivot = Offset(cx, h * 0.16f)) {
            drawOval(
                color = Color(0xFF3A536A),
                topLeft = Offset(cx - w * 0.02f, h * 0.105f),
                size = Size(w * 0.072f, h * 0.09f)
            )
        }

        // Plump mochi-round body silhouette
        drawOval(
            brush = bodyBrush,
            topLeft = Offset(cx - w * 0.37f, h * 0.155f),
            size = Size(w * 0.74f, h * 0.695f)
        )
        // Soft glossy head crown highlight
        drawOval(
            color = Color(0xFF6B8FB0).copy(alpha = 0.38f),
            topLeft = Offset(cx - w * 0.19f, h * 0.19f),
            size = Size(w * 0.24f, h * 0.07f)
        )

        // Fluffy cream heart-shaped face & belly
        val bellyBrush = Brush.verticalGradient(
            colors = listOf(Color(0xFFFFFFFF), Color(0xFFEAF3F9)),
            startY = h * 0.28f,
            endY = h * 0.84f
        )
        drawOval(
            brush = bellyBrush,
            topLeft = Offset(cx - w * 0.295f, h * 0.36f),
            size = Size(w * 0.59f, h * 0.46f)
        )
        // Soft wide cheek circles for kawaii proportions
        drawCircle(
            color = Color(0xFFFFFFFF),
            radius = w * 0.175f,
            center = Offset(cx - w * 0.135f, h * 0.395f)
        )
        drawCircle(
            color = Color(0xFFFFFFFF),
            radius = w * 0.175f,
            center = Offset(cx + w * 0.135f, h * 0.395f)
        )

        // Cozy Arctic Scarf
        if (hat == "scarf") {
            drawRoundRect(
                color = accentRingColor,
                topLeft = Offset(cx - w * 0.32f, h * 0.545f),
                size = Size(w * 0.64f, h * 0.095f),
                cornerRadius = CornerRadius(w * 0.05f, w * 0.05f)
            )
            drawRoundRect(
                color = Color.White.copy(alpha = 0.24f),
                topLeft = Offset(cx - w * 0.28f, h * 0.56f),
                size = Size(w * 0.56f, h * 0.024f),
                cornerRadius = CornerRadius(w * 0.02f, w * 0.02f)
            )
            // Draped tail
            drawRoundRect(
                color = accentRingColor.copy(alpha = 0.9f),
                topLeft = Offset(cx + w * 0.08f, h * 0.60f),
                size = Size(w * 0.125f, h * 0.18f),
                cornerRadius = CornerRadius(w * 0.04f, w * 0.04f)
            )
            // Cute knot puff
            drawCircle(
                color = accentRingColor,
                radius = w * 0.055f,
                center = Offset(cx + w * 0.14f, h * 0.59f)
            )
        }

        // Diffused pastel rosy blush cheeks
        val blushAlpha = if (celebrating) 0.72f else 0.52f
        val leftBlushCenter = Offset(cx - w * 0.215f, h * 0.465f)
        val rightBlushCenter = Offset(cx + w * 0.215f, h * 0.465f)
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFFFF98BA).copy(alpha = blushAlpha), Color.Transparent),
                center = leftBlushCenter,
                radius = w * 0.085f
            ),
            radius = w * 0.085f,
            center = leftBlushCenter
        )
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color(0xFFFF98BA).copy(alpha = blushAlpha), Color.Transparent),
                center = rightBlushCenter,
                radius = w * 0.085f
            ),
            radius = w * 0.085f,
            center = rightBlushCenter
        )

        // Sparkling kawaii eyes / happy blink arcs / sleek sunglasses
        val eyeY = h * 0.39f
        val leftEyeX = cx - w * 0.135f
        val rightEyeX = cx + w * 0.135f
        if (hat == "sunglasses" || mood == PenguinMood.COOL) {
            drawRoundRect(
                color = Color(0xFF101820),
                topLeft = Offset(cx - w * 0.27f, eyeY - h * 0.065f),
                size = Size(w * 0.235f, h * 0.125f),
                cornerRadius = CornerRadius(w * 0.055f, w * 0.055f)
            )
            drawRoundRect(
                color = Color(0xFF101820),
                topLeft = Offset(cx + w * 0.035f, eyeY - h * 0.065f),
                size = Size(w * 0.235f, h * 0.125f),
                cornerRadius = CornerRadius(w * 0.055f, w * 0.055f)
            )
            drawLine(
                color = Color(0xFF101820),
                start = Offset(cx - w * 0.05f, eyeY - h * 0.015f),
                end = Offset(cx + w * 0.05f, eyeY - h * 0.015f),
                strokeWidth = w * 0.035f
            )
            drawLine(
                color = Color.White.copy(alpha = 0.68f),
                start = Offset(cx - w * 0.21f, eyeY + h * 0.025f),
                end = Offset(cx - w * 0.14f, eyeY - h * 0.038f),
                strokeWidth = w * 0.024f,
                cap = androidx.compose.ui.graphics.StrokeCap.Round
            )
            drawLine(
                color = Color.White.copy(alpha = 0.55f),
                start = Offset(cx + w * 0.095f, eyeY + h * 0.025f),
                end = Offset(cx + w * 0.165f, eyeY - h * 0.038f),
                strokeWidth = w * 0.024f,
                cap = androidx.compose.ui.graphics.StrokeCap.Round
            )
        } else if (isBlinking || celebrating) {
            // Adorable happy curved arcs (⌒ ⌒)
            val stroke = androidx.compose.ui.graphics.drawscope.Stroke(
                width = w * 0.034f,
                cap = androidx.compose.ui.graphics.StrokeCap.Round
            )
            drawArc(
                color = Color(0xFF16212B),
                startAngle = 200f,
                sweepAngle = 140f,
                useCenter = false,
                topLeft = Offset(leftEyeX - w * 0.068f, eyeY - h * 0.035f),
                size = Size(w * 0.136f, h * 0.085f),
                style = stroke
            )
            drawArc(
                color = Color(0xFF16212B),
                startAngle = 200f,
                sweepAngle = 140f,
                useCenter = false,
                topLeft = Offset(rightEyeX - w * 0.068f, eyeY - h * 0.035f),
                size = Size(w * 0.136f, h * 0.085f),
                style = stroke
            )
        } else {
            val eyeR = w * 0.076f
            // Left eye with dual sparkle highlights
            drawCircle(Color(0xFF141E28), radius = eyeR, center = Offset(leftEyeX, eyeY))
            drawCircle(Color.White, radius = w * 0.030f, center = Offset(leftEyeX - w * 0.024f, eyeY - h * 0.025f))
            drawCircle(Color.White.copy(alpha = 0.85f), radius = w * 0.014f, center = Offset(leftEyeX + w * 0.028f, eyeY + h * 0.024f))
            // Right eye with dual sparkle highlights
            drawCircle(Color(0xFF141E28), radius = eyeR, center = Offset(rightEyeX, eyeY))
            drawCircle(Color.White, radius = w * 0.030f, center = Offset(rightEyeX - w * 0.024f, eyeY - h * 0.025f))
            drawCircle(Color.White.copy(alpha = 0.85f), radius = w * 0.014f, center = Offset(rightEyeX + w * 0.028f, eyeY + h * 0.024f))
        }

        // Cute rounded pill beak with top sheen
        val beakW = w * 0.165f
        val beakH = h * if (celebrating || mood == PenguinMood.EXCITED) 0.095f else 0.078f
        drawRoundRect(
            color = Color(0xFFE07F08),
            topLeft = Offset(cx - beakW / 2f, h * 0.448f),
            size = Size(beakW, beakH),
            cornerRadius = CornerRadius(beakH * 0.6f, beakH * 0.6f)
        )
        drawRoundRect(
            color = Color(0xFFFFA826),
            topLeft = Offset(cx - beakW / 2f, h * 0.436f),
            size = Size(beakW, beakH * 0.90f),
            cornerRadius = CornerRadius(beakH * 0.6f, beakH * 0.6f)
        )
        drawOval(
            color = Color(0xFFFFD88A).copy(alpha = 0.72f),
            topLeft = Offset(cx - w * 0.045f, h * 0.448f),
            size = Size(w * 0.065f, h * 0.022f)
        )

        // Optional cozy hats
        when (hat) {
            "crown" -> {
                val crown = Path().apply {
                    moveTo(cx - w * 0.18f, h * 0.195f)
                    lineTo(cx - w * 0.21f, h * 0.06f)
                    lineTo(cx - w * 0.085f, h * 0.125f)
                    lineTo(cx, h * 0.025f)
                    lineTo(cx + w * 0.085f, h * 0.125f)
                    lineTo(cx + w * 0.21f, h * 0.06f)
                    lineTo(cx + w * 0.18f, h * 0.195f)
                    close()
                }
                drawPath(crown, color = PengoGold)
                drawCircle(Color(0xFFFFE580), radius = w * 0.025f, center = Offset(cx - w * 0.21f, h * 0.055f))
                drawCircle(Color(0xFFFFE580), radius = w * 0.028f, center = Offset(cx, h * 0.022f))
                drawCircle(Color(0xFFFFE580), radius = w * 0.025f, center = Offset(cx + w * 0.21f, h * 0.055f))
                drawCircle(PengoRed, radius = w * 0.024f, center = Offset(cx, h * 0.148f))
            }
            "beanie" -> {
                drawArc(
                    color = PengoRed,
                    startAngle = 180f,
                    sweepAngle = 180f,
                    useCenter = true,
                    topLeft = Offset(cx - w * 0.29f, h * 0.055f),
                    size = Size(w * 0.58f, h * 0.29f)
                )
                drawRoundRect(
                    color = Color(0xFFFDFEFE),
                    topLeft = Offset(cx - w * 0.31f, h * 0.16f),
                    size = Size(w * 0.62f, h * 0.078f),
                    cornerRadius = CornerRadius(w * 0.045f, w * 0.045f)
                )
                drawCircle(Color(0xFFFDFEFE), radius = w * 0.062f, center = Offset(cx, h * 0.048f))
            }
        }

        // Gentle twinkling 4-point sparkles when celebrating
        if (celebrating) {
            drawCircle(
                color = PengoGold.copy(alpha = sparklePulse),
                radius = w * 0.036f * sparklePulse,
                center = Offset(cx - w * 0.38f, h * 0.20f)
            )
            drawCircle(
                color = PengoBlue.copy(alpha = 1.05f - sparklePulse),
                radius = w * 0.030f,
                center = Offset(cx + w * 0.39f, h * 0.24f)
            )
        }
    }
}
