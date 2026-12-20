package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Biotech
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.Castle
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.PengoBlue
import com.example.ui.theme.PengoEmerald
import com.example.ui.theme.PengoGold
import com.example.ui.theme.PengoGreen
import com.example.ui.theme.PengoOrange
import com.example.ui.theme.PengoPink
import com.example.ui.theme.PengoQuestPurple

@Composable
fun CourseFlagBadge(
    flagCode: String,
    modifier: Modifier = Modifier,
    width: Dp = 36.dp,
    height: Dp = 28.dp,
    borderColor: Color = Color.White.copy(alpha = 0.25f)
) {
    val shape = RoundedCornerShape(8.dp)
    val bg = when (flagCode) {
        "MATH" -> PengoBlue
        "MUSIC" -> PengoQuestPurple
        "CHESS" -> PengoEmerald
        "CODE" -> Color(0xFF0E74B8)
        "AI" -> Color(0xFFD93025)
        "WEB" -> Color(0xFFD97706)
        "SEC" -> Color(0xFF059669)
        "CLI" -> Color(0xFF7C3AED)
        "GEO" -> PengoEmerald
        "SPACE" -> Color(0xFF6A3CC7)
        "BIO" -> PengoGreen
        "HIST" -> Color(0xFFB38600)
        "LOGIC" -> Color(0xFFD958AA)
        "EO" -> PengoGreen
        "LA" -> PengoOrange
        "KZ" -> Color(0xFF00AFCA)
        "UZ" -> Color(0xFF1EB53A)
        "GE" -> Color(0xFFE53935)
        "AM" -> Color(0xFFF2A800)
        "NP" -> Color(0xFFDC143C)
        "LK" -> Color(0xFF8D153A)
        "KH" -> Color(0xFF032EA1)
        "ET" -> Color(0xFF078930)
        "NG" -> Color(0xFF008751)
        "ZA" -> Color(0xFF007749)
        "RS" -> Color(0xFFC6363C)
        "HR" -> Color(0xFFD32F2F)
        "SK" -> Color(0xFF0B4EA2)
        "EE" -> Color(0xFF0072CE)
        "MT" -> Color(0xFFCF142B)
        else -> Color.White
    }

    Box(
        modifier = modifier
            .width(width)
            .height(height)
            .clip(shape)
            .background(bg)
            .border(1.5.dp, borderColor, shape),
        contentAlignment = Alignment.Center
    ) {
        when (flagCode) {
            "MATH" -> Icon(Icons.Rounded.Calculate, contentDescription = "Math", tint = Color.White, modifier = Modifier.height(height * 0.72f))
            "MUSIC" -> Icon(Icons.Rounded.MusicNote, contentDescription = "Music", tint = Color.White, modifier = Modifier.height(height * 0.72f))
            "CHESS" -> Icon(Icons.Rounded.Castle, contentDescription = "Chess", tint = Color.White, modifier = Modifier.height(height * 0.72f))
            "CODE" -> Icon(Icons.Rounded.Code, contentDescription = "Coding", tint = Color.White, modifier = Modifier.height(height * 0.72f))
            "AI" -> Text("AI", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
            "WEB" -> Text("<>", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
            "SEC" -> Text("🛡", color = Color.White, fontSize = 12.sp)
            "CLI" -> Text(">_", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
            "GEO" -> Icon(Icons.Rounded.Public, contentDescription = "Geography", tint = Color.White, modifier = Modifier.height(height * 0.72f))
            "SPACE" -> Icon(Icons.Rounded.RocketLaunch, contentDescription = "Astronomy", tint = Color.White, modifier = Modifier.height(height * 0.72f))
            "BIO" -> Icon(Icons.Rounded.Biotech, contentDescription = "Biology", tint = Color.White, modifier = Modifier.height(height * 0.72f))
            "HIST" -> Icon(Icons.Rounded.HistoryEdu, contentDescription = "History", tint = Color.White, modifier = Modifier.height(height * 0.72f))
            "LOGIC" -> Icon(Icons.Rounded.Psychology, contentDescription = "Logic", tint = Color.White, modifier = Modifier.height(height * 0.72f))
            "KZ", "UZ", "GE", "AM", "NP", "LK", "KH", "ET", "NG", "ZA", "RS", "HR", "SK", "EE", "MT" ->
                Text(flagCode, color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold)
            "JP" -> Canvas(Modifier.matchParentSize()) {
                drawRect(Color(0xFFFDFDFD))
                drawCircle(Color(0xFFE63946), radius = size.minDimension * 0.28f, center = center)
            }
            "BD" -> Canvas(Modifier.matchParentSize()) {
                drawRect(Color(0xFF006A4E))
                drawCircle(Color(0xFFF42A41), radius = size.minDimension * 0.27f, center = Offset(size.width * 0.45f, size.height * 0.5f))
            }
            "ES" -> hStripes(Color(0xFFC60B1E), Color(0xFFFFC400), Color(0xFFC60B1E))
            "DE" -> hStripes(Color(0xFF1A1A1A), Color(0xFFDD0000), Color(0xFFFFCE00))
            "NL" -> hStripes(Color(0xFFAE1C28), Color.White, Color(0xFF21468B))
            "RU" -> hStripes(Color.White, Color(0xFF0039A6), Color(0xFFD52B1E))
            "HU" -> hStripes(Color(0xFFCD2A3E), Color.White, Color(0xFF436F4D))
            "IN" -> Canvas(Modifier.matchParentSize()) {
                val h = size.height / 3f
                drawRect(Color(0xFFFF9933), Offset.Zero, Size(size.width, h))
                drawRect(Color.White, Offset(0f, h), Size(size.width, h))
                drawRect(Color(0xFF138808), Offset(0f, h * 2), Size(size.width, h))
                drawCircle(Color(0xFF000080), radius = h * 0.35f, center = center)
            }
            "IR" -> hStripes(Color(0xFF239F40), Color.White, Color(0xFFDA0000))
            "FR" -> vStripes(Color(0xFF0055A4), Color.White, Color(0xFFEF4135))
            "IT" -> vStripes(Color(0xFF009246), Color.White, Color(0xFFCE2B37))
            "IE" -> vStripes(Color(0xFF169B62), Color.White, Color(0xFFFF883E))
            "RO" -> vStripes(Color(0xFF002B7F), Color(0xFFFCD116), Color(0xFFCE1126))
            "UA" -> h2Stripes(Color(0xFF0057B7), Color(0xFFFFD700))
            "PL" -> h2Stripes(Color.White, Color(0xFFDC143C))
            "ID" -> h2Stripes(Color(0xFFCE1126), Color.White)
            "CZ" -> Canvas(Modifier.matchParentSize()) {
                drawRect(Color.White, Offset.Zero, Size(size.width, size.height / 2f))
                drawRect(Color(0xFFD7141A), Offset(0f, size.height / 2f), Size(size.width, size.height / 2f))
                val p = androidx.compose.ui.graphics.Path().apply {
                    moveTo(0f, 0f); lineTo(size.width * 0.48f, size.height / 2f); lineTo(0f, size.height); close()
                }
                drawPath(p, Color(0xFF11457E))
            }
            "PH" -> Canvas(Modifier.matchParentSize()) {
                drawRect(Color(0xFF0038A8), Offset.Zero, Size(size.width, size.height / 2f))
                drawRect(Color(0xFFCE1126), Offset(0f, size.height / 2f), Size(size.width, size.height / 2f))
                val p = androidx.compose.ui.graphics.Path().apply {
                    moveTo(0f, 0f); lineTo(size.width * 0.45f, size.height / 2f); lineTo(0f, size.height); close()
                }
                drawPath(p, Color.White)
                drawCircle(Color(0xFFFCD116), radius = size.minDimension * 0.14f, center = Offset(size.width * 0.16f, size.height / 2f))
            }
            "SE" -> nordicCross(Color(0xFF006AA7), Color(0xFFFECC00))
            "NO" -> nordicCross(Color(0xFFBA0C2F), Color.White, Color(0xFF00205B))
            "DK" -> nordicCross(Color(0xFFC60C30), Color.White)
            "FI" -> nordicCross(Color.White, Color(0xFF003580))
            "IS" -> nordicCross(Color(0xFF02529C), Color.White, Color(0xFFDC1E35))
            "GR" -> Canvas(Modifier.matchParentSize()) {
                drawRect(Color(0xFF0D5EAF))
                val stripe = size.height / 5f
                drawRect(Color.White, Offset(0f, stripe), Size(size.width, stripe))
                drawRect(Color.White, Offset(0f, stripe * 3), Size(size.width, stripe))
                drawRect(Color(0xFF0D5EAF), Offset.Zero, Size(size.width * 0.42f, stripe * 3))
                drawRect(Color.White, Offset(size.width * 0.17f, 0f), Size(size.width * 0.08f, stripe * 3))
                drawRect(Color.White, Offset(0f, stripe * 1.15f), Size(size.width * 0.42f, stripe * 0.7f))
            }
            "BR" -> Canvas(Modifier.matchParentSize()) {
                drawRect(Color(0xFF009B3A))
                val d = androidx.compose.ui.graphics.Path().apply {
                    moveTo(size.width / 2f, size.height * 0.12f)
                    lineTo(size.width * 0.88f, size.height / 2f)
                    lineTo(size.width / 2f, size.height * 0.88f)
                    lineTo(size.width * 0.12f, size.height / 2f)
                    close()
                }
                drawPath(d, Color(0xFFFEDF00))
                drawCircle(Color(0xFF002776), radius = size.minDimension * 0.2f, center = center)
            }
            "CN", "HK", "VN", "TR" -> Canvas(Modifier.matchParentSize()) {
                drawRect(Color(0xFFDE2910))
                drawCircle(if (flagCode == "TR" || flagCode == "HK") Color.White else Color(0xFFFFDE00), radius = size.minDimension * 0.22f, center = Offset(size.width * 0.38f, size.height * 0.5f))
                if (flagCode == "TR") {
                    drawCircle(Color(0xFFDE2910), radius = size.minDimension * 0.17f, center = Offset(size.width * 0.44f, size.height * 0.5f))
                }
            }
            "SA", "PK" -> Canvas(Modifier.matchParentSize()) {
                drawRect(Color(0xFF006C35))
                if (flagCode == "PK") drawRect(Color.White, Offset.Zero, Size(size.width * 0.25f, size.height))
                drawCircle(Color.White, radius = size.minDimension * 0.20f, center = Offset(size.width * 0.58f, size.height * 0.5f))
                drawCircle(Color(0xFF006C35), radius = size.minDimension * 0.15f, center = Offset(size.width * 0.63f, size.height * 0.46f))
            }
            "TH" -> Canvas(Modifier.matchParentSize()) {
                val h = size.height / 6f
                drawRect(Color(0xFFA51931), Offset(0f, 0f), Size(size.width, size.height))
                drawRect(Color.White, Offset(0f, h), Size(size.width, h * 4))
                drawRect(Color(0xFF2D2A4A), Offset(0f, h * 2), Size(size.width, h * 2))
            }
            "MY", "US" -> Canvas(Modifier.matchParentSize()) {
                drawRect(Color.White)
                val stripe = size.height / 7f
                for (i in 0..6 step 2) drawRect(Color(0xFFB22234), Offset(0f, i * stripe), Size(size.width, stripe))
                drawRect(Color(0xFF00205B), Offset.Zero, Size(size.width * 0.45f, size.height * 0.56f))
            }
            "IL" -> Canvas(Modifier.matchParentSize()) {
                drawRect(Color.White)
                val h = size.height
                drawRect(Color(0xFF0038B8), Offset(0f, h * 0.14f), Size(size.width, h * 0.14f))
                drawRect(Color(0xFF0038B8), Offset(0f, h * 0.72f), Size(size.width, h * 0.14f))
                drawCircle(Color(0xFF0038B8), radius = h * 0.16f, center = center)
            }
            "KR" -> Canvas(Modifier.matchParentSize()) {
                drawRect(Color.White)
                drawCircle(Color(0xFFCD2E3A), radius = size.minDimension * 0.25f, center = center)
                drawArc(
                    Color(0xFF0047A0), startAngle = 0f, sweepAngle = 180f, useCenter = true,
                    topLeft = Offset(center.x - size.minDimension * 0.25f, center.y - size.minDimension * 0.25f),
                    size = Size(size.minDimension * 0.5f, size.minDimension * 0.5f)
                )
            }
            "KE" -> hStripes(Color(0xFF1A1A1A), Color(0xFFBB0000), Color(0xFF006600))
            "GB" -> Canvas(Modifier.matchParentSize()) {
                drawRect(Color(0xFF012169))
                drawRect(Color.White, Offset(size.width * 0.38f, 0f), Size(size.width * 0.24f, size.height))
                drawRect(Color.White, Offset(0f, size.height * 0.32f), Size(size.width, size.height * 0.36f))
                drawRect(Color(0xFFC8102E), Offset(size.width * 0.43f, 0f), Size(size.width * 0.14f, size.height))
                drawRect(Color(0xFFC8102E), Offset(0f, size.height * 0.40f), Size(size.width, size.height * 0.20f))
            }
            "EO" -> Text("EO", color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
            "LA" -> Text("SPQR", color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.ExtraBold)
            else -> Text(flagCode.take(2), color = PengoBlue, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold)
        }
    }
}

@Composable
private fun hStripes(c1: Color, c2: Color, c3: Color) {
    Canvas(Modifier.fillMaxSize()) {
        val h = size.height / 3f
        drawRect(c1, Offset.Zero, Size(size.width, h))
        drawRect(c2, Offset(0f, h), Size(size.width, h))
        drawRect(c3, Offset(0f, h * 2), Size(size.width, h))
    }
}

@Composable
private fun h2Stripes(c1: Color, c2: Color) {
    Canvas(Modifier.fillMaxSize()) {
        val h = size.height / 2f
        drawRect(c1, Offset.Zero, Size(size.width, h))
        drawRect(c2, Offset(0f, h), Size(size.width, h))
    }
}

@Composable
private fun vStripes(c1: Color, c2: Color, c3: Color) {
    Canvas(Modifier.fillMaxSize()) {
        val w = size.width / 3f
        drawRect(c1, Offset.Zero, Size(w, size.height))
        drawRect(c2, Offset(w, 0f), Size(w, size.height))
        drawRect(c3, Offset(w * 2, 0f), Size(w, size.height))
    }
}

@Composable
private fun nordicCross(bg: Color, cross: Color, innerCross: Color? = null) {
    Canvas(Modifier.fillMaxSize()) {
        drawRect(bg)
        val cx = size.width * 0.34f
        val cy = size.height / 2f
        val t = size.height * 0.24f
        drawRect(cross, Offset(cx - t / 2f, 0f), Size(t, size.height))
        drawRect(cross, Offset(0f, cy - t / 2f), Size(size.width, t))
        if (innerCross != null) {
            val it = size.height * 0.12f
            drawRect(innerCross, Offset(cx - it / 2f, 0f), Size(it, size.height))
            drawRect(innerCross, Offset(0f, cy - it / 2f), Size(size.width, it))
        }
    }
}
