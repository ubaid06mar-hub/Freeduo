package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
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
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.content.CourseCatalog
import com.example.data.model.PenguinMood
import com.example.ui.components.CourseFlagBadge
import com.example.ui.components.PengoButton
import com.example.ui.components.PenguinArtwork
import com.example.ui.theme.PengoBg
import com.example.ui.theme.PengoBlue
import com.example.ui.theme.PengoBlueBgTint
import com.example.ui.theme.PengoBlueLip
import com.example.ui.theme.PengoBorder
import com.example.ui.theme.PengoGreen
import com.example.ui.theme.PengoStudyBg
import com.example.ui.theme.PengoSurface
import com.example.ui.theme.PengoTextPrimary
import com.example.ui.theme.PengoTextSecondary

@Composable
fun CoursePickerScreen(
    activeCourseId: String,
    onSelectCourse: (String) -> Unit,
    onClose: () -> Unit
) {
    BackHandler(onBack = onClose)

    var selectedCourseId by remember { mutableStateOf(activeCourseId) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("All") }
    val filters = listOf("All", "Popular", "Subjects", "Asian", "European", "World")

    val expandedGroups = remember {
        mutableStateMapOf<String, Boolean>().apply {
            CourseCatalog.directoryGroups.forEach { put(it.title, true) }
        }
    }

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

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PengoStudyBg)
            .navigationBarsPadding()
    ) {
        // Top Close Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .height(54.dp)
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onClose,
                modifier = Modifier.testTag("course_picker_close")
            ) {
                Icon(Icons.Rounded.Close, contentDescription = "Close", tint = PengoTextSecondary, modifier = Modifier.size(28.dp))
            }
            Text(
                "${CourseCatalog.allCourses.size} Free Offline Courses",
                style = MaterialTheme.typography.titleMedium,
                color = PengoTextSecondary,
                modifier = Modifier.padding(start = 4.dp)
            )
        }

        // Penguin with notebook & speech bubble
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            PenguinArtwork(mood = PenguinMood.STUDY, size = 82.dp)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(16.dp))
                    .background(PengoBg)
                    .border(1.dp, PengoBorder, RoundedCornerShape(16.dp))
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            ) {
                Text(
                    "What would you like to learn? Pick any of ${CourseCatalog.allCourses.size} courses!",
                    style = MaterialTheme.typography.titleMedium,
                    color = PengoTextPrimary
                )
            }
        }

        // Live Search Input
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Search AI, Python, Kazakh, Chess, Zulu…", color = PengoTextSecondary) },
            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null, tint = PengoBlue) },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(Icons.Rounded.Close, contentDescription = "Clear search", tint = PengoTextSecondary, modifier = Modifier.size(20.dp))
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = PengoBg,
                unfocusedContainerColor = PengoBg,
                focusedBorderColor = PengoBlue,
                unfocusedBorderColor = PengoBorder,
                focusedTextColor = PengoTextPrimary,
                unfocusedTextColor = PengoTextPrimary
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp)
        )

        // Category Filter Chips
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(filters) { f ->
                val active = f == selectedFilter
                val chipBg by animateColorAsState(if (active) PengoBlueBgTint else PengoBg, tween(180), label = "chip_bg")
                val chipBorder by animateColorAsState(if (active) PengoBlue.copy(alpha = 0.78f) else PengoBorder, tween(180), label = "chip_border")
                val chipScale by animateFloatAsState(if (active) 1.04f else 1f, spring(dampingRatio = 0.55f, stiffness = Spring.StiffnessMedium), label = "chip_scale")
                Box(
                    modifier = Modifier
                        .graphicsLayer {
                            scaleX = chipScale
                            scaleY = chipScale
                        }
                        .clip(RoundedCornerShape(12.dp))
                        .background(chipBg)
                        .border(1.dp, chipBorder, RoundedCornerShape(12.dp))
                        .clickable { selectedFilter = f }
                        .padding(horizontal = 14.dp, vertical = 7.dp)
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

        Spacer(Modifier.height(4.dp))

        // Scrollable expandable groups
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(PengoBg),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            filteredGroups.forEach { group ->
                val isExpanded = if (searchQuery.isNotBlank()) true else (expandedGroups[group.title] ?: true)
                item(key = "hdr_${group.title}") {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { expandedGroups[group.title] = !isExpanded }
                            .padding(vertical = 10.dp, horizontal = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(group.title, style = MaterialTheme.typography.titleLarge, color = PengoTextPrimary)
                        val chevronRot by animateFloatAsState(
                            targetValue = if (isExpanded) 180f else 0f,
                            animationSpec = spring(dampingRatio = 0.7f, stiffness = Spring.StiffnessMedium),
                            label = "chevron_rot"
                        )
                        Icon(
                            imageVector = Icons.Rounded.KeyboardArrowDown,
                            contentDescription = "Toggle ${group.title}",
                            tint = PengoTextSecondary,
                            modifier = Modifier.graphicsLayer { rotationZ = chevronRot }
                        )
                    }
                }

                item(key = "body_${group.title}") {
                    AnimatedVisibility(visible = isExpanded) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            group.items.forEach { item ->
                                val targetId = item.mappedCourseId ?: return@forEach
                                val selected = selectedCourseId == targetId
                                val rowBg by animateColorAsState(if (selected) PengoBlueBgTint else PengoSurface, tween(180), label = "row_bg")
                                val rowBorder by animateColorAsState(if (selected) PengoBlue.copy(alpha = 0.8f) else PengoBorder, tween(180), label = "row_border")
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(rowBg)
                                        .border(if (selected) 1.5.dp else 1.dp, rowBorder, RoundedCornerShape(16.dp))
                                        .clickable { selectedCourseId = targetId }
                                        .padding(horizontal = 14.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    CourseFlagBadge(item.flagCode, width = 42.dp, height = 30.dp, borderColor = Color.Transparent)
                                    Text(
                                        item.label,
                                        color = PengoTextPrimary,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        modifier = Modifier.weight(1f)
                                    )
                                    val badgeColor = if (item.badge == "CHESS BOTS") Color(0xFF0FD1A4) else PengoGreen
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(8.dp))
                                            .background(badgeColor.copy(alpha = 0.16f))
                                            .padding(horizontal = 8.dp, vertical = 4.dp)
                                    ) {
                                        Text(
                                            item.badge,
                                            color = badgeColor,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                    }
                                }
                            }
                            HorizontalDivider(color = PengoBorder.copy(alpha = 0.5f), modifier = Modifier.padding(top = 6.dp))
                        }
                    }
                }
            }
        }

        // Bottom CONTINUE Bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(PengoBg)
                .border(1.dp, PengoBorder)
                .padding(16.dp)
        ) {
            PengoButton(
                text = "OPEN ${CourseCatalog.byId(selectedCourseId).name.uppercase()}",
                onClick = { onSelectCourse(selectedCourseId) },
                shimmer = true,
                containerColor = PengoBlue,
                lipColor = PengoBlueLip,
                contentColor = PengoBg,
                tag = "course_picker_continue",
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
