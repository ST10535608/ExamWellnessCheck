package com.makayla.examwellnesscheck

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class QuizScreen : AppCompatActivity() {

    val displayedQuestion = arrayOf(
        "Drinking water can help concentration during studying",
        "Studying all night without sleep improves memory",
        "Taking short breaks during study sessions can improve productivity",
        "Looking at your phone every few minutes helps you relax and study better",
        "Reviewing notes regularly is better than cramming once",
        "Highlighting the whole text books helps",
        "Listening to music while studying helps you remember work",
        "Doing practice questions",
        "Chewing gum improves memory",
        "Keeping your phone next to you will improve study time"
    )

    val answerToDisplayQuestion = arrayOf(
        true,
        false,
        true,
        false,
        true,
        false,
        false,
        true,
        true,
        false
    )

    var questionCounter = 0

    var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_quiz_screen)

        val healthyHabitBtn = findViewById<Button>(R.id.btnHealthy)
        val unhealthyMythBtn = findViewById<Button>(R.id.btnUnhealthy)
        val nextQuestionBtn = findViewById<Button>(R.id.btnNext)

        val questionDisplayedTxt = findViewById<TextView>(R.id.txtQuestion)
        val questionCounterTxt = findViewById<TextView>(R.id.txtQuestionCounter)

        questionDisplayedTxt.text = displayedQuestion[questionCounter]
        questionCounterTxt.text = "Question ${questionCounter + 1} of 10"

        healthyHabitBtn.setOnClickListener {
            if (answerToDisplayQuestion[questionCounter] == true){
                Toast.makeText(this, "Correct! That is a healthy habit", Toast.LENGTH_SHORT).show()
                score = score + 1
            } else {
                Toast.makeText(this, "Incorrect! This is an unhealthy myth", Toast.LENGTH_SHORT).show()
            }
            healthyHabitBtn.isEnabled = false
            unhealthyMythBtn.isEnabled = false
        }

        unhealthyMythBtn.setOnClickListener {
            if (answerToDisplayQuestion[questionCounter] == false) {
                Toast.makeText(this, "Correct! This is an unhealthy myth", Toast.LENGTH_SHORT).show()
                score = score + 1
            } else {
                Toast.makeText(this, "Incorrect! This was a healthy habit", Toast.LENGTH_SHORT).show()
            }
            healthyHabitBtn.isEnabled = false
            unhealthyMythBtn.isEnabled = false
        }

        nextQuestionBtn.setOnClickListener {
            Toast.makeText(this, "Answer saved", Toast.LENGTH_SHORT).show()
            questionCounter = questionCounter + 1


        }

    }
    
    }
}