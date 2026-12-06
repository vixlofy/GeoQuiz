package com.example.geoquiz

import android.content.Intent
import androidx.appcompat.app.AlertDialog
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.geoquiz.databinding.ActivityLevelsBinding

// Экран выбора уровня (3 уровня)
class LevelsActivity : AppCompatActivity() {

    private var _binding: ActivityLevelsBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityLevelsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupStatusBar(binding.root)

        binding.btnBack.setOnClickListener { finish() }

        binding.card1.setOnClickListener { openQuiz(QuestionBank.LEVEL_EUROPE) }
        binding.card2.setOnClickListener { openQuiz(QuestionBank.LEVEL_ASIA) }
        binding.card3.setOnClickListener { openQuiz(QuestionBank.LEVEL_CAPITALS) }
    }

    private fun openQuiz(level: Int) {
        val modes = arrayOf(getString(R.string.mode_country), getString(R.string.mode_capital),
            getString(R.string.mode_flag), getString(R.string.mode_mixed))
        AlertDialog.Builder(this)
            .setTitle(R.string.mode_title)
            .setItems(modes) { _, mode ->
                val intent = Intent(this, QuizActivity::class.java)
                intent.putExtra(QuizActivity.EXTRA_LEVEL, level)
                intent.putExtra(QuizActivity.EXTRA_MODE, mode)
                startActivity(intent)
            }
            .show()
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}
