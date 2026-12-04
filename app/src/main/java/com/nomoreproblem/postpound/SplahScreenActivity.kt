package com.nomoreproblem.postpound

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.nomoreproblem.postpound.databinding.ActivityMainBinding
import com.nomoreproblem.postpound.databinding.ActivitySplahScreenBinding

class SplahScreenActivity : AppCompatActivity() {
    private lateinit var binding : ActivitySplahScreenBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplahScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.videoSplash.setVideoURI(
            Uri.parse("android.resource://" + packageName + "/" + R.raw.splashscreen)
        )
        binding.videoSplash.seekTo(0)
        binding.videoSplash. start()
        binding.videoSplash.setOnCompletionListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}