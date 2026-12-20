package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface PengoDao {
    @Query("SELECT * FROM user_profile WHERE id = 1")
    fun observeProfile(): Flow<UserProfileEntity?>

    @Query("SELECT * FROM user_profile WHERE id = 1")
    suspend fun getProfileOnce(): UserProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProfile(profile: UserProfileEntity)

    @Query("SELECT * FROM enrolled_courses ORDER BY lastPlayedAt DESC")
    fun observeEnrolledCourses(): Flow<List<EnrolledCourseEntity>>

    @Query("SELECT * FROM enrolled_courses ORDER BY lastPlayedAt DESC")
    suspend fun getAllEnrolledCoursesOnce(): List<EnrolledCourseEntity>

    @Query("SELECT * FROM enrolled_courses WHERE courseId = :courseId")
    suspend fun getEnrolledCourse(courseId: String): EnrolledCourseEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertEnrolledCourse(course: EnrolledCourseEntity)

    @Query("SELECT * FROM lesson_progress WHERE courseId = :courseId")
    fun observeLessonProgress(courseId: String): Flow<List<LessonProgressEntity>>

    @Query("SELECT * FROM lesson_progress")
    fun observeAllLessonProgress(): Flow<List<LessonProgressEntity>>

    @Query("SELECT * FROM lesson_progress")
    suspend fun getAllLessonProgressOnce(): List<LessonProgressEntity>

    @Query("SELECT * FROM lesson_progress WHERE lessonKey = :lessonKey")
    suspend fun getLessonProgress(lessonKey: String): LessonProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLessonProgress(progress: LessonProgressEntity)

    @Query("SELECT * FROM character_progress")
    fun observeAllCharacterProgress(): Flow<List<CharacterProgressEntity>>

    @Query("SELECT * FROM character_progress WHERE charKey = :charKey")
    suspend fun getCharacterProgress(charKey: String): CharacterProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCharacterProgress(progress: CharacterProgressEntity)

    @Query("SELECT * FROM quest_progress ORDER BY category DESC, questId ASC")
    fun observeQuests(): Flow<List<QuestProgressEntity>>

    @Query("SELECT * FROM quest_progress WHERE questId = :questId")
    suspend fun getQuest(questId: String): QuestProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertQuest(quest: QuestProgressEntity)

    @Query("SELECT * FROM activity_feed ORDER BY timestampMillis DESC LIMIT 60")
    fun observeFeed(): Flow<List<ActivityFeedEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFeedItem(item: ActivityFeedEntity)

    @Update
    suspend fun updateFeedItem(item: ActivityFeedEntity)

    @Query("SELECT COUNT(*) FROM activity_feed")
    suspend fun countFeedItems(): Int

    @Query("SELECT * FROM unlocked_cosmetics")
    fun observeCosmetics(): Flow<List<UnlockedCosmeticEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCosmetic(cosmetic: UnlockedCosmeticEntity)
}
