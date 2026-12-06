package com.example.geoquiz

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.geoquiz.databinding.ActivityMainBinding

//начальный экран
class MainActivity : AppCompatActivity() {

    private var _binding: ActivityMainBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupStatusBar(binding.root)

        binding.tvTitleArc.text = getString(R.string.title_geo)
        binding.tvTitleArc.textSizeSp = 38f
        binding.tvTitleArc.archDepth = 0.5f

        binding.tvTitleQuiz.text = getString(R.string.title_quiz)
        binding.tvTitleQuiz.textSizeSp = 52f
        binding.tvTitleQuiz.archDepth = 0f

        binding.btnStart.setOnClickListener {
            startActivity(Intent(this, LevelsActivity::class.java))
        }

        binding.btnGuide.setOnClickListener { startActivity(Intent(this, GuideActivity::class.java)) }
        binding.btnStats.setOnClickListener { startActivity(Intent(this, StatsActivity::class.java)) }

        // Явный Intent: открываем экран автора
        binding.btnAuthor.setOnClickListener {
            startActivity(Intent(this, AuthorActivity::class.java))
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}
