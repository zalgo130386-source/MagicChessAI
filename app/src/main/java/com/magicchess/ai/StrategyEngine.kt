package com.magicchess.ai

data class GameState(
    val gold: Int,
    val level: Int,
    val health: Int,
    val round: Int
)

object StrategyEngine {
    fun decide(state: GameState): String {
        if (state.health <= 25) return "PRESERVE_HEALTH"
        if (state.gold >= 50) return "SAVE_GOLD"
        return "OBSERVE"
    }
}
