package com.example.triviagameph

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.triviagameph.databinding.ActivityGameOverBinding

class GameOverActivity : AppCompatActivity() {

    private lateinit var binding: ActivityGameOverBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGameOverBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val score = intent.getIntExtra("score", 0)
        val username = intent.getStringExtra("username") ?: "Player"

      
        if (savedInstanceState == null) {
            ScoreStorage.saveScore(this, username, score)
        }

        
        binding.tvGameOver.setTextColor(ContextCompat.getColor(this, android.R.color.holo_red_dark))
        binding.tvGameOver.text = "Game Over!"

        binding.tvFinalScore.text = "Your Score: $score"

        binding.btnTryAgain.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()
        }
    }
}
