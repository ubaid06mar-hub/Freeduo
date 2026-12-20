package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AllInclusive
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Logout
import androidx.compose.material.icons.rounded.PersonOutline
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material.icons.rounded.Sync
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.credentials.CredentialManager
import com.example.data.cloud.launchGoogleSignIn
import com.example.ui.viewmodel.CloudSyncStatus
import com.google.firebase.auth.FirebaseUser
import androidx.compose.runtime.rememberCoroutineScope
import com.example.data.content.CourseCatalog
import com.example.data.db.EnrolledCourseEntity
import com.example.data.db.UserProfileEntity
import com.example.data.model.CosmeticItem
import com.example.data.model.PenguinMood
import com.example.ui.components.AnimatedPenguinCanvas
import com.example.ui.components.CourseFlagBadge
import com.example.ui.components.PengoButton
import com.example.ui.components.PengoCard
import com.example.ui.components.PenguinArtwork
import com.example.ui.theme.PengoBg
import com.example.ui.theme.PengoBlue
import com.example.ui.theme.PengoBlueLip
import com.example.ui.theme.PengoBorder
import com.example.ui.theme.PengoCoolBg
import com.example.ui.theme.PengoGold
import com.example.ui.theme.PengoGreen
import com.example.ui.theme.PengoOrange
import com.example.ui.theme.PengoPink
import com.example.ui.theme.PengoQuestPurple
import com.example.ui.theme.PengoSurface
import com.example.ui.theme.PengoTextPrimary
import com.example.ui.theme.PengoTextSecondary
import com.example.ui.theme.PengoWaveBg
import java.util.Locale

@Composable
fun ProfileScreen(
    profile: UserProfileEntity,
    enrolledCourses: List<EnrolledCourseEntity>,
    onOpenShop: () -> Unit,
    onOpenCharacters: () -> Unit,
    onSaveIdentity: (String, String, String) -> Unit,
    onUpdateSettings: (Boolean, Boolean, Boolean) -> Unit,
    onReplayWelcome: () -> Unit = {},
    signedInEmail: String? = null,
    syncStatus: CloudSyncStatus = CloudSyncStatus.GuestLocalOnly,
    onGoogleAuthSuccess: (FirebaseUser) -> Unit = {},
    onSyncNow: () -> Unit = {},
    onSignOut: () -> Unit = {},
    onAuthError: (String) -> Unit = {}
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }
    var isLinkingGoogle by remember { mutableStateOf(false) }
    var showEditDialog by remember { mutableStateOf(false) }
    var showSettingsDialog by remember { mutableStateOf(false) }
    val avatarColor = parseHexColor(profile.avatarColorHex, PengoBlue)
    val activeCourse = CourseCatalog.byId(profile.activeCourseId)
    val activeScore = enrolledCourses.firstOrNull { it.courseId == profile.activeCourseId }?.score ?: 1.0

    if (showEditDialog) {
        var nameInput by remember { mutableStateOf(profile.displayName) }
        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            containerColor = PengoSurface,
            title = { Text("Edit Pengo Profile", color = PengoTextPrimary, fontWeight = FontWeight.ExtraBold) },
            text = {
                OutlinedTextField(
                    value = nameInput,
                    onValueChange = { nameInput = it },
                    label = { Text("Display Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    onSaveIdentity(nameInput, profile.avatarColorHex, profile.avatarHat)
                    showEditDialog = false
                }) {
                    Text("SAVE", color = PengoBlue, fontWeight = FontWeight.ExtraBold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = false }) {
                    Text("CANCEL", color = PengoTextSecondary)
                }
            }
        )
    }

    if (showSettingsDialog) {
        AlertDialog(
            onDismissRequest = { showSettingsDialog = false },
            containerColor = PengoSurface,
            title = { Text("App Settings", color = PengoTextPrimary, fontWeight = FontWeight.ExtraBold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    SettingsToggleRow("Sound Effects & Audio", profile.soundEnabled) {
                        onUpdateSettings(it, profile.hapticsEnabled, profile.snowfallEnabled)
                    }
                    SettingsToggleRow("Tactile Haptics", profile.hapticsEnabled) {
                        onUpdateSettings(profile.soundEnabled, it, profile.snowfallEnabled)
                    }
                    SettingsToggleRow("Winter Snowfall Effect", profile.snowfallEnabled) {
                        onUpdateSettings(profile.soundEnabled, profile.hapticsEnabled, it)
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showSettingsDialog = false }) {
                    Text("DONE", color = PengoBlue, fontWeight = FontWeight.ExtraBold)
                }
            }
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(PengoBg),
        contentPadding = PaddingValues(bottom = 32.dp)
    ) {
        // Avatar Header (matches Screenshots 15 & 19!)
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(PengoCoolBg)
                    .statusBarsPadding()
                    .padding(horizontal = 16.dp, vertical = 12.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.TopCenter),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Spacer(Modifier.size(48.dp))
                    Text(profile.displayName, style = MaterialTheme.typography.titleLarge, color = PengoTextPrimary)
                    IconButton(onClick = { showSettingsDialog = true }, modifier = Modifier.testTag("profile_settings_button")) {
                        Icon(Icons.Rounded.Settings, contentDescription = "Settings", tint = PengoTextSecondary, modifier = Modifier.size(26.dp))
                    }
                }
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 42.dp, bottom = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(118.dp)
                            .clip(CircleShape)
                            .background(avatarColor.copy(alpha = 0.25f))
                            .border(3.dp, avatarColor, CircleShape)
                            .clickable { onOpenShop() },
                        contentAlignment = Alignment.Center
                    ) {
                        AnimatedPenguinCanvas(
                            size = 96.dp,
                            mood = PenguinMood.HAPPY,
                            hat = profile.avatarHat,
                            accentRingColor = avatarColor
                        )
                    }
                }
            }
        }

        // Identity + Courses + Actions
        item {
            Column(modifier = Modifier.padding(18.dp)) {
                Text("${profile.handle} • JOINED ${profile.joinedYear}", color = PengoTextSecondary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(14.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                    enrolledCourses.take(4).forEach { ec ->
                        val c = CourseCatalog.byId(ec.courseId)
                        CourseFlagBadge(c.flagCode, width = 34.dp, height = 24.dp)
                    }
                    Text("${enrolledCourses.size} Courses • All Offline", color = PengoGreen, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold)
                }
                Spacer(Modifier.height(16.dp))

                // Matches Screenshot 15 "Finish your profile!" card
                PengoCard(containerColor = PengoWaveBg, borderColor = PengoBorder) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Customize Pengo!", style = MaterialTheme.typography.titleLarge, color = PengoTextPrimary)
                                Spacer(Modifier.height(4.dp))
                                Text("ALL HATS & COLORS FREE", color = PengoPink, fontSize = 12.sp, fontWeight = FontWeight.ExtraBold)
                            }
                            PenguinArtwork(mood = PenguinMood.WAVE, size = 76.dp, circular = true)
                        }
                        Spacer(Modifier.height(12.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            PengoButton(
                                text = "EDIT NAME",
                                onClick = { showEditDialog = true },
                                containerColor = PengoSurface,
                                lipColor = PengoBorder,
                                borderColor = PengoBorder,
                                contentColor = PengoTextPrimary,
                                modifier = Modifier.weight(1f),
                                leadingContent = { Icon(Icons.Rounded.Edit, contentDescription = null, tint = PengoBlue, modifier = Modifier.size(18.dp)) }
                            )
                            PengoButton(
                                text = "FREE SHOP",
                                onClick = onOpenShop,
                                containerColor = PengoBlue,
                                lipColor = PengoBlueLip,
                                tag = "profile_shop_button",
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }

                Spacer(Modifier.height(14.dp))
                // Account & Cloud Sync Status Card (Google Account OR Guest Upgrade!)
                PengoCard(
                    containerColor = PengoSurface,
                    borderColor = if (signedInEmail != null) PengoGreen else PengoBlue
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(42.dp)
                                    .clip(CircleShape)
                                    .background(if (signedInEmail != null) PengoGreen.copy(alpha = 0.2f) else PengoBlue.copy(alpha = 0.2f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (signedInEmail != null) Icons.Rounded.CloudDone else Icons.Rounded.PersonOutline,
                                    contentDescription = null,
                                    tint = if (signedInEmail != null) PengoGreen else PengoBlue,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (signedInEmail != null) "Google Account Connected" else "Guest Mode (Offline Only)",
                                    color = PengoTextPrimary,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    text = when {
                                        signedInEmail != null && syncStatus is CloudSyncStatus.Synced -> "$signedInEmail • Synced"
                                        signedInEmail != null && syncStatus is CloudSyncStatus.Syncing -> "$signedInEmail • Syncing…"
                                        signedInEmail != null -> "$signedInEmail • Saved offline"
                                        else -> "Link Google to back up your XP & streaks"
                                    },
                                    color = PengoTextSecondary,
                                    fontSize = 12.sp
                                )
                            }
                        }
                        if (signedInEmail != null) {
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                PengoButton(
                                    text = "SYNC NOW",
                                    onClick = onSyncNow,
                                    containerColor = PengoGreen,
                                    lipColor = Color(0xFF46A302),
                                    height = 44.dp,
                                    modifier = Modifier.weight(1f),
                                    leadingContent = { Icon(Icons.Rounded.Sync, contentDescription = null, tint = PengoBg, modifier = Modifier.size(18.dp)) }
                                )
                                PengoButton(
                                    text = "SIGN OUT",
                                    onClick = onSignOut,
                                    containerColor = PengoBg,
                                    lipColor = PengoBorder,
                                    borderColor = PengoBorder,
                                    contentColor = PengoTextPrimary,
                                    height = 44.dp,
                                    tag = "profile_sign_out_button",
                                    modifier = Modifier.weight(1f),
                                    leadingContent = { Icon(Icons.Rounded.Logout, contentDescription = null, tint = PengoTextSecondary, modifier = Modifier.size(18.dp)) }
                                )
                            }
                        } else {
                            PengoButton(
                                text = if (isLinkingGoogle) "CONNECTING..." else "SIGN IN / SIGN UP WITH GOOGLE",
                                onClick = {
                                    if (isLinkingGoogle) return@PengoButton
                                    isLinkingGoogle = true
                                    launchGoogleSignIn(
                                        context = context,
                                        credentialManager = credentialManager,
                                        scope = scope,
                                        onAuthSuccess = { user ->
                                            isLinkingGoogle = false
                                            onGoogleAuthSuccess(user)
                                        },
                                        onAuthError = { msg ->
                                            isLinkingGoogle = false
                                            onAuthError(msg)
                                        },
                                        onAuthCancelled = {
                                            isLinkingGoogle = false
                                        }
                                    )
                                },
                                enabled = !isLinkingGoogle,
                                shimmer = !isLinkingGoogle,
                                containerColor = PengoBlue,
                                lipColor = PengoBlueLip,
                                contentColor = Color.White,
                                height = 46.dp,
                                tag = "profile_google_link_button",
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }
                }

                Spacer(Modifier.height(22.dp))
                Text("OVERVIEW", color = PengoTextSecondary, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp)
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OverviewStatCard("${profile.streakDays} days", "Streak", Icons.Rounded.LocalFireDepartment, PengoOrange, Modifier.weight(1f))
                    OverviewStatCard(String.format(Locale.US, "%.1f", activeScore), activeCourse.name, Icons.Rounded.Bolt, PengoGold, Modifier.weight(1f))
                }
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OverviewStatCard("${profile.totalXp} XP", "Total XP", Icons.Rounded.EmojiEvents, PengoGold, Modifier.weight(1f))
                    OverviewStatCard("Unlimited ∞", "Always Free", Icons.Rounded.AllInclusive, PengoPink, Modifier.weight(1f))
                }

                Spacer(Modifier.height(22.dp))
                HorizontalDivider(color = PengoBorder, thickness = 1.5.dp)
                Spacer(Modifier.height(10.dp))
                // Matches Screenshot 4 More Menu rows!
                QuickMenuRow(Icons.Rounded.Storefront, PengoBlue, "Free Penguin Shop & Outfits", onClick = onOpenShop)
                QuickMenuRow(Icons.Rounded.Translate, PengoGreen, "Characters & Practice Lab", onClick = onOpenCharacters)
                QuickMenuRow(Icons.Rounded.CloudDone, PengoQuestPurple, "Offline Packs (${CourseCatalog.allCourses.size} Courses Ready)", onClick = onReplayWelcome)
                QuickMenuRow(Icons.Rounded.EmojiEvents, PengoGold, "Replay Pengo Greeting", onClick = onReplayWelcome)
            }
        }
    }
}

@Composable
private fun OverviewStatCard(value: String, label: String, icon: ImageVector, color: Color, modifier: Modifier) {
    PengoCard(containerColor = PengoSurface, borderColor = PengoBorder, lipDepth = 2.dp, modifier = modifier) {
        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(26.dp))
            Column {
                Text(value, color = PengoTextPrimary, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold)
                Text(label, color = PengoTextSecondary, fontSize = 12.sp)
            }
        }
    }
}

@Composable
private fun QuickMenuRow(icon: ImageVector, tint: Color, title: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 14.dp, horizontal = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(tint.copy(alpha = 0.18f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.size(22.dp))
        }
        Text(title, color = PengoTextPrimary, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.weight(1f))
    }
}

@Composable
private fun SettingsToggleRow(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, color = PengoTextPrimary, fontSize = 15.sp, fontWeight = FontWeight.Bold)
        Switch(
            checked = checked,
            onCheckedChange = onChange,
            colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = PengoGreen)
        )
    }
}

@Composable
fun ShopScreen(
    profile: UserProfileEntity,
    onEquip: (CosmeticItem) -> Unit,
    onClose: () -> Unit
) {
    BackHandler(onBack = onClose)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PengoBg)
            .navigationBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .height(60.dp)
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onClose) {
                Icon(Icons.Rounded.Close, contentDescription = "Close Shop", tint = PengoTextSecondary, modifier = Modifier.size(28.dp))
            }
            Text("Unlimited Free Shop", style = MaterialTheme.typography.titleLarge, color = PengoTextPrimary, modifier = Modifier.weight(1f))
            Text("💎 ${profile.gems}", color = PengoBlue, fontSize = 15.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.padding(end = 12.dp))
        }
        HorizontalDivider(color = PengoBorder, thickness = 1.5.dp)

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                PengoCard(containerColor = PengoSurface, borderColor = PengoPink) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        AnimatedPenguinCanvas(
                            size = 86.dp,
                            mood = PenguinMood.EXCITED,
                            hat = profile.avatarHat,
                            accentRingColor = parseHexColor(profile.avatarColorHex),
                            celebrating = true
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Zero Paywalls Forever!", style = MaterialTheme.typography.titleLarge, color = PengoPink)
                            Text("Unlimited hearts, offline lessons, and every Penguin outfit is 100% FREE.", style = MaterialTheme.typography.bodyMedium, color = PengoTextSecondary)
                        }
                    }
                }
            }

            items(CourseCatalog.freeCosmetics, key = { it.id }) { item ->
                val isEquipped = (item.kind == "hat" && profile.avatarHat == item.value) ||
                    (item.kind == "color" && profile.avatarColorHex.equals(item.value, ignoreCase = true))
                PengoCard(
                    containerColor = PengoSurface,
                    borderColor = if (isEquipped) PengoGreen else PengoBorder,
                    onClick = { onEquip(item) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        if (item.kind == "color") {
                            Box(Modifier.size(38.dp).clip(CircleShape).background(parseHexColor(item.value)))
                        } else {
                            AnimatedPenguinCanvas(size = 46.dp, mood = PenguinMood.HAPPY, hat = item.value)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(item.name, color = PengoTextPrimary, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold)
                            Text(item.description, color = PengoTextSecondary, fontSize = 13.sp)
                        }
                        if (isEquipped) {
                            Icon(Icons.Rounded.CheckCircle, contentDescription = "Equipped", tint = PengoGreen, modifier = Modifier.size(28.dp))
                        } else {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(PengoGreen.copy(alpha = 0.2f))
                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                            ) {
                                Text("FREE", color = PengoGreen, fontSize = 12.sp, fontWeight = FontWeight.ExtraBold)
                            }
                        }
                    }
                }
            }
        }
    }
}
