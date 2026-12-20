package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import com.example.ui.theme.PengoSnow
import kotlin.math.sin
import kotlin.random.Random

private data class SnowflakeSpec(
    val xFrac: Float,
    val yOffset: Float,
    val radius: Float,
    val speed: Float,
    val drift: Float,
    val isStar: Boolean,
    val alpha: Float
)

@Composable
fun SnowParticles(
    enabled: Boolean,
    modifier: Modifier = Modifier
) {
    if (!enabled) return
    val flakes = remember {
        val rng = Random(42)
        List(32) {
            SnowflakeSpec(
                xFrac = rng.nextFloat(),
                yOffset = rng.nextFloat(),
                radius = if (it % 4 == 0) rng.nextFloat() * 3.5f + 5f else rng.nextFloat() * 3f + 2.5f,
                speed = rng.nextFloat() * 0.45f + 0.35f,
                drift = rng.nextFloat() * 16f + 6f,
                isStar = (it % 4 == 0),
                alpha = rng.nextFloat() * 0.38f + 0.32f
            )
        }
    }
    val transition = rememberInfiniteTransition(label = "snowfall")
    val time by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 16000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "snow_time"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        flakes.forEachIndexed { idx, flake ->
            val progress = (flake.yOffset + time * flake.speed) % 1f
            val y = progress * h
            val x = flake.xFrac * w + sin((progress * 6.28f + idx).toDouble()).toFloat() * flake.drift
            val color = PengoSnow.copy(alpha = flake.alpha)
            if (flake.isStar) {
                val r = flake.radius
                drawLine(color, Offset(x - r, y), Offset(x + r, y), strokeWidth = 2.4f, cap = StrokeCap.Round)
                drawLine(color, Offset(x, y - r), Offset(x, y + r), strokeWidth = 2.4f, cap = StrokeCap.Round)
                val d = r * 0.7f
                drawLine(color, Offset(x - d, y - d), Offset(x + d, y + d), strokeWidth = 2.0f, cap = StrokeCap.Round)
                drawLine(color, Offset(x - d, y + d), Offset(x + d, y - d), strokeWidth = 2.0f, cap = StrokeCap.Round)
            } else {
                drawCircle(color = color, radius = flake.radius, center = Offset(x, y))
            }
        }
    }
}
