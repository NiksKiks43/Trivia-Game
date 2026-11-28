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

        // Set "Game Over!" in red
        binding.tvGameOver.setTextColor(ContextCompat.getColor(this, android.R.color.holo_red_dark))
        binding.tvGameOver.text = "Game Over!"

        // Display final score
        binding.tvFinalScore.text = "Your Score: $score"

        // Try Again button returns to main menu
        binding.btnTryAgain.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()
        }
    }
}
