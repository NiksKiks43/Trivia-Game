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

        val score = intent.getIntExtra("score", 0)
        binding.tvLeaderboardScore.text = "Top Score: $score"
    }
}
