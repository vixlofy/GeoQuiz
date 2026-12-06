package com.example.geoquiz

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.geoquiz.databinding.ActivityResultBinding

//экран победы или проигрыша
class ResultActivity : AppCompatActivity() {

    private var _binding: ActivityResultBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupStatusBar(binding.root)

        val won = intent.getBooleanExtra(EXTRA_WON, false)
        val score = intent.getIntExtra(EXTRA_SCORE, 0)
        val total = intent.getIntExtra(EXTRA_TOTAL, QuestionBank.QUESTIONS_COUNT)
        val level = intent.getIntExtra(QuizActivity.EXTRA_LEVEL, QuestionBank.LEVEL_EUROPE)

        if (won) {
            binding.ivIcon.setImageResource(R.drawable.ic_trophy)
            binding.tvTitle.text = getString(R.string.result_win)
        } else {
            binding.ivIcon.setImageResource(R.drawable.ic_heart_broken)
            binding.tvTitle.text = getString(R.string.result_lose)
        }
        binding.tvScore.text = getString(R.string.result_score, score, total)
        binding.btnMistakes.setOnClickListener {
            val review = Intent(this, MistakesActivity::class.java)
            review.putStringArrayListExtra("mistakes", intent.getStringArrayListExtra("mistakes"))
            review.putIntegerArrayListExtra("wrongFlags", intent.getIntegerArrayListExtra("wrongFlags"))
            review.putIntegerArrayListExtra("rightFlags", intent.getIntegerArrayListExtra("rightFlags"))
            startActivity(review)
        }

        binding.btnRetry.setOnClickListener {
            val intent = Intent(this, QuizActivity::class.java)
            intent.putExtra(QuizActivity.EXTRA_LEVEL, level)
            intent.putExtra(QuizActivity.EXTRA_MODE, this.intent.getIntExtra(QuizActivity.EXTRA_MODE, 0))
            startActivity(intent)
            finish()
        }

        binding.btnMenu.setOnClickListener {
            // Возвращаемся в главное меню
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

    companion object {
        const val EXTRA_WON = "won"
        const val EXTRA_SCORE = "score"
        const val EXTRA_TOTAL = "total"
    }
}
