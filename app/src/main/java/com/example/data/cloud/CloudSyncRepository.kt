package com.example.data.cloud

import android.content.Context
import androidx.annotation.Keep
import com.example.R
import com.example.data.db.EnrolledCourseEntity
import com.example.data.db.LessonProgressEntity
import com.example.data.db.UserProfileEntity
import com.google.firebase.Firebase
import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

@Keep
@IgnoreExtraProperties
data class CloudUserProfile(
    val userId: String = "",
    val displayName: String = "Penguin",
    val handle: String = "@PENGUIN2026",
    val avatarColorHex: String = "#1CB0F6",
    val avatarHat: String = "none",
    val streakDays: Long = 0L,
    val lastActiveDate: String = "",
    val totalXp: Long = 0L,
    val gems: Long = 500L,
    val activeCourseId: String = "spanish",
    val dailyGoalXp: Long = 20L,
    val exercisesWithoutHints: Long = 0L,
    val leagueJoined: Boolean = false,
    val onboardingCompleted: Boolean = false,
    val soundEnabled: Boolean = true,
    val hapticsEnabled: Boolean = true,
    val snowfallEnabled: Boolean = true,
    val enrolledCourseIds: List<String> = emptyList(),
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CloudLessonProgress(
    val courseId: String = "",
    val sectionIndex: Long = 0L,
    val unitIndex: Long = 0L,
    val nodeIndex: Long = 0L,
    val completedCount: Long = 0L,
    val bestAccuracy: Long = 0L,
    val stars: Long = 0L,
    val legendary: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

/**
 * Cloud synchronization repository for Google-authenticated users ONLY.
 * Guest mode never instantiates or calls this repository.
 */
class CloudSyncRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String {
        val uid = auth.currentUser?.uid
        if (uid.isNullOrBlank()) {
            throw IllegalStateException("User must be signed in with Google before accessing Firestore.")
        }
        return uid
    }

    fun observeProfile(userId: String): Flow<CloudUserProfile?> = flow {
        val uid = requireUserId()
        check(uid == userId) { "Signed-in user mismatch." }
        val docRef = db.collection("users").document(uid)
        emitAll(
            docRef.snapshots()
                .map { snapshot ->
                    snapshot.toObject(
                        CloudUserProfile::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val fsError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (fsError == null && error is CancellationException) throw error
                    val toLog = fsError ?: (error as? Exception)
                    if (toLog != null && auth.currentUser?.uid == uid) {
                        handleFirestoreError(toLog, OperationType.GET, docRef.path)
                    }
                    throw error
                }
        )
    }

    suspend fun fetchProfileOnce(userId: String): Result<CloudUserProfile?> {
        var path = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Signed-in user mismatch." }
            val docRef = db.collection("users").document(uid)
            path = docRef.path
            val snap = docRef.get().await()
            val profile = snap.toObject(
                CloudUserProfile::class.java,
                DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
            )
            Result.success(profile)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.GET, path)
            Result.failure(e)
        }
    }

    suspend fun fetchLessonProgressOnce(userId: String): Result<Map<String, CloudLessonProgress>> {
        val path = "users/$userId/lesson_progress"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Signed-in user mismatch." }
            val snap = db.collection("users").document(uid).collection("lesson_progress").get().await()
            val map = snap.documents.mapNotNull { doc ->
                val obj = doc.toObject(
                    CloudLessonProgress::class.java,
                    DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                ) ?: return@mapNotNull null
                doc.id to obj
            }.toMap()
            Result.success(map)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.LIST, path)
            Result.failure(e)
        }
    }

    suspend fun upsertProfile(
        userId: String,
        local: UserProfileEntity,
        enrolledCourses: List<EnrolledCourseEntity>
    ): Result<Unit> {
        val path = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Signed-in user mismatch." }
            val docRef = db.collection("users").document(uid)
            val existing = docRef.get().await()

            val safeName = local.displayName.trim().ifBlank { "Penguin" }.take(40)
            val safeHandle = local.handle.trim().ifBlank { "@PENGUIN2026" }.take(40)
            val safeColor = local.avatarColorHex.trim().ifBlank { "#1CB0F6" }.take(10)
            val safeHat = local.avatarHat.trim().ifBlank { "none" }.take(24)
            val safeCourseId = local.activeCourseId.trim().ifBlank { "spanish" }.take(40)
            val safeDate = local.lastActiveDate.trim().take(16)
            val courseIds = enrolledCourses.map { it.courseId }.distinct().take(60)

            if (existing.exists()) {
                docRef.update(
                    mapOf(
                        "displayName" to safeName,
                        "handle" to safeHandle,
                        "avatarColorHex" to safeColor,
                        "avatarHat" to safeHat,
                        "streakDays" to local.streakDays.coerceIn(0, 100000),
                        "lastActiveDate" to safeDate,
                        "totalXp" to local.totalXp.coerceIn(0, 10000000),
                        "gems" to local.gems.coerceIn(0, 10000000),
                        "activeCourseId" to safeCourseId,
                        "dailyGoalXp" to local.dailyGoalXp.coerceIn(5, 200),
                        "exercisesWithoutHints" to local.exercisesWithoutHints.coerceIn(0, 10000000),
                        "leagueJoined" to local.leagueJoined,
                        "onboardingCompleted" to local.onboardingCompleted,
                        "soundEnabled" to local.soundEnabled,
                        "hapticsEnabled" to local.hapticsEnabled,
                        "snowfallEnabled" to local.snowfallEnabled,
                        "enrolledCourseIds" to courseIds,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                docRef.set(
                    mapOf(
                        "userId" to uid,
                        "displayName" to safeName,
                        "handle" to safeHandle,
                        "avatarColorHex" to safeColor,
                        "avatarHat" to safeHat,
                        "streakDays" to local.streakDays.coerceIn(0, 100000),
                        "lastActiveDate" to safeDate,
                        "totalXp" to local.totalXp.coerceIn(0, 10000000),
                        "gems" to local.gems.coerceIn(0, 10000000),
                        "activeCourseId" to safeCourseId,
                        "dailyGoalXp" to local.dailyGoalXp.coerceIn(5, 200),
                        "exercisesWithoutHints" to local.exercisesWithoutHints.coerceIn(0, 10000000),
                        "leagueJoined" to local.leagueJoined,
                        "onboardingCompleted" to local.onboardingCompleted,
                        "soundEnabled" to local.soundEnabled,
                        "hapticsEnabled" to local.hapticsEnabled,
                        "snowfallEnabled" to local.snowfallEnabled,
                        "enrolledCourseIds" to courseIds,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }

    suspend fun upsertLessonProgress(userId: String, progress: LessonProgressEntity): Result<Unit> {
        val safeKey = progress.lessonKey.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").take(128)
        val path = "users/$userId/lesson_progress/$safeKey"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Signed-in user mismatch." }
            require(safeKey.isNotBlank()) { "Lesson key must not be blank." }
            val docRef = db.collection("users").document(uid)
                .collection("lesson_progress").document(safeKey)
            val existing = docRef.get().await()
            if (existing.exists()) {
                docRef.update(
                    mapOf(
                        "completedCount" to progress.completedCount.coerceIn(0, 100000),
                        "bestAccuracy" to progress.bestAccuracy.coerceIn(0, 100),
                        "stars" to progress.stars.coerceIn(0, 3),
                        "legendary" to progress.isLegendary,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                docRef.set(
                    mapOf(
                        "courseId" to progress.courseId.trim().ifBlank { "spanish" }.take(40),
                        "sectionIndex" to progress.sectionIndex.coerceIn(0, 100),
                        "unitIndex" to progress.unitIndex.coerceIn(0, 100),
                        "nodeIndex" to progress.nodeIndex.coerceIn(0, 200),
                        "completedCount" to progress.completedCount.coerceIn(0, 100000),
                        "bestAccuracy" to progress.bestAccuracy.coerceIn(0, 100),
                        "stars" to progress.stars.coerceIn(0, 3),
                        "legendary" to progress.isLegendary,
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, path)
            Result.failure(e)
        }
    }
}
