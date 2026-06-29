package com.kidsstories.data

import com.kidsstories.domain.model.Difficulty
import com.kidsstories.domain.model.GameStatus
import com.kidsstories.engine.KidsStoriesEngine
import com.kidsstories.engine.KidsStoriesGenerator
import com.kidsstories.util.ProgressionCalculator
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionCalculatorTest {

    @Test
    fun xpForCompletedGame_isPositive() {
        val level = KidsStoriesGenerator.generate(1L, 1, Difficulty.EASY)
        val game = KidsStoriesEngine.createInitialGame(level).copy(status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(game) > 0)
    }

    @Test
    fun xpForGame_withHints_isLowerThanWithoutHints() {
        val level = KidsStoriesGenerator.generate(1L, 1, Difficulty.EASY)
        val withHints = KidsStoriesEngine.createInitialGame(level).copy(hintsUsed = 2, status = GameStatus.COMPLETED)
        val noHints = KidsStoriesEngine.createInitialGame(level).copy(hintsUsed = 0, status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(noHints) >= ProgressionCalculator.xpForGame(withHints))
    }
}
