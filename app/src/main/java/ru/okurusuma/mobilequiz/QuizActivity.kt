package ru.okurusuma.mobilequiz

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class QuizActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        val feedback = findViewById<TextView>(R.id.feedback)
        for (answer in listOf(R.id.atlantic, R.id.indian, R.id.pacific, R.id.arctic)) {
            findViewById<Button>(answer).setOnClickListener {
                feedback.setText(if (answer == R.id.pacific) R.string.correct else R.string.incorrect)
            }
        }
    }
}
