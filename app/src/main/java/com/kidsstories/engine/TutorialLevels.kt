package com.kidsstories.engine

import com.kidsstories.domain.model.Difficulty
import com.kidsstories.domain.model.KidsStoriesLevel

object TutorialLevels {

    val all: List<KidsStoriesLevel> = listOf(
        level1Twinkle(),
        level2BaaBaa(),
        level3JackAndJill(),
        level4HumptyDumpty(),
        level5RowYourBoat()
    )

    fun getTutorialLevel(index: Int): KidsStoriesLevel? = all.getOrNull(index)

    private fun level1Twinkle(): KidsStoriesLevel = KidsStoriesLevel(
        seed = 1,
        levelNumber = 1,
        difficulty = Difficulty.BEGINNER,
        isTutorial = true,
        stories = listOf(StoryBank.byId(1)!!)
    )

    private fun level2BaaBaa(): KidsStoriesLevel = KidsStoriesLevel(
        seed = 2,
        levelNumber = 2,
        difficulty = Difficulty.BEGINNER,
        isTutorial = true,
        stories = listOf(StoryBank.byId(2)!!)
    )

    private fun level3JackAndJill(): KidsStoriesLevel = KidsStoriesLevel(
        seed = 3,
        levelNumber = 3,
        difficulty = Difficulty.EASY,
        isTutorial = true,
        stories = listOf(StoryBank.byId(3)!!)
    )

    private fun level4HumptyDumpty(): KidsStoriesLevel = KidsStoriesLevel(
        seed = 4,
        levelNumber = 4,
        difficulty = Difficulty.EASY,
        isTutorial = true,
        stories = listOf(StoryBank.byId(4)!!)
    )

    private fun level5RowYourBoat(): KidsStoriesLevel = KidsStoriesLevel(
        seed = 5,
        levelNumber = 5,
        difficulty = Difficulty.MEDIUM,
        isTutorial = true,
        stories = listOf(StoryBank.byId(5)!!)
    )
}
