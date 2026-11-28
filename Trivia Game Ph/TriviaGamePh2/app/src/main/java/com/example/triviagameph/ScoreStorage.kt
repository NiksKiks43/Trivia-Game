package com.example.triviagameph

import android.content.Context

object ScoreStorage {
    fun saveScore(context: Context, username: String, score: Int) {
        val prefs = context.getSharedPreferences("leaderboard", Context.MODE_PRIVATE)
        val editor = prefs.edit()
        val existing = prefs.getStringSet("scores", mutableSetOf())!!.toMutableSet()
        existing.add("$username:$score")
        editor.putStringSet("scores", existing)
        editor.apply()
    }

    fun getScores(context: Context): List<Pair<String, Int>> {
        val prefs = context.getSharedPreferences("Leaderboard", Context.MODE_PRIVATE)
        val set = prefs.getStringSet("scores", setOf()) ?: return emptyList()

        return set.mapNotNull {
            val parts = it.split(":")
            if (parts.size == 2) {
                val name = parts[0]
                val score = parts[1].toIntOrNull()
                if (score != null) Pair(name, score) else null
            } else null
        }.sortedByDescending { it.second }
    }
}