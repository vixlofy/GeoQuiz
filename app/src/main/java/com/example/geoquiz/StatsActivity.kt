package com.example.geoquiz

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import com.example.geoquiz.databinding.ActivityStatsBinding
import com.example.geoquiz.databinding.ItemCountryBinding

class StatsActivity : AppCompatActivity() {
    private var _binding: ActivityStatsBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityStatsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupStatusBar(binding.root)
        binding.btnBack.setOnClickListener { finish() }
        // SharedPreferences — простое хранение чисел без базы данных.
        val prefs = getSharedPreferences("statistics", MODE_PRIVATE)
        val games = prefs.getInt("games", 0)
        val wins = prefs.getInt("wins", 0)
        val correct = prefs.getInt("correct", 0)
        val wrong = prefs.getInt("wrong", 0)
        val percent = if (correct + wrong == 0) 0 else correct * 100 / (correct + wrong)
        binding.tvStats.text = getString(R.string.stats_format, games, wins, games - wins,
            prefs.getInt("best", 0), percent)
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}
