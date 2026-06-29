package com.kidsstories.domain.repository

import com.kidsstories.domain.model.Achievement
import com.kidsstories.domain.model.ChallengeRecord
import com.kidsstories.domain.model.ChallengeType
import com.kidsstories.domain.model.KidsStoriesGame
import com.kidsstories.domain.model.KidsStoriesLevel
import com.kidsstories.domain.model.Difficulty
import com.kidsstories.domain.model.EconomyState
import com.kidsstories.domain.model.PuzzleProfile
import com.kidsstories.domain.model.UserStats
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun createNewGame(difficulty: Difficulty, levelNumber: Int): KidsStoriesGame
    suspend fun createGameFromSeed(seed: Long, levelNumber: Int, difficulty: Difficulty): KidsStoriesGame
    suspend fun createTutorialGame(tutorialIndex: Int): KidsStoriesGame?
    suspend fun createEndlessGame(wave: Int): KidsStoriesGame
    suspend fun saveGame(game: KidsStoriesGame): Long
    suspend fun getGame(gameId: Long): KidsStoriesGame?
    suspend fun getInProgressGame(): KidsStoriesGame?
    fun observeInProgressGame(): Flow<KidsStoriesGame?>
    suspend fun completeGame(game: KidsStoriesGame): KidsStoriesGame
    suspend fun abandonGame(gameId: Long)
    suspend fun getLevel(seed: Long, levelNumber: Int, difficulty: Difficulty): KidsStoriesLevel
}

interface ChallengeRepository {
    suspend fun getChallenge(type: ChallengeType, key: String): ChallengeRecord?
    suspend fun createChallenge(type: ChallengeType, key: String, difficulty: Difficulty): ChallengeRecord
    suspend fun resolveActiveChallenge(type: ChallengeType): ChallengeRecord
    fun observeActiveChallenge(type: ChallengeType): Flow<ChallengeRecord?>
    suspend fun completeChallenge(record: ChallengeRecord, timeSeconds: Long, moves: Int): ChallengeRecord
    fun observeChallengeHistory(type: ChallengeType): Flow<List<ChallengeRecord>>
    suspend fun getCurrentStreak(type: ChallengeType): Int
    suspend fun getChallengeGame(record: ChallengeRecord): KidsStoriesGame
}

interface ProgressionRepository {
    fun observeStats(): Flow<UserStats>
    suspend fun getStats(): UserStats
    suspend fun updateStatsAfterGame(game: KidsStoriesGame)
    suspend fun grantChallengeRewards(rewardCoins: Int, rewardXp: Int)
    fun observePuzzleProfile(): Flow<PuzzleProfile>
    suspend fun getPuzzleProfile(): PuzzleProfile
    fun observeAchievements(): Flow<List<Achievement>>
    suspend fun checkAndUnlockAchievements(
        game: KidsStoriesGame,
        sameDevicePlayed: Boolean = false
    ): List<Achievement>
    fun observeEconomy(): Flow<EconomyState>
    suspend fun getEconomy(): EconomyState
    suspend fun spendCoins(amount: Int): Boolean
    suspend fun earnCoins(amount: Int)
    suspend fun unlockTheme(themeId: String): Boolean
}

interface PreferencesRepository {
    fun getUserPreferences(): Flow<com.kidsstories.domain.model.UserPreferences>
    suspend fun updatePreferences(transform: (com.kidsstories.domain.model.UserPreferences) -> com.kidsstories.domain.model.UserPreferences)
    suspend fun getCampaignLevel(difficulty: Difficulty): Int
    suspend fun advanceCampaignLevel(difficulty: Difficulty): Int
}
