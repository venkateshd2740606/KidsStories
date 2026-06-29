package com.kidsstories.multiplayer

import com.kidsstories.domain.model.KidsStoriesGame
import com.kidsstories.domain.model.Difficulty
import com.kidsstories.domain.model.MultiplayerMode
import com.kidsstories.domain.model.MultiplayerSession
import com.kidsstories.engine.KidsStoriesEngine
import com.kidsstories.engine.KidsStoriesGenerator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PuzzleBotSession @Inject constructor() {
    private val _session = MutableStateFlow<MultiplayerSession?>(null)
    val session: StateFlow<MultiplayerSession?> = _session.asStateFlow()

    private var playerGame: KidsStoriesGame? = null
    private var botGame: KidsStoriesGame? = null
    private var playerName = "You"
    private val botName = "AI Bot"

    fun start(player: String, difficulty: Difficulty, seed: Long = System.currentTimeMillis()) {
        playerName = player
        val level = KidsStoriesGenerator.generate(seed, 1, difficulty)
        val game = KidsStoriesEngine.createInitialGame(level)
        playerGame = game
        botGame = game
        _session.value = MultiplayerSession(
            mode = MultiplayerMode.SAME_DEVICE,
            localPlayerName = playerName,
            remotePlayerName = botName,
            activePlayerName = playerName,
            isActive = true,
            seed = seed,
            difficulty = difficulty
        )
    }

    fun getPlayerGame(): KidsStoriesGame? = playerGame

    fun applyPlayerNextLine(): KidsStoriesGame? {
        val game = playerGame ?: return null
        val updated = KidsStoriesEngine.nextLine(game)
        playerGame = updated
        botGame = updated
        return updated
    }

    fun applyBotMove(): KidsStoriesGame? {
        val game = botGame ?: return null
        if (!KidsStoriesEngine.canNextLine(game)) return game
        val updated = KidsStoriesEngine.nextLine(game)
        playerGame = updated
        botGame = updated
        return updated
    }

    fun onPlayerWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            localScore = session.localScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    fun onBotWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            remoteScore = session.remoteScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    private fun startNewRound(session: MultiplayerSession) {
        val newSeed = session.seed + session.localScore + session.remoteScore
        val level = KidsStoriesGenerator.generate(
            newSeed,
            session.localScore + session.remoteScore + 1,
            session.difficulty
        )
        val game = KidsStoriesEngine.createInitialGame(level)
        playerGame = game
        botGame = game
    }

    fun isBotThinking(): Boolean = false

    fun end() {
        _session.value = null
        playerGame = null
        botGame = null
    }
}
