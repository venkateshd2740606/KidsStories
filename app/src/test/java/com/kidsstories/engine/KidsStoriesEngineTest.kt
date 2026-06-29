package com.kidsstories.engine

import com.kidsstories.domain.model.Difficulty
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class KidsStoriesEngineTest {

    @Test
    fun tutorialLevel_isValid() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        assertTrue(KidsStoriesEngine.validateLevel(level))
    }

    @Test
    fun nextLine_advancesThroughStory() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsStoriesEngine.createInitialGame(level)
        assertEquals(0, game.currentLineIndex)
        game = KidsStoriesEngine.nextLine(game)
        assertEquals(1, game.currentLineIndex)
        assertEquals(1, game.moves)
    }

    @Test
    fun nextLine_onLastLine_completesGame() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsStoriesEngine.createInitialGame(level)
        val lineCount = level.stories.first().lines.size
        repeat(lineCount) {
            game = KidsStoriesEngine.nextLine(game)
        }
        assertTrue(KidsStoriesEngine.isWon(game))
        assertTrue(game.isCompleted)
        assertEquals(lineCount, game.moves)
    }

    @Test
    fun generatedLevel_isValid() {
        val level = KidsStoriesGenerator.generate(12345L, 1, Difficulty.EASY)
        assertTrue(KidsStoriesEngine.validateLevel(level))
        assertEquals(1, level.stories.size)
    }

    @Test
    fun generator_sameSeed_producesSameStory() {
        val a = KidsStoriesGenerator.generate(999L, 5, Difficulty.MEDIUM)
        val b = KidsStoriesGenerator.generate(999L, 5, Difficulty.MEDIUM)
        assertEquals(a.stories.first().id, b.stories.first().id)
    }

    @Test
    fun generator_cyclesStoriesByLevelNumber() {
        val level1 = KidsStoriesGenerator.generate(1L, 1, Difficulty.EASY)
        val level16 = KidsStoriesGenerator.generate(2L, 16, Difficulty.EASY)
        assertEquals(level1.stories.first().id, level16.stories.first().id)
    }

    @Test
    fun applyHint_advancesLine() {
        val level = KidsStoriesGenerator.generate(42L, 1, Difficulty.EASY)
        val game = KidsStoriesEngine.createInitialGame(level)
        assertTrue(KidsStoriesEngine.canApplyHint(game))
        val updated = KidsStoriesEngine.applyHint(game)
        assertEquals(1, updated.hintsUsed)
        assertEquals(1, updated.currentLineIndex)
    }

    @Test
    fun p2pMoveFormat_roundTrips() {
        val payload = KidsStoriesEngine.formatP2PMove(2, 3)
        assertEquals("line:2:3", payload)
        val parsed = KidsStoriesEngine.parseP2PMove(payload)
        assertNotNull(parsed)
        assertEquals(2, parsed!!.first)
        assertEquals(3, parsed.second)
    }

    @Test
    fun storyBank_has15Stories() {
        assertEquals(15, StoryBank.all.size)
    }

    @Test
    fun prevLine_goesBack() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsStoriesEngine.createInitialGame(level)
        game = KidsStoriesEngine.nextLine(game)
        game = KidsStoriesEngine.prevLine(game)
        assertEquals(0, game.currentLineIndex)
    }

    @Test
    fun optimalMoveCount_equalsLineCount() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        val game = KidsStoriesEngine.createInitialGame(level)
        assertEquals(level.totalLines, KidsStoriesEngine.optimalMoveCount(game))
    }
}
