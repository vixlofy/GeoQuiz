package com.example.geoquiz

import android.content.Intent
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.view.View
import android.widget.LinearLayout
import android.view.Gravity
import androidx.core.view.isVisible
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.isInvisible
import com.example.geoquiz.databinding.ActivityQuizBinding

// Экран викторины: флаг и 4 варианта ответа
class QuizActivity : AppCompatActivity() {

    private var _binding: ActivityQuizBinding? = null
    private val binding get() = _binding!!

    private lateinit var questions: List<Question>

    private val buttons: List<Button>
        get() = listOf(binding.btn1, binding.btn2, binding.btn3, binding.btn4)

    private val handler = Handler(Looper.getMainLooper())
    private var level = QuestionBank.LEVEL_EUROPE
    private var index = 0   // номер текущего вопроса с 0
    private var lives = 3
    private var mode = 0
    private var correctAttempts = 0
    private var wrongAttempts = 0
    private val mistakes = arrayListOf<String>()
    private val wrongFlags = arrayListOf<Int>()
    private val rightFlags = arrayListOf<Int>()
    private val flagButtons get() = listOf(binding.flag1, binding.flag2, binding.flag3, binding.flag4)
    private val answerViews: List<View> get() = buttons + flagButtons

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityQuizBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupStatusBar(binding.root)

        level = intent.getIntExtra(EXTRA_LEVEL, QuestionBank.LEVEL_EUROPE)
        mode = intent.getIntExtra(EXTRA_MODE, 0)
        questions = QuestionBank.createQuestions(this, level, mode)

        binding.btnBack.setOnClickListener { finish() }

        showQuestion()
    }

    private fun showQuestion() {
        val q = questions[index]
        binding.tvProgress.text = getString(R.string.progress, index + 1, questions.size)
        updateLives()
        binding.tvQuestion.text = q.prompt
        val params = binding.tvQuestion.layoutParams as LinearLayout.LayoutParams
        val capitalMode = q.flagRes == 0 && q.optionFlags.isEmpty()
        params.height = if (capitalMode) 0 else LinearLayout.LayoutParams.WRAP_CONTENT
        params.weight = if (capitalMode) 1f else 0f
        binding.tvQuestion.layoutParams = params
        binding.tvQuestion.gravity = Gravity.CENTER
        binding.ivFlag.setImageResource(q.flagRes)
        binding.ivFlag.isVisible = q.flagRes != 0
        binding.flagAnswers.isVisible = q.optionFlags.isNotEmpty()
        binding.textRow1.isVisible = q.optionFlags.isEmpty()
        binding.textRow2.isVisible = q.optionFlags.isEmpty()
        binding.tvFeedback.isInvisible = true

        buttons.forEachIndexed { i, btn ->
            btn.text = q.options[i]
            btn.isEnabled = true
            setColor(btn, R.color.answer_default)
            btn.setOnClickListener { onAnswer(btn, q, i) }
        }
        flagButtons.forEachIndexed { i, btn ->
            if (q.optionFlags.isNotEmpty()) {
                btn.setImageResource(q.optionFlags[i])
                btn.contentDescription = getString(R.string.flag_option, i + 1)
                btn.isEnabled = true
                setColor(btn, R.color.answer_default)
                btn.setOnClickListener { onAnswer(btn, q, i) }
            }
        }
    }

    private fun onAnswer(btn: View, q: Question, choice: Int) {
        if (q.options[choice] == q.correct) {
            correctAttempts++
            setColor(btn, R.color.answer_green)
            answerViews.forEach { it.isEnabled = false }
            binding.tvFeedback.isInvisible = true
            handler.postDelayed({ nextQuestion() }, 700)
        } else {
            wrongAttempts++
            if (q.optionFlags.isNotEmpty()) {
                mistakes.add(getString(R.string.mistake_flag_format, q.prompt))
                wrongFlags.add(q.optionFlags[choice])
                rightFlags.add(q.optionFlags[q.options.indexOf(q.correct)])
            } else {
                mistakes.add(getString(R.string.mistake_format, q.prompt, q.options[choice], q.correct))
                wrongFlags.add(q.flagRes)
                rightFlags.add(0)
            }
            setColor(btn, R.color.answer_red)
            btn.isEnabled = false
            lives--
            updateLives()
            showFeedback()
            if (lives == 0) {
                answerViews.forEach { it.isEnabled = false }
                handler.postDelayed({ openResult(false) }, 1000)
            }
        }
    }

    private fun nextQuestion() {
        index++
        if (index == questions.size) {
            openResult(true)
        } else {
            showQuestion()
        }
    }

    private fun updateLives() {
        val hearts = listOf(binding.heart1, binding.heart2, binding.heart3)
        hearts.forEachIndexed { i, heart ->
            heart.setImageResource(if (i < lives) R.drawable.ic_heart else R.drawable.ic_heart_lost)
        }
    }

    private fun showFeedback() {
        val left = if (lives == 0) {
            getString(R.string.no_lives_left)
        } else {
            resources.getQuantityString(R.plurals.lives_left, lives, lives)
        }
        binding.tvFeedback.text = getString(R.string.lives_left_format, getString(R.string.wrong_answer), left)
        binding.tvFeedback.isInvisible = false
    }

    private fun openResult(won: Boolean) {
        //сохраняем итог один раз при завершении игры
        val prefs = getSharedPreferences("statistics", MODE_PRIVATE)
        prefs.edit()
            .putInt("games", prefs.getInt("games", 0) + 1)
            .putInt("wins", prefs.getInt("wins", 0) + (if (won) 1 else 0))
            .putInt("best", maxOf(index, prefs.getInt("best", 0)))
            .putInt("correct", prefs.getInt("correct", 0) + correctAttempts)
            .putInt("wrong", prefs.getInt("wrong", 0) + wrongAttempts)
            .apply()
        val intent = Intent(this, ResultActivity::class.java)
        intent.putExtra(EXTRA_MODE, mode)
        intent.putStringArrayListExtra("mistakes", mistakes)
        intent.putIntegerArrayListExtra("wrongFlags", wrongFlags)
        intent.putIntegerArrayListExtra("rightFlags", rightFlags)
        intent.putExtra(ResultActivity.EXTRA_WON, won)
        intent.putExtra(ResultActivity.EXTRA_SCORE, index)          // сколько ответили верно
        intent.putExtra(ResultActivity.EXTRA_TOTAL, questions.size)
        intent.putExtra(EXTRA_LEVEL, level)
        startActivity(intent)
        finish()
    }

    private fun setColor(btn: View, colorRes: Int) {
        val bg = btn.background.mutate() as GradientDrawable
        bg.setColor(ContextCompat.getColor(this, colorRes))
    }

    override fun onDestroy() {
        super.onDestroy()
        handler.removeCallbacksAndMessages(null)
        _binding = null
    }

    companion object {
        const val EXTRA_LEVEL = "level"
        const val EXTRA_MODE = "mode"
    }
}
