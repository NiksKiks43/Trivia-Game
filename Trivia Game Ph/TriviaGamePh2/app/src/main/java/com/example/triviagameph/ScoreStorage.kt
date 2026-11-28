package com.example.triviagameph

import android.content.Context

object ScoreStorage {
    
    private const val PREFS_NAME = "leaderboard"
    private const val KEY_SCORES = "scores"

    fun saveScore(context: Context, username: String, score: Int) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val existing = prefs.getStringSet(KEY_SCORES, emptySet())!!.toMutableSet()
        val name = username.ifBlank { "Player" }.replace(":", "")
        
        existing.add("$name:$score:${System.currentTimeMillis()}")
        prefs.edit().putStringSet(KEY_SCORES, existing).apply()
    }

    fun getScores(context: Context): List<Pair<String, Int>> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val set = prefs.getStringSet(KEY_SCORES, emptySet()) ?: return emptyList()

        return set.mapNotNull {
            val parts = it.split(":")
            val score = parts.getOrNull(1)?.toIntOrNull()
            if (parts.size >= 2 && score != null) Pair(parts[0], score) else null
        }.sortedByDescending { it.second }
    }
}
