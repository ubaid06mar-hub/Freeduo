package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import com.example.ui.theme.PengoBlue
import com.example.ui.theme.PengoGold
import com.example.ui.theme.PengoGreen
import com.example.ui.theme.PengoPink
import com.example.ui.theme.PengoQuestPurple
import com.example.ui.theme.PengoRed
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

private enum class ConfettiShape { RIBBON, CIRCLE, STAR }

private data class ConfettiPiece(
    val angleRad: Float,
    val speed: Float,
    val color: Color,
    val size: Float,
    val spinSpeed: Float,
    val swayFreq: Float,
    val swayAmp: Float,
    val shape: ConfettiShape
)

@Composable
fun ConfettiBurst(
    triggerKey: Any?,
    modifier: Modifier = Modifier
) {
    val palette = listOf(PengoGreen, PengoBlue, PengoGold, PengoPink, PengoQuestPurple, PengoRed)
    val pieces = remember(triggerKey) {
        val rng = Random(System.nanoTime())
        List(64) {
            val shape = when (it % 5) {
                0 -> ConfettiShape.STAR
                1 -> ConfettiShape.CIRCLE
                else -> ConfettiShape.RIBBON
            }
            ConfettiPiece(
                angleRad = (rng.nextFloat() * 360f) * (Math.PI / 180.0).toFloat(),
                speed = rng.nextFloat() * 0.72f + 0.22f,
                color = palette[it % palette.size],
                size = rng.nextFloat() * 11f + 7f,
                spinSpeed = rng.nextFloat() * 540f - 270f,
                swayFreq = rng.nextFloat() * 6f + 3f,
                swayAmp = rng.nextFloat() * 24f + 8f,
                shape = shape
            )
        }
    }
    val progress = remember(triggerKey) { Animatable(0f) }

    LaunchedEffect(triggerKey) {
        progress.snapTo(0f)
        progress.animateTo(1f, tween(durationMillis = 1750, easing = LinearOutSlowInEasing))
    }

    val p = progress.value
    if (p in 0.01f..0.99f) {
        Canvas(modifier = modifier.fillMaxSize()) {
            val origin = Offset(size.width / 2f, size.height * 0.34f)
            val maxDist = size.minDimension * 0.78f
            val alpha = (1f - (p - 0.58f).coerceAtLeast(0f) / 0.42f).coerceIn(0f, 1f)
            pieces.forEach { piece ->
                val dist = maxDist * piece.speed * p
                val gravity = 320f * p * p
                val sway = sin((p * piece.swayFreq).toDouble()).toFloat() * piece.swayAmp * p
                val cx = origin.x + cos(piece.angleRad) * dist + sway
                val cy = origin.y + sin(piece.angleRad) * dist + gravity
                val tinted = piece.color.copy(alpha = alpha)
                rotate(degrees = piece.spinSpeed * p, pivot = Offset(cx, cy)) {
                    when (piece.shape) {
                        ConfettiShape.RIBBON -> {
                            drawRect(
                                color = tinted,
                                topLeft = Offset(cx - piece.size / 2f, cy - piece.size * 0.32f),
                                size = Size(piece.size, piece.size * 0.64f)
                            )
                        }
                        ConfettiShape.CIRCLE -> {
                            drawCircle(
                                color = tinted,
                                radius = piece.size * 0.38f,
                                center = Offset(cx, cy)
                            )
                        }
                        ConfettiShape.STAR -> {
                            val r = piece.size * 0.62f
                            drawLine(tinted, Offset(cx - r, cy), Offset(cx + r, cy), strokeWidth = 3f)
                            drawLine(tinted, Offset(cx, cy - r), Offset(cx, cy + r), strokeWidth = 3f)
                        }
                    }
                }
            }
        }
    }
}
