package com.example.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        UserProfileEntity::class,
        EnrolledCourseEntity::class,
        LessonProgressEntity::class,
        CharacterProgressEntity::class,
        QuestProgressEntity::class,
        ActivityFeedEntity::class,
        UnlockedCosmeticEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class PengoDatabase : RoomDatabase() {
    abstract fun dao(): PengoDao

    companion object {
        @Volatile
        private var INSTANCE: PengoDatabase? = null

        fun getInstance(context: Context): PengoDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    PengoDatabase::class.java,
                    "pengo_offline.db"
                )
                    .fallbackToDestructiveMigration(true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
