package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.PengoAudioEngine
import com.example.data.content.CourseCatalog
import com.example.data.model.UnitData
import com.example.ui.components.PengoCard
import com.example.ui.theme.PengoBg
import com.example.ui.theme.PengoBlue
import com.example.ui.theme.PengoBorder
import com.example.ui.theme.PengoTextPrimary
import com.example.ui.theme.PengoTextSecondary

@Composable
fun UnitGuidebookScreen(
    unit: UnitData,
    courseId: String,
    audio: PengoAudioEngine,
    onClose: () -> Unit
) {
    BackHandler(onBack = onClose)
    val course = CourseCatalog.byId(courseId)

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
                Icon(Icons.Rounded.Close, contentDescription = "Close Guidebook", tint = PengoTextSecondary, modifier = Modifier.size(28.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
                Text("${unit.subtitle} Guidebook", style = MaterialTheme.typography.titleLarge, color = PengoTextPrimary)
                Text(unit.title, style = MaterialTheme.typography.bodyMedium, color = PengoTextSecondary)
            }
        }
        HorizontalDivider(color = PengoBorder, thickness = 1.5.dp)

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text("KEY PHRASES", style = MaterialTheme.typography.labelLarge, color = PengoBlue)
                Spacer(Modifier.height(4.dp))
            }
            items(unit.guidePhrases) { phrase ->
                PengoCard(
                    onClick = { audio.speak(phrase.target, course.locale, slow = false) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Play pronunciation", tint = PengoBlue, modifier = Modifier.size(26.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(phrase.target, style = MaterialTheme.typography.titleLarge, color = PengoTextPrimary)
                            Text(phrase.reading, color = PengoBlue, fontSize = 13.sp)
                            Spacer(Modifier.height(4.dp))
                            Text(phrase.meaning, style = MaterialTheme.typography.bodyLarge, color = PengoTextSecondary)
                            if (phrase.tip.isNotEmpty()) {
                                Spacer(Modifier.height(4.dp))
                                Text("Tip: ${phrase.tip}", style = MaterialTheme.typography.bodyMedium, color = PengoTextSecondary.copy(alpha = 0.85f))
                            }
                        }
                    }
                }
            }
        }
    }
}
