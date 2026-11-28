package com.example.triviagameph

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Toast
import android.graphics.Color
import android.view.View
import android.os.Handler
import android.os.Looper
import androidx.core.content.ContextCompat
import androidx.appcompat.app.AppCompatActivity
import com.example.triviagameph.databinding.ActivityGameBinding

class GameActivity : AppCompatActivity() {

    private lateinit var binding: ActivityGameBinding
    private lateinit var questionList: List<Question>
    private var questionIndex = 0
    private var score = 0
    private var lives = 3
    private var level = 1
    private var usedLastChance = false
    private var timer: CountDownTimer? = null
    private var timeLeftInMillis: Long = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGameBinding.inflate(layoutInflater)
        setContentView(binding.root)

        questionList = QuestionData.getQuestions(level)
        loadQuestion()

        binding.btnOption1.setOnClickListener { checkAnswer(binding.btnOption1.text.toString()) }
        binding.btnOption2.setOnClickListener { checkAnswer(binding.btnOption2.text.toString()) }
        binding.btnOption3.setOnClickListener { checkAnswer(binding.btnOption3.text.toString()) }
    }

    private fun loadQuestion() {
        if (questionIndex >= questionList.size) {
            level++
            if (level > 10) {
                gameOver()
                return
            }
            questionList = QuestionData.getQuestions(level)
            questionIndex = 0
        }

        val question = questionList[questionIndex]
        binding.tvQuestion.text = question.questionText
        binding.btnOption1.text = question.options[0]
        binding.btnOption2.text = question.options[1]
        binding.btnOption3.text = question.options[2]

        updateStatus()
        startTimer()
    }

    private fun startTimer() {
        timer?.cancel()

        timeLeftInMillis = when {
            level >= 8 -> 10000L   // 10 seconds
            level >= 5 -> 15000L   // 15 seconds
            else -> 30000L         // 30 seconds
        }

        binding.tvTimer.setTextColor(ContextCompat.getColor(this, R.color.black)) // Reset to black

        timer = object : CountDownTimer(timeLeftInMillis, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timeLeftInMillis = millisUntilFinished

                // Turn red if below 9 seconds
                if (millisUntilFinished < 9000) {
                    binding.tvTimer.setTextColor(ContextCompat.getColor(this@GameActivity, android.R.color.holo_red_dark))
                }

                val seconds = millisUntilFinished / 1000
                binding.tvTimer.text = getString(R.string.time_left_format, seconds)
            }

            override fun onFinish() {
                lives--
                if (lives <= 0) {
                    if (!usedLastChance) {
                        usedLastChance = true
                        startLastChance()
                    } else {
                        gameOver()
                    }
                } else {
                    questionIndex++
                    loadQuestion()
                }
            }
        }.start()
    }

    private fun checkAnswer(selected: String) {
        val question = questionList[questionIndex]
        val feedbackTextView = binding.tvFeedback

        if (selected == question.correctAnswer) {
            feedbackTextView.text = "Correct!"
            feedbackTextView.setBackgroundColor(Color.parseColor("#4CAF50")) // Green
            feedbackTextView.setTextColor(Color.WHITE)
            feedbackTextView.visibility = View.VISIBLE

            score += 10
            if (lives < 3) lives++
        } else {
            feedbackTextView.text = "Wrong!"
            feedbackTextView.setBackgroundColor(Color.parseColor("#F44336")) // Red
            feedbackTextView.setTextColor(Color.WHITE)
            feedbackTextView.visibility = View.VISIBLE

            lives--
            timeLeftInMillis = (timeLeftInMillis - 5000).coerceAtLeast(0)
            timer?.cancel()

            if (timeLeftInMillis > 0) {
                startTimer()
            } else {
                timer?.onFinish()
                return
            }

            if (lives <= 0) {
                if (!usedLastChance) {
                    usedLastChance = true
                    startLastChance()
                    return
                } else {
                    gameOver()
                    return
                }
            }
        }

        // Hide feedback after 1.5 seconds
        Handler(Looper.getMainLooper()).postDelayed({
            feedbackTextView.visibility = View.GONE
        }, 1500)

        questionIndex++
        loadQuestion()
    }


    private fun startLastChance() {
        val lastChanceQuestion = QuestionData.getLastChanceQuestion()
        questionList = listOf(lastChanceQuestion)
        questionIndex = 0
        lives = 1
        loadQuestion()
    }

    private fun gameOver() {
        val intent = Intent(this, GameOverActivity::class.java)
        intent.putExtra("score", score)
        intent.putExtra("username", this@GameActivity.intent.getStringExtra("username"))
        startActivity(intent)
        finish()
    }


    private fun updateStatus() {
        binding.tvLives.text = "Lives: $lives"
        binding.tvScore.text = "Score: $score"
        binding.tvLevel.text = "Level: $level"
    }

    override fun onDestroy() {
        super.onDestroy()
        timer?.cancel()
    }
}
