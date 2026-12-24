package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.EaseInOutSine
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AllInclusive
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.PersonOutline
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.credentials.CredentialManager
import com.example.data.cloud.launchGoogleSignIn
import com.example.data.content.CourseCatalog
import com.example.data.model.PenguinMood
import com.example.ui.components.ArcticAuroraGlow
import com.example.ui.components.PengoButton
import com.example.ui.components.PenguinArtwork
import com.example.ui.components.SnowParticles
import com.example.ui.theme.PengoBg
import com.example.ui.theme.PengoBlue
import com.example.ui.theme.PengoBlueLip
import com.example.ui.theme.PengoBorder
import com.example.ui.theme.PengoGreen
import com.example.ui.theme.PengoGreenLip
import com.example.ui.theme.PengoPink
import com.example.ui.theme.PengoRed
import com.example.ui.theme.PengoSurface
import com.example.ui.theme.PengoTextPrimary
import com.example.ui.theme.PengoTextSecondary
import com.example.ui.theme.PengoWaveBg
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.delay

@Composable
fun AuthScreen(
    onGoogleAuthSuccess: (FirebaseUser) -> Unit,
    onContinueAsGuest: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    var isSignUpMode by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    // Staggered entrance animation flags
    var showHero by remember { mutableStateOf(false) }
    var showButtons by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        showHero = true
        delay(140L)
        showButtons = true
    }

    val ringInf = rememberInfiniteTransition(label = "auth_ring")
    val glowAlpha by ringInf.animateFloat(
        initialValue = 0.35f,
        targetValue = 0.85f,
        animationSpec = infiniteRepeatable(tween(1800, easing = EaseInOutSine), RepeatMode.Reverse),
        label = "glow_alpha"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PengoBg)
            .navigationBarsPadding()
    ) {
        ArcticAuroraGlow()
        SnowParticles(enabled = true)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 24.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.weight(0.7f))

            AnimatedVisibility(
                visible = showHero,
                enter = fadeIn(tween(450)) + slideInVertically(
                    spring(dampingRatio = 0.65f, stiffness = Spring.StiffnessMediumLow)
                ) { -it / 4 }
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    // Speech Bubble
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(22.dp))
                            .background(PengoSurface)
                            .border(2.dp, PengoBlue.copy(alpha = 0.72f), RoundedCornerShape(22.dp))
                            .padding(horizontal = 20.dp, vertical = 14.dp)
                    ) {
                        Text(
                            text = if (isSignUpMode) {
                                "Create your free Pengo account\n& save progress in the cloud!"
                            } else {
                                "Hi! I'm Pengo!\nSign in or jump right in as a guest."
                            },
                            color = PengoTextPrimary,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = TextAlign.Center,
                            lineHeight = 20.sp
                        )
                    }

                    Spacer(Modifier.height(22.dp))

                    // Hero Mascot with breathing blue glow ring
                    Box(
                        modifier = Modifier
                            .size(192.dp)
                            .clip(RoundedCornerShape(52.dp))
                            .background(PengoWaveBg)
                            .border(3.5.dp, PengoBlue.copy(alpha = glowAlpha), RoundedCornerShape(52.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        PenguinArtwork(mood = PenguinMood.WAVE, size = 182.dp)
                    }

                    Spacer(Modifier.height(18.dp))

                    Text(
                        "Pengo",
                        style = MaterialTheme.typography.displayLarge.copy(fontSize = 44.sp),
                        color = PengoGreen
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        "${CourseCatalog.allCourses.size} courses • Unlimited & free • Offline ready",
                        style = MaterialTheme.typography.bodyMedium,
                        color = PengoTextSecondary,
                        textAlign = TextAlign.Center
                    )
                    Spacer(Modifier.height(16.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        AuthChip(Icons.Rounded.School, "${CourseCatalog.allCourses.size} Courses", PengoBlue)
                        AuthChip(Icons.Rounded.AllInclusive, "Unlimited", PengoPink)
                        AuthChip(Icons.Rounded.CloudDone, "Cloud / Offline", PengoGreen)
                    }
                }
            }

            Spacer(Modifier.weight(0.9f))

            AnimatedVisibility(
                visible = showButtons,
                enter = fadeIn(tween(420)) + slideInVertically(
                    spring(dampingRatio = 0.68f, stiffness = Spring.StiffnessMediumLow)
                ) { it / 3 }
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Sign In / Sign Up segmented toggle
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(PengoSurface)
                            .border(2.dp, PengoBorder, RoundedCornerShape(14.dp))
                            .padding(4.dp),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        ModeTab(
                            label = "SIGN IN",
                            selected = !isSignUpMode,
                            modifier = Modifier.weight(1f).testTag("auth_tab_signin"),
                            onClick = { isSignUpMode = false; errorMessage = null }
                        )
                        ModeTab(
                            label = "SIGN UP",
                            selected = isSignUpMode,
                            modifier = Modifier.weight(1f).testTag("auth_tab_signup"),
                            onClick = { isSignUpMode = true; errorMessage = null }
                        )
                    }

                    // Friendly error feedback
                    if (errorMessage != null) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(PengoRed.copy(alpha = 0.14f))
                                .border(1.5.dp, PengoRed.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.ErrorOutline, contentDescription = null, tint = PengoRed, modifier = Modifier.size(18.dp))
                            Text(errorMessage.orEmpty(), color = PengoTextPrimary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }

                    // Primary Google Sign-In / Sign-Up Button
                    PengoButton(
                        text = if (isLoading) {
                            if (isSignUpMode) "CREATING ACCOUNT..." else "SIGNING IN..."
                        } else {
                            if (isSignUpMode) "SIGN UP WITH GOOGLE" else "SIGN IN WITH GOOGLE"
                        },
                        onClick = {
                            if (isLoading) return@PengoButton
                            errorMessage = null
                            isLoading = true
                            launchGoogleSignIn(
                                context = context,
                                credentialManager = credentialManager,
                                scope = scope,
                                onAuthSuccess = { user ->
                                    isLoading = false
                                    onGoogleAuthSuccess(user)
                                },
                                onAuthError = { msg ->
                                    isLoading = false
                                    errorMessage = msg
                                },
                                onAuthCancelled = {
                                    isLoading = false
                                }
                            )
                        },
                        enabled = !isLoading,
                        shimmer = !isLoading,
                        containerColor = PengoBlue,
                        lipColor = PengoBlueLip,
                        contentColor = Color.White,
                        tag = "google_auth_button",
                        modifier = Modifier.fillMaxWidth(),
                        leadingContent = {
                            if (isLoading) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(20.dp),
                                    color = Color.White,
                                    strokeWidth = 2.5.dp
                                )
                            } else {
                                GoogleBadgeIcon()
                            }
                        }
                    )

                    // Guest Offline Option (Zero Firebase anonymous auth — strictly local Room!)
                    PengoButton(
                        text = "CONTINUE AS GUEST (OFFLINE)",
                        onClick = {
                            errorMessage = null
                            onContinueAsGuest()
                        },
                        enabled = !isLoading,
                        containerColor = PengoSurface,
                        lipColor = PengoBorder,
                        borderColor = PengoBorder,
                        contentColor = PengoTextPrimary,
                        tag = "guest_continue_button",
                        modifier = Modifier.fillMaxWidth(),
                        leadingContent = {
                            Icon(Icons.Rounded.PersonOutline, contentDescription = null, tint = PengoGreen, modifier = Modifier.size(22.dp))
                        }
                    )

                    Text(
                        text = "Guest progress saves locally offline. You can link Google anytime in Profile.",
                        color = PengoTextSecondary,
                        fontSize = 12.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                    Text(
                        text = "v${com.example.BuildConfig.VERSION_NAME}",
                        color = PengoTextSecondary.copy(alpha = 0.55f),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Center
                    )
                }
            }
            Spacer(Modifier.height(6.dp))
        }
    }
}

@Composable
private fun ModeTab(
    label: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .height(44.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(if (selected) PengoBlue.copy(alpha = 0.22f) else Color.Transparent)
            .border(
                width = if (selected) 1.5.dp else 0.dp,
                color = if (selected) PengoBlue else Color.Transparent,
                shape = RoundedCornerShape(10.dp)
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            color = if (selected) PengoBlue else PengoTextSecondary,
            fontSize = 13.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 0.8.sp
        )
    }
}

@Composable
private fun AuthChip(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    color: Color
) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(color.copy(alpha = 0.14f))
            .border(1.5.dp, color.copy(alpha = 0.45f), RoundedCornerShape(12.dp))
            .padding(horizontal = 9.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(14.dp))
        Text(label, color = color, fontSize = 11.sp, fontWeight = FontWeight.ExtraBold)
    }
}

/**
 * Crisp Google "G" emblem drawn in Compose Canvas inside a clean white circle.
 */
@Composable
private fun GoogleBadgeIcon() {
    Box(
        modifier = Modifier
            .size(24.dp)
            .clip(CircleShape)
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(16.dp)) {
            val w = size.width
            val h = size.height
            val stroke = Stroke(width = w * 0.22f, cap = StrokeCap.Butt)
            val pad = w * 0.11f
            val sz = Size(w - pad * 2, h - pad * 2)
            val tl = Offset(pad, pad)
            drawArc(Color(0xFFEA4335), startAngle = -140f, sweepAngle = 95f, useCenter = false, topLeft = tl, size = sz, style = stroke)
            drawArc(Color(0xFFFBBC05), startAngle = 140f, sweepAngle = 80f, useCenter = false, topLeft = tl, size = sz, style = stroke)
            drawArc(Color(0xFF34A853), startAngle = 45f, sweepAngle = 95f, useCenter = false, topLeft = tl, size = sz, style = stroke)
            drawArc(Color(0xFF4285F4), startAngle = -45f, sweepAngle = 90f, useCenter = false, topLeft = tl, size = sz, style = stroke)
            val bar = Path().apply {
                moveTo(w * 0.50f, h * 0.44f)
                lineTo(w * 0.90f, h * 0.44f)
                lineTo(w * 0.90f, h * 0.60f)
                lineTo(w * 0.50f, h * 0.60f)
                close()
            }
            drawPath(bar, Color(0xFF4285F4))
        }
    }
}
