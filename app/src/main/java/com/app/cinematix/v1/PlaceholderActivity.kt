package com.app.cinematix.v1

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class PlaceholderActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_placeholder)

        val title = intent.getStringExtra("title") ?: "Coming Soon"
        
        findViewById<TextView>(R.id.tvPlaceholderTitle).text = title
        findViewById<TextView>(R.id.tvPlaceholderDesc).text = "$title features are currently under development. Stay tuned for updates!"
        
        findViewById<ImageView>(R.id.ivBackPlaceholder).setOnClickListener { finish() }
    }
}
