package com.example.kotlin07_soccerteam.controller

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.kotlin07_soccerteam.R
import com.example.kotlin07_soccerteam.model.SoccerTeam

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(24, 24, 24, 256)
            insets
        }
        val team = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("team", SoccerTeam::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<SoccerTeam>("team")
        }

        if (team != null) {
            findViewById<ImageView>(R.id.teamImageView).setImageResource(team.imageResId)
            findViewById<TextView>(R.id.nameTextView).text = "Time: ${team.name}"
            findViewById<TextView>(R.id.cityTextView).text = team.city
            findViewById<TextView>(R.id.stateTextView).text = team.state

            findViewById<Button>(R.id.backButton).setOnClickListener {
                finish()
            }
        } else {
            Toast.makeText(this, "Time não encontrado", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
