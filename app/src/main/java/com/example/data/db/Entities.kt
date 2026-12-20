package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey val id: Int = 1,
    val displayName: String = "Penguin",
    val handle: String = "@PENGUIN2026",
    val joinedYear: Int = 2026,
    val avatarColorHex: String = "#1CB0F6",
    val avatarHat: String = "none", // none, beanie, crown, sunglasses, scarf
    val streakDays: Int = 2,
    val lastActiveDate: String = "",
    val totalXp: Int = 254,
    val gems: Int = 500,
    val activeCourseId: String = "japanese",
    val soundEnabled: Boolean = true,
    val hapticsEnabled: Boolean = true,
    val snowfallEnabled: Boolean = true,
    val dailyGoalXp: Int = 20,
    val exercisesWithoutHints: Int = 25,
    val leagueJoined: Boolean = false,
    val onboardingCompleted: Boolean = false
)

@Entity(tableName = "enrolled_courses")
data class EnrolledCourseEntity(
    @PrimaryKey val courseId: String,
    val score: Double = 1.0,
    val currentSectionIndex: Int = 0,
    val currentUnitIndex: Int = 0,
    val completedLessons: Int = 0,
    val isDownloadedOffline: Boolean = true,
    val lastPlayedAt: Long = 0L
)

@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
    @PrimaryKey val lessonKey: String, // e.g., "japanese_s0_u0_n0"
    val courseId: String,
    val sectionIndex: Int,
    val unitIndex: Int,
    val nodeIndex: Int,
    val completedCount: Int = 0,
    val bestAccuracy: Int = 0,
    val stars: Int = 0,
    val isLegendary: Boolean = false,
    val lastCompletedAt: Long = 0L
)

@Entity(tableName = "character_progress")
data class CharacterProgressEntity(
    @PrimaryKey val charKey: String, // e.g., "hiragana_あ"
    val scriptType: String, // "hiragana", "katakana", "kanji"
    val character: String,
    val masteryLevel: Int = 0, // 0..5
    val timesPracticed: Int = 0,
    val timesCorrect: Int = 0
)

@Entity(tableName = "quest_progress")
data class QuestProgressEntity(
    @PrimaryKey val questId: String,
    val title: String,
    val category: String, // "DAILY", "FRIEND", "MILESTONE"
    val targetCount: Int,
    val currentCount: Int,
    val rewardGems: Int,
    val rewardXp: Int,
    val isClaimed: Boolean = false,
    val dateKey: String = ""
)

@Entity(tableName = "activity_feed")
data class ActivityFeedEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val message: String,
    val courseId: String,
    val timestampMillis: Long = System.currentTimeMillis(),
    val likes: Int = 0,
    val isLikedByMe: Boolean = false,
    val badgeType: String = "lesson" // lesson, streak, quest, char, league
)

@Entity(tableName = "unlocked_cosmetics")
data class UnlockedCosmeticEntity(
    @PrimaryKey val cosmeticId: String,
    val isEquipped: Boolean = false
)
