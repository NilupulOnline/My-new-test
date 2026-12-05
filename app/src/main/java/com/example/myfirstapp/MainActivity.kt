package com.example.myfirstapp

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(48, 96, 48, 48)

        val text = TextView(this)
        text.text = "ආයුබෝවන්! මගේ පළමු app එක"
        text.textSize = 24f

        val button = Button(this)
        button.text = "මාව ඔබන්න"
        button.setOnClickListener {
            text.text = "බොහොම ස්තූතියි!"
        }

        layout.addView(text)
        layout.addView(button)
        setContentView(layout)
    }
}
