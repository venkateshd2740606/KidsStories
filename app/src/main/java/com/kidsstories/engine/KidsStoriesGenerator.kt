package com.kidsstories.engine

import com.kidsstories.domain.model.Difficulty
import com.kidsstories.domain.model.GenerationProfile
import com.kidsstories.domain.model.KidsStoriesLevel
import com.kidsstories.domain.model.Story

object KidsStoriesGenerator {

    fun generate(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty,
        generationProfile: GenerationProfile = GenerationProfile()
    ): KidsStoriesLevel {
        val story = selectStoryForLevel(levelNumber, generationProfile)
        return KidsStoriesLevel(
            seed = seed,
            levelNumber = levelNumber,
            difficulty = difficulty,
            stories = listOf(story),
            isEndless = difficulty == Difficulty.ENDLESS
        )
    }

    fun generateForChallenge(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty
    ): KidsStoriesLevel = generate(seed, levelNumber, difficulty)

    fun seedFromLevelNumber(levelNumber: Int, difficulty: Difficulty): Long {
        val difficultyOffset = difficulty.ordinal * 100_000L
        return levelNumber.toLong() * 9973L + difficultyOffset + 42L
    }

    fun formatShareText(seed: Long, levelNumber: Int, difficulty: Difficulty): String =
        "Kids Stories\nSeed: $seed\nLevel: $levelNumber\nDifficulty: ${difficulty.name}"

    fun selectStoryForLevel(
        levelNumber: Int,
        profile: GenerationProfile = GenerationProfile()
    ): Story {
        val bank = StoryBank.all
        val offset = profile.storySpreadModifier.coerceIn(-1, 2)
        val index = ((levelNumber - 1 + offset).coerceAtLeast(0)) % bank.size
        return bank[index]
    }
}
