package com.example.ui.screens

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import com.example.audio.PengoAudioEngine
import com.example.data.content.JapaneseContent
import com.example.data.db.CharacterProgressEntity
import com.example.data.model.CharacterItem
import com.example.data.model.CourseData
import com.example.data.model.CourseKind
import com.example.ui.components.GlossyProgressBar
import com.example.ui.components.PengoButton
import com.example.ui.components.PengoCard
import com.example.ui.theme.PengoBg
import com.example.ui.theme.PengoBlue
import com.example.ui.theme.PengoBlueLip
import com.example.ui.theme.PengoBorder
import com.example.ui.theme.PengoEmerald
import com.example.ui.theme.PengoGold
import com.example.ui.theme.PengoGreen
import com.example.ui.theme.PengoQuestPurple
import com.example.ui.theme.PengoSurface
import com.example.ui.theme.PengoTextPrimary
import com.example.ui.theme.PengoTextSecondary

@Composable
fun CharactersScreen(
    course: CourseData,
    characterProgressMap: Map<String, CharacterProgressEntity>,
    audio: PengoAudioEngine,
    onTapCharacter: (CharacterItem) -> Unit,
    onStartCharacterDrill: (String, List<CharacterItem>) -> Unit
) {
    when (course.kind) {
        CourseKind.MUSIC -> MusicLabView(audio)
        CourseKind.MATH -> MathLabView()
        CourseKind.CHESS -> ChessTipsView()
        CourseKind.LANGUAGE -> {
            if (course.id == "japanese") {
                JapaneseCharactersStudio(characterProgressMap, onTapCharacter, onStartCharacterDrill)
            } else {
                PhrasebookLabView(course, audio)
            }
        }
    }
}

@Composable
private fun JapaneseCharactersStudio(
    progressMap: Map<String, CharacterProgressEntity>,
    onTapCharacter: (CharacterItem) -> Unit,
    onStartDrill: (String, List<CharacterItem>) -> Unit
) {
    // Matches Screenshot 18!
    val tabs = listOf("HIRAGANA", "KATAKANA", "KANJI")
    var selectedTab by remember { mutableIntStateOf(0) }
    var showTips by remember { mutableStateOf(false) }

    val items = when (selectedTab) {
        0 -> JapaneseContent.hiragana
        1 -> JapaneseContent.katakana
        else -> JapaneseContent.kanji
    }
    val scriptKey = tabs[selectedTab].lowercase()
    val heading = when (selectedTab) {
        0 -> "Let's learn Hiragana!"
        1 -> "Let's learn Katakana!"
        else -> "Let's learn Kanji!"
    }
    val sub = when (selectedTab) {
        0 -> "Get to know the main writing system in Japanese"
        1 -> "Used for foreign words, names, and café menus"
        else -> "Essential starter kanji symbols and meanings"
    }

    if (showTips) {
        AlertDialog(
            onDismissRequest = { showTips = false },
            containerColor = PengoSurface,
            title = { Text("$heading Tips", color = PengoTextPrimary, fontWeight = FontWeight.ExtraBold) },
            text = {
                Text(
                    "Tap any character tile to hear its crisp Japanese pronunciation offline and grow its mastery bar. Hit 'LEARN THE CHARACTERS' for unlimited interactive quizzes!",
                    color = PengoTextSecondary
                )
            },
            confirmButton = {
                TextButton(onClick = { showTips = false }) { Text("GOT IT", color = PengoBlue, fontWeight = FontWeight.ExtraBold) }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PengoBg)
    ) {
        // Tabs strip (HIRAGANA | KATAKANA | KANJI)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .height(52.dp)
        ) {
            tabs.forEachIndexed { idx, label ->
                val active = idx == selectedTab
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxSize()
                        .testTag("char_tab_${label.lowercase()}")
                        .clickable { selectedTab = idx },
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Bottom
                ) {
                    Text(
                        label,
                        color = if (active) PengoBlue else PengoTextSecondary,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 0.8.sp,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(3.dp)
                            .background(if (active) PengoBlue else Color.Transparent)
                    )
                }
            }
        }
        HorizontalDivider(color = PengoBorder, thickness = 1.dp)

        LazyVerticalGrid(
            columns = GridCells.Fixed(if (selectedTab == 2) 4 else 5),
            contentPadding = PaddingValues(14.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            item(span = { GridItemSpan(maxLineSpan) }) {
                Column(modifier = Modifier.padding(bottom = 8.dp)) {
                    Text(heading, style = MaterialTheme.typography.headlineLarge, color = PengoTextPrimary)
                    Spacer(Modifier.height(4.dp))
                    Text(sub, style = MaterialTheme.typography.bodyLarge, color = PengoTextSecondary)
                    Spacer(Modifier.height(14.dp))
                    PengoButton(
                        text = "TIPS",
                        onClick = { showTips = true },
                        containerColor = PengoSurface,
                        lipColor = PengoBorder,
                        borderColor = PengoBorder,
                        contentColor = PengoBlue,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(10.dp))
                    PengoButton(
                        text = "LEARN THE CHARACTERS",
                        onClick = { onStartDrill(scriptKey, items) },
                        containerColor = PengoBlue,
                        lipColor = PengoBlueLip,
                        tag = "learn_characters_button",
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(8.dp))
                }
            }

            items(items, key = { "${it.scriptType}_${it.symbol}" }) { ch ->
                val prog = progressMap["${ch.scriptType}_${ch.symbol}"]
                val mastery = (prog?.masteryLevel ?: 0) / 5f
                PengoCard(
                    containerColor = PengoSurface,
                    borderColor = if (mastery >= 1f) PengoGold else PengoBorder,
                    lipDepth = 2.dp,
                    cornerRadius = 14.dp,
                    onClick = { onTapCharacter(ch) }
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp, horizontal = 4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            ch.symbol,
                            color = PengoTextPrimary,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            ch.romaji,
                            color = PengoTextSecondary,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1
                        )
                        Spacer(Modifier.height(6.dp))
                        GlossyProgressBar(
                            progress = mastery.coerceAtLeast(0.06f),
                            fillColor = if (mastery >= 1f) PengoGold else PengoGreen,
                            trackColor = PengoBorder,
                            height = 6.dp,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 6.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MusicLabView(audio: PengoAudioEngine) {
    val keys = listOf(
        "C4" to 261.63, "D4" to 293.66, "E4" to 329.63, "F4" to 349.23,
        "G4" to 392.00, "A4" to 440.00, "B4" to 493.88, "C5" to 523.25
    )
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PengoBg)
            .statusBarsPadding()
            .padding(20.dp)
    ) {
        Text("Offline Piano Studio", style = MaterialTheme.typography.headlineLarge, color = PengoTextPrimary)
        Spacer(Modifier.height(6.dp))
        Text("Tap any key to play real synthesized tones!", style = MaterialTheme.typography.bodyLarge, color = PengoTextSecondary)
        Spacer(Modifier.height(24.dp))
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            keys.forEach { (label, freq) ->
                PengoCard(
                    containerColor = Color(0xFFF5F8FA),
                    borderColor = PengoQuestPurple,
                    lipDepth = 4.dp,
                    onClick = { audio.playPianoNotes(listOf(freq), 450) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(label, color = PengoBg, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
                        Text("${freq.toInt()} Hz", color = PengoQuestPurple, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun MathLabView() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PengoBg)
            .statusBarsPadding()
            .padding(20.dp)
    ) {
        Text("Times Table Reference", style = MaterialTheme.typography.headlineLarge, color = PengoTextPrimary)
        Spacer(Modifier.height(6.dp))
        Text("Quick offline multiplication grid", style = MaterialTheme.typography.bodyLarge, color = PengoTextSecondary)
        Spacer(Modifier.height(16.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(9) { idx ->
                val n = idx + 2
                PengoCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("× $n", color = PengoBlue, fontSize = 16.sp, fontWeight = FontWeight.ExtraBold)
                        Text((1..5).joinToString("  •  ") { "${n * it}" }, color = PengoTextPrimary, fontSize = 15.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun ChessTipsView() {
    val tips = listOf(
        "Control the center squares early with pawns and knights.",
        "Develop knights & bishops before moving your queen too often.",
        "Castle early to tuck your king safely behind pawns.",
        "Check for undefended pieces every single turn!",
        "Back-rank checkmates happen when the king has no escape square."
    )
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PengoBg)
            .statusBarsPadding()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Chess Golden Rules", style = MaterialTheme.typography.headlineLarge, color = PengoTextPrimary)
        Spacer(Modifier.height(4.dp))
        tips.forEachIndexed { idx, tip ->
            PengoCard(borderColor = PengoEmerald, modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("${idx + 1}.", color = PengoEmerald, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
                    Spacer(Modifier.width(12.dp))
                    Text(tip, color = PengoTextPrimary, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
private fun PhrasebookLabView(course: CourseData, audio: PengoAudioEngine) {
    val phrases = course.sections.flatMap { s -> s.units.flatMap { it.guidePhrases } }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PengoBg)
            .statusBarsPadding()
            .padding(20.dp)
    ) {
        Text("${course.name} Phrasebook", style = MaterialTheme.typography.headlineLarge, color = PengoTextPrimary)
        Text("Tap any phrase to hear it offline", style = MaterialTheme.typography.bodyLarge, color = PengoTextSecondary)
        Spacer(Modifier.height(16.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(phrases.size) { idx ->
                val p = phrases[idx]
                PengoCard(onClick = { audio.speak(p.target, course.locale, false) }, modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(p.target, color = PengoTextPrimary, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
                        Text(p.reading, color = PengoBlue, fontSize = 13.sp)
                        Text(p.meaning, color = PengoTextSecondary, fontSize = 14.sp)
                    }
                }
            }
        }
    }
}
