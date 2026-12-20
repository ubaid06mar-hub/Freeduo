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

private data class ConfettiPiece(
    val angleRad: Float,
    val speed: Float,
    val color: Color,
    val size: Float,
    val spinSpeed: Float
)

@Composable
fun ConfettiBurst(
    triggerKey: Any?,
    modifier: Modifier = Modifier
) {
    val palette = listOf(PengoGreen, PengoBlue, PengoGold, PengoPink, PengoQuestPurple, PengoRed)
    val pieces = remember(triggerKey) {
        val rng = Random(System.nanoTime())
        List(48) {
            ConfettiPiece(
                angleRad = (rng.nextFloat() * 360f) * (Math.PI / 180.0).toFloat(),
                speed = rng.nextFloat() * 0.65f + 0.25f,
                color = palette[it % palette.size],
                size = rng.nextFloat() * 10f + 8f,
                spinSpeed = rng.nextFloat() * 480f - 240f
            )
        }
    }
    val progress = remember(triggerKey) { Animatable(0f) }

    LaunchedEffect(triggerKey) {
        progress.snapTo(0f)
        progress.animateTo(1f, tween(durationMillis = 1600, easing = LinearOutSlowInEasing))
    }

    val p = progress.value
    if (p in 0.01f..0.99f) {
        Canvas(modifier = modifier.fillMaxSize()) {
            val origin = Offset(size.width / 2f, size.height * 0.34f)
            val maxDist = size.minDimension * 0.72f
            val alpha = (1f - (p - 0.6f).coerceAtLeast(0f) / 0.4f).coerceIn(0f, 1f)
            pieces.forEach { piece ->
                val dist = maxDist * piece.speed * p
                val gravity = 280f * p * p
                val cx = origin.x + cos(piece.angleRad) * dist
                val cy = origin.y + sin(piece.angleRad) * dist + gravity
                rotate(degrees = piece.spinSpeed * p, pivot = Offset(cx, cy)) {
                    drawRect(
                        color = piece.color.copy(alpha = alpha),
                        topLeft = Offset(cx - piece.size / 2f, cy - piece.size * 0.35f),
                        size = Size(piece.size, piece.size * 0.7f)
                    )
                }
            }
        }
    }
}
