package com.example.data.db

import kotlinx.coroutines.flow.Flow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class PengoRepository(private val dao: PengoDao) {
    val profileFlow: Flow<UserProfileEntity?> = dao.observeProfile()
    val enrolledCoursesFlow: Flow<List<EnrolledCourseEntity>> = dao.observeEnrolledCourses()
    val allLessonProgressFlow: Flow<List<LessonProgressEntity>> = dao.observeAllLessonProgress()
    val characterProgressFlow: Flow<List<CharacterProgressEntity>> = dao.observeAllCharacterProgress()
    val questsFlow: Flow<List<QuestProgressEntity>> = dao.observeQuests()
    val feedFlow: Flow<List<ActivityFeedEntity>> = dao.observeFeed()
    val cosmeticsFlow: Flow<List<UnlockedCosmeticEntity>> = dao.observeCosmetics()

    private fun todayKey(): String = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    suspend fun ensureSeeded() {
        val existing = dao.getProfileOnce()
        val today = todayKey()
        if (existing == null) {
            dao.upsertProfile(
                UserProfileEntity(
                    id = 1,
                    displayName = "Penguin",
                    handle = "@PENGUIN2026",
                    joinedYear = 2026,
                    avatarColorHex = "#1CB0F6",
                    avatarHat = "none",
                    streakDays = 2,
                    lastActiveDate = today,
                    totalXp = 254,
                    gems = 500,
                    activeCourseId = "japanese",
                    soundEnabled = true,
                    hapticsEnabled = true,
                    snowfallEnabled = true,
                    dailyGoalXp = 20,
                    exercisesWithoutHints = 25,
                    leagueJoined = false,
                    onboardingCompleted = false
                )
            )
        }
        // Seed quests
        val dailyQuests = listOf(
            QuestProgressEntity("daily_xp_10", "Earn 10 XP", "DAILY", targetCount = 10, currentCount = 10, rewardGems = 25, rewardXp = 10, isClaimed = false, dateKey = today),
            QuestProgressEntity("daily_lesson_2", "Complete 2 lessons", "DAILY", targetCount = 2, currentCount = 1, rewardGems = 40, rewardXp = 20, isClaimed = false, dateKey = today),
            QuestProgressEntity("daily_accuracy", "Score 80% or higher", "DAILY", targetCount = 1, currentCount = 0, rewardGems = 35, rewardXp = 15, isClaimed = false, dateKey = today),
            QuestProgressEntity("friend_chars", "Practice 5 characters", "FRIEND", targetCount = 5, currentCount = 2, rewardGems = 60, rewardXp = 25, isClaimed = false, dateKey = today),
            QuestProgressEntity("milestone_xp", "Reach 500 total XP", "MILESTONE", targetCount = 500, currentCount = existing?.totalXp ?: 254, rewardGems = 120, rewardXp = 50, isClaimed = false, dateKey = "all")
        )
        for (quest in dailyQuests) {
            if (dao.getQuest(quest.questId) == null) {
                dao.upsertQuest(quest)
            }
        }
        // Seed starter activity feed
        if (dao.countFeedItems() == 0) {
            val now = System.currentTimeMillis()
            dao.insertFeedItem(
                ActivityFeedEntity(
                    message = "Did 25 exercises without hints in Japanese!",
                    courseId = "japanese",
                    timestampMillis = now - 11 * 60_000L,
                    likes = 0,
                    badgeType = "lesson"
                )
            )
            dao.insertFeedItem(
                ActivityFeedEntity(
                    message = "Reached a 2 day streak with Pengo!",
                    courseId = "japanese",
                    timestampMillis = now - 24 * 60 * 60_000L,
                    likes = 1,
                    badgeType = "streak"
                )
            )
        }
    }

    suspend fun enrollOrSwitchCourse(courseId: String) {
        val profile = dao.getProfileOnce() ?: return
        val existingCourse = dao.getEnrolledCourse(courseId)
        dao.upsertEnrolledCourse(
            (existingCourse ?: EnrolledCourseEntity(courseId = courseId)).copy(
                isDownloadedOffline = true,
                lastPlayedAt = System.currentTimeMillis()
            )
        )
        dao.upsertProfile(profile.copy(activeCourseId = courseId))
    }

    suspend fun completeOnboarding(displayName: String, courseId: String, dailyGoalXp: Int) {
        val today = todayKey()
        val prev = dao.getProfileOnce() ?: UserProfileEntity()
        val cleanName = displayName.trim().ifBlank { "Penguin" }.take(24)
        val cleanHandle = "@${cleanName.uppercase(Locale.US).replace(Regex("[^A-Z0-9]"), "").ifBlank { "PENGUIN" }}2026"
        dao.upsertEnrolledCourse(
            EnrolledCourseEntity(
                courseId = courseId,
                score = 1.0,
                currentSectionIndex = 0,
                currentUnitIndex = 0,
                completedLessons = 0,
                isDownloadedOffline = true,
                lastPlayedAt = System.currentTimeMillis()
            )
        )
        dao.upsertProfile(
            prev.copy(
                displayName = cleanName,
                handle = cleanHandle,
                activeCourseId = courseId,
                dailyGoalXp = dailyGoalXp,
                lastActiveDate = today,
                onboardingCompleted = true
            )
        )
        dao.insertFeedItem(
            ActivityFeedEntity(
                message = "Started learning with Pengo! Let's go!",
                courseId = courseId,
                timestampMillis = System.currentTimeMillis(),
                badgeType = "streak"
            )
        )
    }

    suspend fun resetOnboarding() {
        val prev = dao.getProfileOnce() ?: return
        dao.upsertProfile(prev.copy(onboardingCompleted = false))
    }

    suspend fun jumpToSection(courseId: String, sectionIndex: Int) {
        val course = dao.getEnrolledCourse(courseId)
            ?: EnrolledCourseEntity(courseId = courseId)
        dao.upsertEnrolledCourse(
            course.copy(
                currentSectionIndex = sectionIndex,
                currentUnitIndex = 0,
                score = (sectionIndex + 1).toDouble().coerceAtLeast(course.score),
                lastPlayedAt = System.currentTimeMillis()
            )
        )
        val profile = dao.getProfileOnce()
        if (profile != null) {
            dao.upsertProfile(profile.copy(activeCourseId = courseId))
        }
    }

    suspend fun recordLessonComplete(
        courseId: String,
        sectionIndex: Int,
        unitIndex: Int,
        nodeIndex: Int,
        nodeTitle: String,
        xpEarned: Int,
        accuracyPercent: Int,
        rewardGems: Int = 20,
        isCharacterDrill: Boolean = false,
        practicedSymbols: List<Pair<String, String>> = emptyList() // scriptType to symbol
    ) {
        val key = "${courseId}_s${sectionIndex}_u${unitIndex}_n${nodeIndex}"
        if (!isCharacterDrill) {
            val prev = dao.getLessonProgress(key)
            val newStars = when {
                accuracyPercent >= 95 -> 3
                accuracyPercent >= 75 -> 2
                else -> 1
            }
            dao.upsertLessonProgress(
                LessonProgressEntity(
                    lessonKey = key,
                    courseId = courseId,
                    sectionIndex = sectionIndex,
                    unitIndex = unitIndex,
                    nodeIndex = nodeIndex,
                    completedCount = (prev?.completedCount ?: 0) + 1,
                    bestAccuracy = maxOf(prev?.bestAccuracy ?: 0, accuracyPercent),
                    stars = maxOf(prev?.stars ?: 0, newStars),
                    isLegendary = (prev?.isLegendary == true) || accuracyPercent == 100,
                    lastCompletedAt = System.currentTimeMillis()
                )
            )
        }

        val today = todayKey()
        val profile = dao.getProfileOnce() ?: UserProfileEntity()
        val nextStreak = if (profile.lastActiveDate == today) profile.streakDays.coerceAtLeast(1) else profile.streakDays + 1
        val newTotalXp = profile.totalXp + xpEarned
        dao.upsertProfile(
            profile.copy(
                totalXp = newTotalXp,
                gems = profile.gems + rewardGems,
                streakDays = nextStreak,
                lastActiveDate = today,
                exercisesWithoutHints = profile.exercisesWithoutHints + 5
            )
        )

        val course = dao.getEnrolledCourse(courseId) ?: EnrolledCourseEntity(courseId = courseId)
        val newScore = ((course.score + 0.1) * 10).toInt() / 10.0
        dao.upsertEnrolledCourse(
            course.copy(
                score = if (isCharacterDrill) course.score else newScore.coerceAtMost(130.0),
                completedLessons = course.completedLessons + if (isCharacterDrill) 0 else 1,
                lastPlayedAt = System.currentTimeMillis()
            )
        )

        // Update character mastery if practiced
        for ((scriptType, symbol) in practicedSymbols) {
            val charKey = "${scriptType}_$symbol"
            val prev = dao.getCharacterProgress(charKey)
            dao.upsertCharacterProgress(
                CharacterProgressEntity(
                    charKey = charKey,
                    scriptType = scriptType,
                    character = symbol,
                    masteryLevel = ((prev?.masteryLevel ?: 0) + 1).coerceAtMost(5),
                    timesPracticed = (prev?.timesPracticed ?: 0) + 1,
                    timesCorrect = (prev?.timesCorrect ?: 0) + 1
                )
            )
        }

        // Advance quests
        advanceQuest("daily_xp_10", xpEarned)
        if (!isCharacterDrill) advanceQuest("daily_lesson_2", 1)
        if (accuracyPercent >= 80) advanceQuest("daily_accuracy", 1)
        if (isCharacterDrill || practicedSymbols.isNotEmpty()) {
            advanceQuest("friend_chars", practicedSymbols.size.coerceAtLeast(2))
        }
        val milestone = dao.getQuest("milestone_xp")
        if (milestone != null && !milestone.isClaimed) {
            dao.upsertQuest(milestone.copy(currentCount = newTotalXp.coerceAtMost(milestone.targetCount)))
        }

        // Feed log
        val feedMsg = if (isCharacterDrill) {
            "Practiced ${practicedSymbols.size.coerceAtLeast(4)} characters with $accuracyPercent% accuracy!"
        } else {
            "Completed \"$nodeTitle\" with $accuracyPercent% accuracy (+$xpEarned XP)!"
        }
        dao.insertFeedItem(
            ActivityFeedEntity(
                message = feedMsg,
                courseId = courseId,
                timestampMillis = System.currentTimeMillis(),
                likes = 0,
                badgeType = if (isCharacterDrill) "char" else "lesson"
            )
        )
    }

    suspend fun bumpCharacterTap(scriptType: String, symbol: String) {
        val charKey = "${scriptType}_$symbol"
        val prev = dao.getCharacterProgress(charKey)
        val newMastery = if ((prev?.timesPracticed ?: 0) % 2 == 0) {
            ((prev?.masteryLevel ?: 0) + 1).coerceAtMost(5)
        } else prev?.masteryLevel ?: 0
        dao.upsertCharacterProgress(
            CharacterProgressEntity(
                charKey = charKey,
                scriptType = scriptType,
                character = symbol,
                masteryLevel = newMastery,
                timesPracticed = (prev?.timesPracticed ?: 0) + 1,
                timesCorrect = (prev?.timesCorrect ?: 0) + 1
            )
        )
        advanceQuest("friend_chars", 1)
    }

    private suspend fun advanceQuest(questId: String, amount: Int) {
        val quest = dao.getQuest(questId) ?: return
        if (quest.isClaimed) return
        val next = (quest.currentCount + amount).coerceAtMost(quest.targetCount)
        if (next != quest.currentCount) {
            dao.upsertQuest(quest.copy(currentCount = next))
        }
    }

    suspend fun claimQuestReward(questId: String): Pair<Int, Int>? {
        val quest = dao.getQuest(questId) ?: return null
        if (quest.isClaimed || quest.currentCount < quest.targetCount) return null
        dao.upsertQuest(quest.copy(isClaimed = true))
        val profile = dao.getProfileOnce() ?: return null
        dao.upsertProfile(
            profile.copy(
                gems = profile.gems + quest.rewardGems,
                totalXp = profile.totalXp + quest.rewardXp
            )
        )
        dao.insertFeedItem(
            ActivityFeedEntity(
                message = "Claimed quest \"${quest.title}\" (+${quest.rewardGems} gems)!",
                courseId = profile.activeCourseId,
                timestampMillis = System.currentTimeMillis(),
                badgeType = "quest"
            )
        )
        return quest.rewardGems to quest.rewardXp
    }

    suspend fun claimChestReward(lessonKey: String, courseId: String, sectionIndex: Int, unitIndex: Int, nodeIndex: Int, rewardGems: Int) {
        val prev = dao.getLessonProgress(lessonKey)
        if ((prev?.completedCount ?: 0) > 0) return
        dao.upsertLessonProgress(
            LessonProgressEntity(
                lessonKey = lessonKey,
                courseId = courseId,
                sectionIndex = sectionIndex,
                unitIndex = unitIndex,
                nodeIndex = nodeIndex,
                completedCount = 1,
                bestAccuracy = 100,
                stars = 3,
                isLegendary = false,
                lastCompletedAt = System.currentTimeMillis()
            )
        )
        val profile = dao.getProfileOnce() ?: return
        dao.upsertProfile(profile.copy(gems = profile.gems + rewardGems))
        dao.insertFeedItem(
            ActivityFeedEntity(
                message = "Opened a treasure chest (+$rewardGems gems)!",
                courseId = courseId,
                timestampMillis = System.currentTimeMillis(),
                badgeType = "quest"
            )
        )
    }

    suspend fun joinLeague() {
        val profile = dao.getProfileOnce() ?: return
        dao.upsertProfile(profile.copy(leagueJoined = true))
        dao.insertFeedItem(
            ActivityFeedEntity(
                message = "Joined the Bronze Practice League!",
                courseId = profile.activeCourseId,
                timestampMillis = System.currentTimeMillis(),
                badgeType = "league"
            )
        )
    }

    suspend fun toggleFeedLike(item: ActivityFeedEntity) {
        val nowLiked = !item.isLikedByMe
        dao.updateFeedItem(
            item.copy(
                isLikedByMe = nowLiked,
                likes = if (nowLiked) item.likes + 1 else (item.likes - 1).coerceAtLeast(0)
            )
        )
    }

    suspend fun updateProfileIdentity(displayName: String, avatarColorHex: String, avatarHat: String) {
        val profile = dao.getProfileOnce() ?: return
        val cleanName = displayName.trim().ifBlank { "Penguin" }.take(24)
        val cleanHandle = "@${cleanName.uppercase(Locale.US).replace(Regex("[^A-Z0-9]"), "").ifBlank { "PENGUIN" }}2026"
        dao.upsertProfile(
            profile.copy(
                displayName = cleanName,
                handle = cleanHandle,
                avatarColorHex = avatarColorHex,
                avatarHat = avatarHat
            )
        )
    }

    suspend fun updateSettings(soundEnabled: Boolean, hapticsEnabled: Boolean, snowfallEnabled: Boolean) {
        val profile = dao.getProfileOnce() ?: return
        dao.upsertProfile(
            profile.copy(
                soundEnabled = soundEnabled,
                hapticsEnabled = hapticsEnabled,
                snowfallEnabled = snowfallEnabled
            )
        )
    }

    suspend fun equipFreeCosmetic(cosmeticId: String, kind: String, value: String) {
        dao.upsertCosmetic(UnlockedCosmeticEntity(cosmeticId = cosmeticId, isEquipped = true))
        val profile = dao.getProfileOnce() ?: return
        dao.upsertProfile(
            when (kind) {
                "hat" -> profile.copy(avatarHat = value)
                "color" -> profile.copy(avatarColorHex = value)
                else -> profile
            }
        )
    }

    suspend fun getProfileOnce(): UserProfileEntity? = dao.getProfileOnce()
    suspend fun getAllEnrolledCoursesOnce(): List<EnrolledCourseEntity> = dao.getAllEnrolledCoursesOnce()
    suspend fun getAllLessonProgressOnce(): List<LessonProgressEntity> = dao.getAllLessonProgressOnce()
    suspend fun getLessonProgressOnce(key: String): LessonProgressEntity? = dao.getLessonProgress(key)

    suspend fun mergeCloudProfile(
        displayName: String,
        handle: String,
        avatarColorHex: String,
        avatarHat: String,
        streakDays: Int,
        lastActiveDate: String,
        totalXp: Int,
        gems: Int,
        activeCourseId: String,
        dailyGoalXp: Int,
        exercisesWithoutHints: Int,
        leagueJoined: Boolean,
        onboardingCompleted: Boolean,
        soundEnabled: Boolean,
        hapticsEnabled: Boolean,
        snowfallEnabled: Boolean,
        enrolledCourseIds: List<String>
    ) {
        val local = dao.getProfileOnce() ?: UserProfileEntity()
        val merged = local.copy(
            displayName = if (displayName.isNotBlank() && displayName != "Penguin") displayName else local.displayName,
            handle = if (handle.isNotBlank()) handle else local.handle,
            avatarColorHex = if (avatarColorHex.isNotBlank()) avatarColorHex else local.avatarColorHex,
            avatarHat = if (avatarHat.isNotBlank()) avatarHat else local.avatarHat,
            streakDays = maxOf(local.streakDays, streakDays),
            lastActiveDate = if (lastActiveDate > local.lastActiveDate) lastActiveDate else local.lastActiveDate,
            totalXp = maxOf(local.totalXp, totalXp),
            gems = maxOf(local.gems, gems),
            activeCourseId = if (onboardingCompleted && activeCourseId.isNotBlank()) activeCourseId else local.activeCourseId,
            dailyGoalXp = dailyGoalXp.coerceIn(5, 200),
            exercisesWithoutHints = maxOf(local.exercisesWithoutHints, exercisesWithoutHints),
            leagueJoined = local.leagueJoined || leagueJoined,
            onboardingCompleted = local.onboardingCompleted || onboardingCompleted,
            soundEnabled = soundEnabled,
            hapticsEnabled = hapticsEnabled,
            snowfallEnabled = snowfallEnabled
        )
        dao.upsertProfile(merged)
        enrolledCourseIds.forEach { cid ->
            if (cid.isNotBlank() && dao.getEnrolledCourse(cid) == null) {
                dao.upsertEnrolledCourse(
                    EnrolledCourseEntity(
                        courseId = cid,
                        isDownloadedOffline = true,
                        lastPlayedAt = System.currentTimeMillis()
                    )
                )
            }
        }
    }

    suspend fun mergeCloudLessonProgress(
        lessonKey: String,
        courseId: String,
        sectionIndex: Int,
        unitIndex: Int,
        nodeIndex: Int,
        completedCount: Int,
        bestAccuracy: Int,
        stars: Int,
        legendary: Boolean
    ) {
        val prev = dao.getLessonProgress(lessonKey)
        dao.upsertLessonProgress(
            LessonProgressEntity(
                lessonKey = lessonKey,
                courseId = courseId,
                sectionIndex = sectionIndex,
                unitIndex = unitIndex,
                nodeIndex = nodeIndex,
                completedCount = maxOf(prev?.completedCount ?: 0, completedCount),
                bestAccuracy = maxOf(prev?.bestAccuracy ?: 0, bestAccuracy),
                stars = maxOf(prev?.stars ?: 0, stars),
                isLegendary = (prev?.isLegendary == true) || legendary,
                lastCompletedAt = prev?.lastCompletedAt ?: System.currentTimeMillis()
            )
        )
    }

    suspend fun seedDisplayNameIfDefault(googleName: String?) {
        val clean = googleName?.trim()?.take(24).orEmpty()
        if (clean.isEmpty()) return
        val local = dao.getProfileOnce() ?: return
        if (local.displayName == "Penguin" || local.displayName.isBlank()) {
            val handle = "@${clean.uppercase(Locale.US).replace(Regex("[^A-Z0-9]"), "").ifBlank { "PENGUIN" }}2026"
            dao.upsertProfile(local.copy(displayName = clean, handle = handle))
        }
    }
}
