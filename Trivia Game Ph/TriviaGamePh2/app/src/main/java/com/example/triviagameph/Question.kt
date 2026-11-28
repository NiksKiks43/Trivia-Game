package com.example.triviagameph

data class Question(
    val questionText: String,
    val options: List<String>,
    val correctAnswer: String,
    val difficulty: String
)

