package com.example.triviagameph

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.triviagameph.databinding.ActivityLeaderboardBinding

class LeaderboardActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLeaderboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLeaderboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Read the saved scores and show the top 5
        val topScores = ScoreStorage.getScores(this).take(5)

        binding.tvLeaderboardScore.text = if (topScores.isEmpty()) {
            "No scores yet. Play a game!"
        } else {
            topScores.mapIndexed { i, (name, score) -> "${i + 1}. $name - $score" }
                .joinToString("\n")
        }
    }
}
