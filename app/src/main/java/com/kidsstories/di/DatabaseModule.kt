package com.kidsstories.di

import android.content.Context
import androidx.room.Room
import com.kidsstories.data.local.database.KidsStoriesDatabase
import com.kidsstories.data.local.database.dao.AchievementDao
import com.kidsstories.data.local.database.dao.ChallengeDao
import com.kidsstories.data.local.database.dao.EconomyDao
import com.kidsstories.data.local.database.dao.GameDao
import com.kidsstories.data.local.database.dao.ProfileDao
import com.kidsstories.data.local.database.dao.StatsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): KidsStoriesDatabase =
        Room.databaseBuilder(context, KidsStoriesDatabase::class.java, "kidsstories.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideGameDao(db: KidsStoriesDatabase): GameDao = db.gameDao()
    @Provides fun provideStatsDao(db: KidsStoriesDatabase): StatsDao = db.statsDao()
    @Provides fun provideAchievementDao(db: KidsStoriesDatabase): AchievementDao = db.achievementDao()
    @Provides fun provideChallengeDao(db: KidsStoriesDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideEconomyDao(db: KidsStoriesDatabase): EconomyDao = db.economyDao()
    @Provides fun provideProfileDao(db: KidsStoriesDatabase): ProfileDao = db.profileDao()
}
