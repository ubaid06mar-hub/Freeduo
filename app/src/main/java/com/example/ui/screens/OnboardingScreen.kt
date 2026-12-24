package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AllInclusive
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.content.CourseCatalog
import com.example.data.model.PenguinMood
import com.example.ui.components.ArcticAuroraGlow
import com.example.ui.components.CourseFlagBadge
import com.example.ui.components.GlossyProgressBar
import com.example.ui.components.PengoButton
import com.example.ui.components.PengoCard
import com.example.ui.components.PenguinArtwork
import com.example.ui.components.SnowParticles
import com.example.ui.theme.PengoBg
import com.example.ui.theme.PengoBlue
import com.example.ui.theme.PengoBlueBgTint
import com.example.ui.theme.PengoBlueLip
import com.example.ui.theme.PengoBorder
import com.example.ui.theme.PengoGreen
import com.example.ui.theme.PengoGreenLip
import com.example.ui.theme.PengoPink
import com.example.ui.theme.PengoSurface
import com.example.ui.theme.PengoTextPrimary
import com.example.ui.theme.PengoTextSecondary
import com.example.ui.theme.PengoWaveBg

@Composable
fun OnboardingScreen(
    onFinish: (displayName: String, courseId: String, dailyGoalXp: Int) -> Unit
) {
    var step by remember { mutableIntStateOf(0) }
    var selectedCourseId by remember { mutableStateOf("") }
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("All") }
    var displayName by remember { mutableStateOf("") }
    var dailyGoalXp by remember { mutableIntStateOf(20) }

    val totalCourses = CourseCatalog.allCourses.size

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PengoBg)
            .navigationBarsPadding()
    ) {
        ArcticAuroraGlow()
        SnowParticles(enabled = true)

        Column(modifier = Modifier.fillMaxSize()) {
            // Top progress bar on steps 1 & 2
            if (step > 0) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    IconButton(onClick = { step-- }) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back", tint = PengoTextSecondary)
                    }
                    GlossyProgressBar(
                        progress = if (step == 1) 0.55f else 0.92f,
                        fillColor = PengoGreen,
                        trackColor = PengoBorder,
                        height = 14.dp,
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 16.dp)
                    )
                }
            }

            AnimatedContent(
                targetState = step,
                transitionSpec = {
                    (slideInHorizontally { if (targetState > initialState) it / 2 else -it / 2 } + fadeIn()) togetherWith
                        (slideOutHorizontally { if (targetState > initialState) -it / 2 else it / 2 } + fadeOut())
                },
                label = "onboarding_step",
                modifier = Modifier.weight(1f)
            ) { currentStep ->
                when (currentStep) {
                    0 -> WelcomeGreetingStep(
                        totalCourses = totalCourses,
                        onGetStarted = { step = 1 }
                    )
                    1 -> PickFirstCourseStep(
                        selectedCourseId = selectedCourseId,
                        searchQuery = searchQuery,
                        onSearchChange = { searchQuery = it },
                        selectedFilter = selectedFilter,
                        onFilterChange = { selectedFilter = it },
                        onSelectCourse = { selectedCourseId = it },
                        onContinue = { if (selectedCourseId.isNotEmpty()) step = 2 }
                    )
                    else -> GoalAndNameStep(
                        courseName = CourseCatalog.byId(selectedCourseId).name,
                        displayName = displayName,
                        onNameChange = { displayName = it },
                        dailyGoalXp = dailyGoalXp,
                        onGoalSelect = { dailyGoalXp = it },
                        onStartLearning = {
                            onFinish(
                                displayName.ifBlank { "Penguin" },
                                selectedCourseId.ifBlank { "spanish" },
                                dailyGoalXp
                            )
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun WelcomeGreetingStep(
    totalCourses: Int,
    onGetStarted: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(horizontal = 24.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.weight(1f))

        // Speech Bubble Greeting
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(22.dp))
                .background(PengoSurface)
                .border(2.dp, PengoBlue.copy(alpha = 0.7f), RoundedCornerShape(22.dp))
                .padding(horizontal = 22.dp, vertical = 16.dp)
        ) {
            Text(
                "Hi! I'm Pengo!\nWhat do you want to learn today?",
                style = MaterialTheme.typography.headlineMedium,
                color = PengoTextPrimary,
                textAlign = TextAlign.Center
            )
        }

        Spacer(Modifier.height(24.dp))

        Box(
            modifier = Modifier
                .size(196.dp)
                .clip(RoundedCornerShape(48.dp))
                .background(PengoWaveBg)
                .border(3.dp, PengoBlue, RoundedCornerShape(48.dp)),
            contentAlignment = Alignment.Center
        ) {
            PenguinArtwork(mood = PenguinMood.WAVE, size = 188.dp)
        }

        Spacer(Modifier.height(22.dp))

        Text(
            "Pengo",
            style = MaterialTheme.typography.displayLarge.copy(fontSize = 42.sp),
            color = PengoGreen
        )
        Spacer(Modifier.height(6.dp))
        Text(
            "Fun, bite-sized lessons with no limits.",
            style = MaterialTheme.typography.bodyLarge,
            color = PengoTextSecondary,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(22.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
        ) {
            FeaturePill(Icons.Rounded.School, "$totalCourses Courses", PengoBlue)
            FeaturePill(Icons.Rounded.AllInclusive, "Unlimited", PengoPink)
            FeaturePill(Icons.Rounded.CloudDone, "Offline", PengoGreen)
        }

        Spacer(Modifier.weight(1f))

        PengoButton(
            text = "GET STARTED",
            onClick = onGetStarted,
            shimmer = true,
            containerColor = PengoGreen,
            lipColor = PengoGreenLip,
            tag = "onboarding_get_started",
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun FeaturePill(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, color: Color) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(color.copy(alpha = 0.14f))
            .border(1.5.dp, color.copy(alpha = 0.55f), RoundedCornerShape(12.dp))
            .padding(horizontal = 10.dp, vertical = 7.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(16.dp))
        Text(label, color = color, fontSize = 12.sp, fontWeight = FontWeight.ExtraBold)
    }
}

@Composable
private fun PickFirstCourseStep(
    selectedCourseId: String,
    searchQuery: String,
    onSearchChange: (String) -> Unit,
    selectedFilter: String,
    onFilterChange: (String) -> Unit,
    onSelectCourse: (String) -> Unit,
    onContinue: () -> Unit
) {
    val filters = listOf("All", "Popular", "Subjects", "Asian", "European", "World")
    val filteredGroups = remember(searchQuery, selectedFilter) {
        CourseCatalog.directoryGroups.mapNotNull { group ->
            val matchesFilter = when (selectedFilter) {
                "All" -> true
                "Popular" -> group.title.startsWith("Popular")
                "Subjects" -> group.title.startsWith("Tech") || group.title.startsWith("Subjects")
                "Asian" -> group.title.startsWith("Asian")
                "European" -> group.title.startsWith("European")
                "World" -> group.title.startsWith("World")
                else -> true
            }
            if (!matchesFilter) return@mapNotNull null
            val q = searchQuery.trim().lowercase()
            val items = if (q.isEmpty()) group.items else group.items.filter { it.label.lowercase().contains(q) }
            if (items.isEmpty()) null else group.copy(items = items)
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        // Greeting Mascot Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            PenguinArtwork(mood = PenguinMood.STUDY, size = 76.dp, circular = true)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(16.dp))
                    .background(PengoSurface)
                    .border(2.dp, PengoBorder, RoundedCornerShape(16.dp))
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            ) {
                Text(
                    "Pick from ${CourseCatalog.allCourses.size} free offline courses!",
                    color = PengoTextPrimary,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }

        // Search input
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchChange,
            placeholder = { Text("Search Spanish, Python, Korean, Math…", color = PengoTextSecondary) },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null, tint = PengoBlue) },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = PengoSurface,
                unfocusedContainerColor = PengoSurface,
                focusedBorderColor = PengoBlue,
                unfocusedBorderColor = PengoBorder,
                focusedTextColor = PengoTextPrimary,
                unfocusedTextColor = PengoTextPrimary
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp)
        )

        // Category filter chips
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(filters) { f ->
                val active = f == selectedFilter
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (active) PengoBlueBgTint else PengoSurface)
                        .border(2.dp, if (active) PengoBlue else PengoBorder, RoundedCornerShape(12.dp))
                        .clickable { onFilterChange(f) }
                        .padding(horizontal = 14.dp, vertical = 8.dp)
                ) {
                    Text(
                        if (f == "All") "All (${CourseCatalog.allCourses.size})" else f,
                        color = if (active) PengoBlue else PengoTextSecondary,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }

        // Course List
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            filteredGroups.forEach { group ->
                item(key = "gh_${group.title}") {
                    Text(
                        group.title.uppercase(),
                        color = PengoTextSecondary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 0.8.sp,
                        modifier = Modifier.padding(top = 6.dp, bottom = 2.dp)
                    )
                }
                items(group.items, key = { "${group.title}_${it.mappedCourseId}" }) { item ->
                    val id = item.mappedCourseId ?: return@items
                    val isSelected = selectedCourseId == id
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(16.dp))
                            .background(if (isSelected) PengoBlueBgTint else PengoSurface)
                            .border(2.dp, if (isSelected) PengoBlue else PengoBorder, RoundedCornerShape(16.dp))
                            .clickable { onSelectCourse(id) }
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        CourseFlagBadge(item.flagCode, width = 40.dp, height = 28.dp, borderColor = Color.Transparent)
                        Text(
                            item.label,
                            color = PengoTextPrimary,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.ExtraBold,
                            modifier = Modifier.weight(1f)
                        )
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(PengoGreen.copy(alpha = 0.16f))
                                .padding(horizontal = 7.dp, vertical = 3.dp)
                        ) {
                            Text("OFFLINE", color = PengoGreen, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold)
                        }
                    }
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(PengoBg)
                .border(1.dp, PengoBorder)
                .padding(16.dp)
        ) {
            PengoButton(
                text = if (selectedCourseId.isEmpty()) "PICK A COURSE TO CONTINUE" else "CONTINUE WITH ${CourseCatalog.byId(selectedCourseId).name.uppercase()}",
                onClick = onContinue,
                enabled = selectedCourseId.isNotEmpty(),
                containerColor = PengoBlue,
                lipColor = PengoBlueLip,
                tag = "onboarding_course_continue",
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun GoalAndNameStep(
    courseName: String,
    displayName: String,
    onNameChange: (String) -> Unit,
    dailyGoalXp: Int,
    onGoalSelect: (Int) -> Unit,
    onStartLearning: () -> Unit
) {
    val goals = listOf(
        Triple(10, "Casual", "5 min / day"),
        Triple(20, "Regular", "10 min / day"),
        Triple(35, "Serious", "15 min / day"),
        Triple(50, "Intense", "20 min / day")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            PenguinArtwork(mood = PenguinMood.COOL, size = 84.dp, circular = true)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(16.dp))
                    .background(PengoSurface)
                    .border(2.dp, PengoBorder, RoundedCornerShape(16.dp))
                    .padding(14.dp)
            ) {
                Text(
                    "Awesome choice: $courseName!\nSet your name & daily pace.",
                    color = PengoTextPrimary,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }

        Spacer(Modifier.height(18.dp))
        OutlinedTextField(
            value = displayName,
            onValueChange = onNameChange,
            label = { Text("Your nickname (optional)") },
            placeholder = { Text("Penguin") },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = PengoSurface,
                unfocusedContainerColor = PengoSurface,
                focusedBorderColor = PengoBlue,
                unfocusedBorderColor = PengoBorder,
                focusedTextColor = PengoTextPrimary,
                unfocusedTextColor = PengoTextPrimary
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(18.dp))
        Text(
            "DAILY GOAL",
            color = PengoTextSecondary,
            fontSize = 12.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 1.sp,
            modifier = Modifier.align(Alignment.Start)
        )
        Spacer(Modifier.height(8.dp))

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            goals.forEach { (xp, title, pace) ->
                val selected = dailyGoalXp == xp
                PengoCard(
                    containerColor = if (selected) PengoBlueBgTint else PengoSurface,
                    borderColor = if (selected) PengoBlue else PengoBorder,
                    onClick = { onGoalSelect(xp) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(title, color = if (selected) PengoBlue else PengoTextPrimary, fontSize = 17.sp, fontWeight = FontWeight.ExtraBold)
                        Text(pace, color = PengoTextSecondary, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        Spacer(Modifier.weight(1f))
        PengoButton(
            text = "START LEARNING!",
            onClick = onStartLearning,
            shimmer = true,
            containerColor = PengoGreen,
            lipColor = PengoGreenLip,
            tag = "onboarding_start_learning",
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))
    }
}
