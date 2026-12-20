package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.PengoAudioEngine
import com.example.data.cloud.CloudSyncRepository
import com.example.data.content.CourseCatalog
import com.example.data.db.ActivityFeedEntity
import com.example.data.db.CharacterProgressEntity
import com.example.data.db.EnrolledCourseEntity
import com.example.data.db.LessonProgressEntity
import com.example.data.db.PengoDatabase
import com.example.data.db.PengoRepository
import com.example.data.db.QuestProgressEntity
import com.example.data.db.UnlockedCosmeticEntity
import com.example.data.db.UserProfileEntity
import com.example.data.model.AppTab
import com.example.data.model.CharacterItem
import com.example.data.model.CosmeticItem
import com.example.data.model.CourseData
import com.example.data.model.Exercise
import com.example.data.model.ExerciseType
import com.example.data.model.MatchPair
import com.example.data.model.OverlayScreen
import com.example.data.model.PathNodeData
import com.example.data.model.UnitData
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Locale

sealed interface CloudSyncStatus {
    data object GuestLocalOnly : CloudSyncStatus
    data object Syncing : CloudSyncStatus
    data object Synced : CloudSyncStatus
    data class OfflineOrError(val message: String) : CloudSyncStatus
}

class PengoViewModel(
    application: Application,
    private val cloudRepo: CloudSyncRepository? = null,
    val signedInUserId: String? = null,
    val signedInEmail: String? = null,
    private val signedInDisplayName: String? = null
) : ViewModel() {
    private val db = PengoDatabase.getInstance(application)
    private val repo = PengoRepository(db.dao())
    val audio = PengoAudioEngine(application)

    private val _profileLoaded = MutableStateFlow(false)
    val profileLoaded: StateFlow<Boolean> = _profileLoaded.asStateFlow()

    private val _cloudSyncStatus = MutableStateFlow<CloudSyncStatus>(
        if (signedInUserId.isNullOrBlank()) CloudSyncStatus.GuestLocalOnly else CloudSyncStatus.Syncing
    )
    val cloudSyncStatus: StateFlow<CloudSyncStatus> = _cloudSyncStatus.asStateFlow()

    val profile: StateFlow<UserProfileEntity> = repo.profileFlow
        .map {
            if (it != null) _profileLoaded.value = true
            it ?: UserProfileEntity()
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserProfileEntity())

    val enrolledCourses: StateFlow<List<EnrolledCourseEntity>> = repo.enrolledCoursesFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val lessonProgressMap: StateFlow<Map<String, LessonProgressEntity>> = repo.allLessonProgressFlow
        .map { list -> list.associateBy { it.lessonKey } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    val characterProgressMap: StateFlow<Map<String, CharacterProgressEntity>> = repo.characterProgressFlow
        .map { list -> list.associateBy { it.charKey } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    val quests: StateFlow<List<QuestProgressEntity>> = repo.questsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val feed: StateFlow<List<ActivityFeedEntity>> = repo.feedFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val cosmetics: StateFlow<List<UnlockedCosmeticEntity>> = repo.cosmeticsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _currentTab = MutableStateFlow(AppTab.LEARN)
    val currentTab: StateFlow<AppTab> = _currentTab.asStateFlow()

    private val _overlay = MutableStateFlow<OverlayScreen>(OverlayScreen.None)
    val overlay: StateFlow<OverlayScreen> = _overlay.asStateFlow()

    private val _courseSwitcherOpen = MutableStateFlow(false)
    val courseSwitcherOpen: StateFlow<Boolean> = _courseSwitcherOpen.asStateFlow()

    private val _bannerMessage = MutableStateFlow<String?>(null)
    val bannerMessage: StateFlow<String?> = _bannerMessage.asStateFlow()

    private val _confettiTrigger = MutableStateFlow(0)
    val confettiTrigger: StateFlow<Int> = _confettiTrigger.asStateFlow()

    init {
        viewModelScope.launch {
            repo.ensureSeeded()
            if (!signedInDisplayName.isNullOrBlank()) {
                repo.seedDisplayNameIfDefault(signedInDisplayName)
            }
            if (!signedInUserId.isNullOrBlank() && cloudRepo != null) {
                performInitialCloudSync(signedInUserId, cloudRepo)
            }
        }
        viewModelScope.launch {
            profile.collect { p ->
                audio.soundEnabled = p.soundEnabled
                audio.hapticsEnabled = p.hapticsEnabled
            }
        }
    }

    private suspend fun performInitialCloudSync(uid: String, cloud: CloudSyncRepository) {
        _cloudSyncStatus.value = CloudSyncStatus.Syncing
        val profileResult = cloud.fetchProfileOnce(uid)
        val cloudProfile = profileResult.getOrNull()
        if (profileResult.isFailure) {
            _cloudSyncStatus.value = CloudSyncStatus.OfflineOrError("Saved offline — will sync later")
            return
        }
        if (cloudProfile != null) {
            repo.mergeCloudProfile(
                displayName = cloudProfile.displayName,
                handle = cloudProfile.handle,
                avatarColorHex = cloudProfile.avatarColorHex,
                avatarHat = cloudProfile.avatarHat,
                streakDays = cloudProfile.streakDays.toInt(),
                lastActiveDate = cloudProfile.lastActiveDate,
                totalXp = cloudProfile.totalXp.toInt(),
                gems = cloudProfile.gems.toInt(),
                activeCourseId = cloudProfile.activeCourseId,
                dailyGoalXp = cloudProfile.dailyGoalXp.toInt(),
                exercisesWithoutHints = cloudProfile.exercisesWithoutHints.toInt(),
                leagueJoined = cloudProfile.leagueJoined,
                onboardingCompleted = cloudProfile.onboardingCompleted,
                soundEnabled = cloudProfile.soundEnabled,
                hapticsEnabled = cloudProfile.hapticsEnabled,
                snowfallEnabled = cloudProfile.snowfallEnabled,
                enrolledCourseIds = cloudProfile.enrolledCourseIds
            )
        }
        val lessonsResult = cloud.fetchLessonProgressOnce(uid)
        lessonsResult.getOrNull()?.forEach { (key, cp) ->
            repo.mergeCloudLessonProgress(
                lessonKey = key,
                courseId = cp.courseId,
                sectionIndex = cp.sectionIndex.toInt(),
                unitIndex = cp.unitIndex.toInt(),
                nodeIndex = cp.nodeIndex.toInt(),
                completedCount = cp.completedCount.toInt(),
                bestAccuracy = cp.bestAccuracy.toInt(),
                stars = cp.stars.toInt(),
                legendary = cp.legendary
            )
        }
        pushProfileToCloud()
        // Upload any local-only lesson progress acquired while in Guest mode
        val localLessons = repo.getAllLessonProgressOnce()
        localLessons.forEach { lp ->
            cloud.upsertLessonProgress(uid, lp)
        }
        _cloudSyncStatus.value = CloudSyncStatus.Synced
    }

    private suspend fun pushProfileToCloud() {
        val uid = signedInUserId?.takeIf { it.isNotBlank() } ?: return
        val cloud = cloudRepo ?: return
        val local = repo.getProfileOnce() ?: return
        val courses = repo.getAllEnrolledCoursesOnce()
        val res = cloud.upsertProfile(uid, local, courses)
        _cloudSyncStatus.value = if (res.isSuccess) {
            CloudSyncStatus.Synced
        } else {
            CloudSyncStatus.OfflineOrError("Saved offline")
        }
    }

    fun syncNow() {
        val uid = signedInUserId?.takeIf { it.isNotBlank() } ?: return
        val cloud = cloudRepo ?: return
        viewModelScope.launch {
            performInitialCloudSync(uid, cloud)
            showBanner("Cloud progress synced!")
        }
    }

    fun completeOnboarding(displayName: String, courseId: String, dailyGoalXp: Int) {
        audio.playCelebration()
        _confettiTrigger.value++
        _currentTab.value = AppTab.LEARN
        _overlay.value = OverlayScreen.None
        viewModelScope.launch {
            repo.completeOnboarding(displayName, courseId, dailyGoalXp)
            pushProfileToCloud()
            val c = CourseCatalog.byId(courseId)
            showBanner("Welcome! ${c.name} (${CourseCatalog.totalStageCount(c)} stages) is ready offline!")
        }
    }

    fun replayWelcome() {
        audio.playPop()
        viewModelScope.launch {
            repo.resetOnboarding()
            pushProfileToCloud()
        }
    }

    fun getActiveCourse(): CourseData = CourseCatalog.byId(profile.value.activeCourseId)

    fun showBanner(message: String) {
        viewModelScope.launch {
            _bannerMessage.value = message
            delay(2500L)
            if (_bannerMessage.value == message) {
                _bannerMessage.value = null
            }
        }
    }

    fun selectTab(tab: AppTab) {
        audio.playPop()
        _courseSwitcherOpen.value = false
        _currentTab.value = tab
    }

    fun toggleCourseSwitcher() {
        audio.playPop()
        _courseSwitcherOpen.value = !_courseSwitcherOpen.value
    }

    fun dismissCourseSwitcher() {
        _courseSwitcherOpen.value = false
    }

    fun switchCourse(courseId: String) {
        audio.playPop()
        _courseSwitcherOpen.value = false
        _overlay.value = OverlayScreen.None
        _currentTab.value = AppTab.LEARN
        viewModelScope.launch {
            repo.enrollOrSwitchCourse(courseId)
            pushProfileToCloud()
            val course = CourseCatalog.byId(courseId)
            showBanner("${course.name} loaded offline & free!")
        }
    }

    fun openSections() {
        audio.playPop()
        _courseSwitcherOpen.value = false
        _overlay.value = OverlayScreen.Sections
    }

    fun openCoursePicker() {
        audio.playPop()
        _courseSwitcherOpen.value = false
        _overlay.value = OverlayScreen.CoursePicker
    }

    fun openShop() {
        audio.playPop()
        _overlay.value = OverlayScreen.Shop
    }

    fun openGuidebook(unit: UnitData, courseId: String) {
        audio.playPop()
        _overlay.value = OverlayScreen.UnitGuidebook(unit, courseId)
    }

    fun openChessBots() {
        audio.playPop()
        _courseSwitcherOpen.value = false
        _overlay.value = OverlayScreen.ChessBotArena
    }

    fun openSpeedBlitz(courseId: String) {
        audio.playPop()
        _courseSwitcherOpen.value = false
        _overlay.value = OverlayScreen.SpeedBlitz(courseId)
    }

    fun awardBonusXp(xpEarned: Int, bannerMsg: String) {
        audio.playCelebration()
        _confettiTrigger.value++
        viewModelScope.launch {
            repo.recordLessonComplete(
                courseId = profile.value.activeCourseId,
                sectionIndex = 0,
                unitIndex = 0,
                nodeIndex = 98,
                nodeTitle = bannerMsg,
                xpEarned = xpEarned,
                accuracyPercent = 100,
                rewardGems = 20,
                isCharacterDrill = true,
                practicedSymbols = emptyList()
            )
            pushProfileToCloud()
            showBanner("+$xpEarned XP • $bannerMsg")
        }
    }

    fun closeOverlay() {
        audio.playPop()
        _overlay.value = OverlayScreen.None
    }

    fun jumpToSection(sectionIndex: Int) {
        val courseId = profile.value.activeCourseId
        audio.playCelebration()
        _confettiTrigger.value++
        _overlay.value = OverlayScreen.None
        viewModelScope.launch {
            repo.jumpToSection(courseId, sectionIndex)
            pushProfileToCloud()
            showBanner("Jumped to Section ${sectionIndex + 1} — unlimited access!")
        }
    }

    fun startNodeLesson(courseId: String, sectionIndex: Int, unitIndex: Int, node: PathNodeData) {
        if (node.exercises.isEmpty()) {
            claimChest(courseId, sectionIndex, unitIndex, node)
            return
        }
        audio.playPop()
        _courseSwitcherOpen.value = false
        _overlay.value = OverlayScreen.ActiveLesson(
            courseId = courseId,
            sectionIndex = sectionIndex,
            unitIndex = unitIndex,
            nodeIndex = node.index,
            title = node.title,
            exercises = node.exercises,
            xpReward = node.xpReward
        )
    }

    fun claimChest(courseId: String, sectionIndex: Int, unitIndex: Int, node: PathNodeData) {
        val key = "${courseId}_s${sectionIndex}_u${unitIndex}_n${node.index}"
        if ((lessonProgressMap.value[key]?.completedCount ?: 0) > 0) {
            showBanner("Chest already opened! Enjoy your gems.")
            return
        }
        audio.playCelebration()
        _confettiTrigger.value++
        viewModelScope.launch {
            repo.claimChestReward(key, courseId, sectionIndex, unitIndex, node.index, node.rewardGems)
            pushProfileToCloud()
            val uid = signedInUserId?.takeIf { it.isNotBlank() }
            if (uid != null && cloudRepo != null) {
                repo.getLessonProgressOnce(key)?.let { cloudRepo.upsertLessonProgress(uid, it) }
            }
            showBanner("+${node.rewardGems} Free Gems from chest!")
        }
    }

    fun startCharacterDrill(scriptType: String, pool: List<CharacterItem>) {
        if (pool.size < 4) return
        val picked = pool.shuffled().take(5)
        val exercises = mutableListOf<Exercise>()
        picked.forEachIndexed { idx, item ->
            exercises += Exercise(
                id = "char_learn_${scriptType}_$idx",
                type = ExerciseType.LEARN_CARD,
                tag = "LEARN ${scriptType.uppercase(Locale.US)}",
                prompt = item.meaning.ifEmpty { "Character sound: ${item.romaji}" },
                targetText = item.symbol,
                romaji = item.romaji,
                speakText = item.symbol,
                speakLocale = Locale.JAPANESE,
                correctAnswer = item.romaji,
                hint = item.strokeTip.ifEmpty { "Listen closely, then try the quick check." }
            )
            val distractors = pool.filter { it.symbol != item.symbol }.shuffled().take(3)
            val options = (distractors + item).shuffled().map { it.romaji }
            exercises += Exercise(
                id = "char_${scriptType}_$idx",
                type = ExerciseType.MULTIPLE_CHOICE,
                tag = scriptType.uppercase(Locale.US),
                prompt = "Select the sound for this character",
                targetText = item.symbol,
                romaji = item.meaning,
                speakText = item.symbol,
                speakLocale = Locale.JAPANESE,
                options = options,
                correctAnswer = item.romaji,
                hint = item.strokeTip.ifEmpty { "Tap the speaker to hear it clearly!" }
            )
        }
        exercises += Exercise(
            id = "char_match_$scriptType",
            type = ExerciseType.MATCH_PAIRS,
            tag = "MATCH CHARACTERS",
            prompt = "Match each character to its sound",
            speakLocale = Locale.JAPANESE,
            pairs = picked.map { MatchPair(it.symbol, it.romaji, it.symbol) }
        )
        audio.playPop()
        _overlay.value = OverlayScreen.ActiveLesson(
            courseId = "japanese",
            sectionIndex = 0,
            unitIndex = 0,
            nodeIndex = 99,
            title = "${scriptType.replaceFirstChar { it.uppercase() }} Practice",
            exercises = exercises,
            xpReward = 15,
            isCharacterDrill = true,
            practicedChars = picked
        )
    }

    fun completeActiveLesson(
        lesson: OverlayScreen.ActiveLesson,
        accuracyPercent: Int
    ) {
        audio.playCelebration()
        _confettiTrigger.value++
        viewModelScope.launch {
            repo.recordLessonComplete(
                courseId = lesson.courseId,
                sectionIndex = lesson.sectionIndex,
                unitIndex = lesson.unitIndex,
                nodeIndex = lesson.nodeIndex,
                nodeTitle = lesson.title,
                xpEarned = lesson.xpReward,
                accuracyPercent = accuracyPercent,
                rewardGems = if (lesson.isCharacterDrill) 15 else 25,
                isCharacterDrill = lesson.isCharacterDrill,
                practicedSymbols = lesson.practicedChars.map { it.scriptType to it.symbol }
            )
            pushProfileToCloud()
            if (!lesson.isCharacterDrill) {
                val uid = signedInUserId?.takeIf { it.isNotBlank() }
                if (uid != null && cloudRepo != null) {
                    val key = "${lesson.courseId}_s${lesson.sectionIndex}_u${lesson.unitIndex}_n${lesson.nodeIndex}"
                    repo.getLessonProgressOnce(key)?.let { cloudRepo.upsertLessonProgress(uid, it) }
                }
            }
        }
    }

    fun tapCharacter(item: CharacterItem) {
        audio.speak(item.symbol, Locale.JAPANESE, slow = false)
        audio.hapticClick(false)
        viewModelScope.launch {
            repo.bumpCharacterTap(item.scriptType, item.symbol)
        }
    }

    fun claimQuest(questId: String) {
        viewModelScope.launch {
            val result = repo.claimQuestReward(questId)
            if (result != null) {
                audio.playCelebration()
                _confettiTrigger.value++
                pushProfileToCloud()
                showBanner("Quest claimed: +${result.first} Gems, +${result.second} XP!")
            }
        }
    }

    fun joinLeague() {
        audio.playCelebration()
        _confettiTrigger.value++
        viewModelScope.launch {
            repo.joinLeague()
            pushProfileToCloud()
            showBanner("Welcome to the Bronze Practice League!")
        }
    }

    fun toggleFeedLike(item: ActivityFeedEntity) {
        audio.playPop()
        viewModelScope.launch {
            repo.toggleFeedLike(item)
        }
    }

    fun updateProfileIdentity(name: String, colorHex: String, hat: String) {
        audio.playPop()
        viewModelScope.launch {
            repo.updateProfileIdentity(name, colorHex, hat)
            pushProfileToCloud()
            showBanner(if (signedInUserId != null) "Profile saved & synced!" else "Profile saved offline!")
        }
    }

    fun equipFreeCosmetic(item: CosmeticItem) {
        audio.playCelebration()
        viewModelScope.launch {
            repo.equipFreeCosmetic(item.id, item.kind, item.value)
            pushProfileToCloud()
            showBanner("Equipped ${item.name} — 100% Free!")
        }
    }

    fun updateSettings(sound: Boolean, haptics: Boolean, snowfall: Boolean) {
        viewModelScope.launch {
            repo.updateSettings(sound, haptics, snowfall)
            pushProfileToCloud()
        }
    }

    override fun onCleared() {
        super.onCleared()
        audio.release()
    }
}
