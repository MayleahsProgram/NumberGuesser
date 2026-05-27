package com.example.numberguesser

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.EditText
import android.widget.Button
import android.widget.TextView

/* This is a Number guessing game generated to be FUN!
 the key goal of this app is to generate a random number between 1 and 100
 then store it as a variable
 allowing the user to press the button and displayed the answer either being correct,
 less than or more than the randomised answer

 */

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val edtNum = findViewById<EditText>(R.id.edtNum)
        val btnGuess = findViewById<Button>(R.id.btnGuess)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        val randomNumber = (1..100).random()
        var guessCount = 0



        btnGuess.setOnClickListener {
            val userInput = edtNum.text.toString().toIntOrNull()

            if (userInput == null) {
                txtResult.text = "Please enter your guess "
            } else
                guessCount++
              if (userInput <= 5 && userInput != randomNumber) {
                txtResult.text = "Ahh just missed it! Aim higher next time."
            } else if (userInput > randomNumber) {
                txtResult.text = "Oh no you're way off ! Aim lower next time."
            } else {
                txtResult.text = "Correct! The number was $randomNumber "
            }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}}