package com.example

import android.app.Application
import android.graphics.Color as AndroidColor
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.data.cloud.CloudSyncRepository
import com.example.data.cloud.GuestSessionStore
import com.example.data.cloud.PengoSession
import com.example.data.cloud.attemptAutoSignIn
import com.example.data.cloud.signOutGoogle
import com.example.data.content.CourseCatalog
import com.example.data.content.JapaneseContent
import com.example.data.model.AppTab
import com.example.data.model.OverlayScreen
import com.example.ui.components.ConfettiBurst
import com.example.ui.components.PengoBottomNavBar
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.CharactersScreen
import com.example.ui.screens.ChessBotArenaScreen
import com.example.ui.screens.CoursePickerScreen
import com.example.ui.screens.FeedScreen
import com.example.ui.screens.LeaguesScreen
import com.example.ui.screens.LearnScreen
import com.example.ui.screens.LessonScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.QuestsScreen
import com.example.ui.screens.SectionsScreen
import com.example.ui.screens.ShopScreen
import com.example.ui.screens.SpeedBlitzScreen
import com.example.ui.screens.UnitGuidebookScreen
import com.example.ui.theme.PengoBg
import com.example.ui.theme.PengoBlue
import com.example.ui.theme.PengoSurface
import com.example.ui.theme.PengoTheme
import com.example.ui.viewmodel.PengoViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(AndroidColor.parseColor("#0F181D"))
        )
        setContent {
            PengoTheme {
                PengoSessionGate()
            }
        }
    }
}

@Composable
fun PengoSessionGate() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }
    val guestStore = remember(context) { GuestSessionStore(context) }

    var firebaseUser by remember { mutableStateOf(Firebase.auth.currentUser) }
    var isGuest by remember { mutableStateOf(guestStore.isGuestActive) }
    var autoSignInChecked by remember { mutableStateOf(firebaseUser != null || isGuest) }

    DisposableEffect(Unit) {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            firebaseUser = auth.currentUser
            if (auth.currentUser != null) {
                isGuest = false
                guestStore.isGuestActive = false
            }
        }
        Firebase.auth.addAuthStateListener(listener)
        onDispose { Firebase.auth.removeAuthStateListener(listener) }
    }

    LaunchedEffect(Unit) {
        if (!autoSignInChecked) {
            attemptAutoSignIn(
                context = context,
                credentialManager = credentialManager,
                scope = scope,
                onAuthSuccess = { user ->
                    firebaseUser = user
                    autoSignInChecked = true
                },
                onUnauthenticated = {
                    autoSignInChecked = true
                }
            )
        }
    }

    val session: PengoSession = when {
        firebaseUser != null -> PengoSession.GoogleUser(firebaseUser!!)
        isGuest -> PengoSession.Guest
        else -> PengoSession.NeedsAuth
    }

    if (!autoSignInChecked) {
        Box(modifier = Modifier.fillMaxSize().background(PengoBg))
        return
    }

    AnimatedContent(
        targetState = session,
        transitionSpec = {
            (fadeIn(tween(320)) + scaleIn(initialScale = 0.96f, animationSpec = spring(stiffness = Spring.StiffnessMediumLow))) togetherWith
                (fadeOut(tween(220)) + scaleOut(targetScale = 1.03f))
        },
        label = "session_gate"
    ) { activeSession ->
        when (activeSession) {
            PengoSession.NeedsAuth -> AuthScreen(
                onGoogleAuthSuccess = { user ->
                    isGuest = false
                    guestStore.isGuestActive = false
                    firebaseUser = user
                },
                onContinueAsGuest = {
                    guestStore.isGuestActive = true
                    isGuest = true
                }
            )
            PengoSession.Guest -> key("guest") {
                val vm: PengoViewModel = viewModel(
                    key = "guest",
                    factory = viewModelFactory {
                        initializer {
                            val app = checkNotNull(this[APPLICATION_KEY]) {
                                "APPLICATION_KEY missing"
                            } as Application
                            PengoViewModel(
                                application = app,
                                cloudRepo = null,
                                signedInUserId = null,
                                signedInEmail = null,
                                signedInDisplayName = null
                            )
                        }
                    }
                )
                PengoRootApp(
                    vm = vm,
                    onGoogleAuthSuccess = { user ->
                        isGuest = false
                        guestStore.isGuestActive = false
                        firebaseUser = user
                    },
                    onSignOut = {
                        guestStore.isGuestActive = false
                        isGuest = false
                    }
                )
            }
            is PengoSession.GoogleUser -> key(activeSession.uid) {
                val uid = activeSession.uid
                val email = activeSession.user.email
                val displayName = activeSession.user.displayName
                val vm: PengoViewModel = viewModel(
                    key = "google_$uid",
                    factory = viewModelFactory {
                        initializer {
                            val app = checkNotNull(this[APPLICATION_KEY]) {
                                "APPLICATION_KEY missing"
                            } as Application
                            val dbId = app.getString(R.string.firestore_database_id)
                            val firestore = FirebaseFirestore.getInstance(dbId)
                            PengoViewModel(
                                application = app,
                                cloudRepo = CloudSyncRepository(firestore),
                                signedInUserId = uid,
                                signedInEmail = email,
                                signedInDisplayName = displayName
                            )
                        }
                    }
                )
                PengoRootApp(
                    vm = vm,
                    onGoogleAuthSuccess = { user -> firebaseUser = user },
                    onSignOut = {
                        signOutGoogle(
                            credentialManager = credentialManager,
                            scope = scope,
                            onComplete = {
                                guestStore.isGuestActive = false
                                isGuest = false
                                firebaseUser = null
                            }
                        )
                    }
                )
            }
        }
    }
}

@Composable
fun PengoRootApp(
    vm: PengoViewModel,
    onGoogleAuthSuccess: (com.google.firebase.auth.FirebaseUser) -> Unit,
    onSignOut: () -> Unit
) {
    val profileLoaded by vm.profileLoaded.collectAsStateWithLifecycle()
    val profile by vm.profile.collectAsStateWithLifecycle()
    val syncStatus by vm.cloudSyncStatus.collectAsStateWithLifecycle()
    val enrolledCourses by vm.enrolledCourses.collectAsStateWithLifecycle()
    val lessonProgressMap by vm.lessonProgressMap.collectAsStateWithLifecycle()
    val characterProgressMap by vm.characterProgressMap.collectAsStateWithLifecycle()
    val quests by vm.quests.collectAsStateWithLifecycle()
    val feed by vm.feed.collectAsStateWithLifecycle()
    val currentTab by vm.currentTab.collectAsStateWithLifecycle()
    val overlay by vm.overlay.collectAsStateWithLifecycle()
    val courseSwitcherOpen by vm.courseSwitcherOpen.collectAsStateWithLifecycle()
    val bannerMessage by vm.bannerMessage.collectAsStateWithLifecycle()
    val confettiTrigger by vm.confettiTrigger.collectAsStateWithLifecycle()

    if (!profileLoaded) {
        Box(modifier = Modifier.fillMaxSize().background(PengoBg))
        return
    }

    if (!profile.onboardingCompleted) {
        OnboardingScreen(onFinish = vm::completeOnboarding)
        return
    }

    val activeCourse = CourseCatalog.byId(profile.activeCourseId)
    val activeEnrollment = enrolledCourses.firstOrNull { it.courseId == activeCourse.id }
    val currentSectionIdx = (activeEnrollment?.currentSectionIndex ?: 0).coerceIn(0, activeCourse.sections.lastIndex)
    val hasClaimableQuest = quests.any { !it.isClaimed && it.currentCount >= it.targetCount }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PengoBg)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                AnimatedContent(
                    targetState = currentTab,
                    transitionSpec = {
                        val forward = targetState.ordinal >= initialState.ordinal
                        (slideInHorizontally(spring(dampingRatio = 0.85f, stiffness = Spring.StiffnessMediumLow)) {
                            if (forward) it / 8 else -it / 8
                        } + fadeIn(tween(200))) togetherWith
                            (slideOutHorizontally(tween(150)) {
                                if (forward) -it / 10 else it / 10
                            } + fadeOut(tween(150)))
                    },
                    label = "tab_content"
                ) { tab ->
                    when (tab) {
                        AppTab.LEARN -> LearnScreen(
                            profile = profile,
                            course = activeCourse,
                            enrolledCourses = enrolledCourses,
                            lessonProgressMap = lessonProgressMap,
                            courseSwitcherOpen = courseSwitcherOpen,
                            onToggleCourseSwitcher = vm::toggleCourseSwitcher,
                            onSwitchCourse = vm::switchCourse,
                            onOpenCoursePicker = vm::openCoursePicker,
                            onOpenProfile = { vm.selectTab(AppTab.PROFILE) },
                            onOpenSections = vm::openSections,
                            onOpenGuidebook = { unit -> vm.openGuidebook(unit, activeCourse.id) },
                            onOpenNode = { sIdx, uIdx, node -> vm.startNodeLesson(activeCourse.id, sIdx, uIdx, node) },
                            onOpenShop = vm::openShop,
                            onOpenChessBots = vm::openChessBots,
                            onOpenSpeedBlitz = { vm.openSpeedBlitz(activeCourse.id) }
                        )
                        AppTab.QUESTS -> QuestsScreen(
                            quests = quests,
                            gems = profile.gems,
                            onClaimQuest = vm::claimQuest,
                            onStartPractice = {
                                if (activeCourse.id == "japanese") {
                                    vm.startCharacterDrill("hiragana", JapaneseContent.hiragana.take(15))
                                } else {
                                    vm.selectTab(AppTab.LEARN)
                                }
                            }
                        )
                        AppTab.LEAGUES -> LeaguesScreen(
                            profile = profile,
                            onJoinLeague = vm::joinLeague
                        )
                        AppTab.CHARACTERS -> CharactersScreen(
                            course = activeCourse,
                            characterProgressMap = characterProgressMap,
                            audio = vm.audio,
                            onTapCharacter = vm::tapCharacter,
                            onStartCharacterDrill = vm::startCharacterDrill
                        )
                        AppTab.FEED -> FeedScreen(
                            profile = profile,
                            feed = feed,
                            onToggleLike = vm::toggleFeedLike,
                            onOpenCourses = vm::openCoursePicker
                        )
                        AppTab.PROFILE -> ProfileScreen(
                            profile = profile,
                            enrolledCourses = enrolledCourses,
                            onOpenShop = vm::openShop,
                            onOpenCharacters = { vm.selectTab(AppTab.CHARACTERS) },
                            onSaveIdentity = vm::updateProfileIdentity,
                            onUpdateSettings = vm::updateSettings,
                            onReplayWelcome = vm::replayWelcome,
                            signedInEmail = vm.signedInEmail,
                            syncStatus = syncStatus,
                            onGoogleAuthSuccess = onGoogleAuthSuccess,
                            onSyncNow = vm::syncNow,
                            onSignOut = onSignOut,
                            onAuthError = vm::showBanner
                        )
                    }
                }
            }

            PengoBottomNavBar(
                currentTab = currentTab,
                onSelectTab = vm::selectTab,
                hasClaimableQuest = hasClaimableQuest,
                isJapaneseCourse = activeCourse.id == "japanese"
            )
        }

        // Full-Screen Modal Overlays with smooth spring rise
        AnimatedVisibility(
            visible = overlay !is OverlayScreen.None,
            enter = slideInVertically(spring(dampingRatio = 0.8f, stiffness = Spring.StiffnessMediumLow)) { it / 2 } + fadeIn(tween(220)),
            exit = slideOutVertically(tween(200)) { it / 2 } + fadeOut(tween(180))
        ) {
            when (val activeOverlay = overlay) {
                OverlayScreen.None -> Unit
                OverlayScreen.Sections -> SectionsScreen(
                    course = activeCourse,
                    currentSectionIndex = currentSectionIdx,
                    onJumpToSection = vm::jumpToSection,
                    onClose = vm::closeOverlay
                )
                OverlayScreen.CoursePicker -> CoursePickerScreen(
                    activeCourseId = activeCourse.id,
                    onSelectCourse = vm::switchCourse,
                    onClose = vm::closeOverlay
                )
                OverlayScreen.Shop -> ShopScreen(
                    profile = profile,
                    onEquip = vm::equipFreeCosmetic,
                    onClose = vm::closeOverlay
                )
                is OverlayScreen.UnitGuidebook -> UnitGuidebookScreen(
                    unit = activeOverlay.unit,
                    courseId = activeOverlay.courseId,
                    audio = vm.audio,
                    onClose = vm::closeOverlay
                )
                is OverlayScreen.ActiveLesson -> key(
                    activeOverlay.courseId,
                    activeOverlay.sectionIndex,
                    activeOverlay.unitIndex,
                    activeOverlay.nodeIndex,
                    activeOverlay.title
                ) {
                    LessonScreen(
                        lesson = activeOverlay,
                        avatarHat = profile.avatarHat,
                        audio = vm.audio,
                        onComplete = { accuracy -> vm.completeActiveLesson(activeOverlay, accuracy) },
                        onClose = vm::closeOverlay
                    )
                }
                OverlayScreen.ChessBotArena -> ChessBotArenaScreen(
                    audio = vm.audio,
                    onWinXp = vm::awardBonusXp,
                    onClose = vm::closeOverlay
                )
                is OverlayScreen.SpeedBlitz -> SpeedBlitzScreen(
                    courseId = activeOverlay.courseId,
                    audio = vm.audio,
                    onCompleteXp = vm::awardBonusXp,
                    onClose = vm::closeOverlay
                )
            }
        }

        if (confettiTrigger > 0) {
            ConfettiBurst(triggerKey = confettiTrigger)
        }

        // Floating reward/status toast banner docked cleanly above bottom controls (never overlaps lesson header!)
        AnimatedVisibility(
            visible = bannerMessage != null,
            enter = slideInVertically(spring(dampingRatio = 0.62f, stiffness = Spring.StiffnessMedium)) { it } + fadeIn(),
            exit = slideOutVertically(tween(180)) { it } + fadeOut(),
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = if (overlay is OverlayScreen.None) 84.dp else 96.dp, start = 20.dp, end = 20.dp)
        ) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(PengoSurface.copy(alpha = 0.97f))
                    .border(1.5.dp, PengoBlue.copy(alpha = 0.72f), RoundedCornerShape(16.dp))
                    .padding(horizontal = 18.dp, vertical = 10.dp)
            ) {
                Text(
                    text = bannerMessage.orEmpty(),
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}
