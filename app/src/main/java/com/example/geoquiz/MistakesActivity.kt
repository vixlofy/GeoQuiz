package com.example.geoquiz

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import com.example.geoquiz.databinding.ActivityMistakesBinding
import com.example.geoquiz.databinding.ItemCountryBinding

class MistakesActivity : AppCompatActivity() {
    private var _binding: ActivityMistakesBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityMistakesBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupStatusBar(binding.root)
        binding.btnBack.setOnClickListener { finish() }
        val mistakes = intent.getStringArrayListExtra("mistakes") ?: arrayListOf()
        val wrongFlags = intent.getIntegerArrayListExtra("wrongFlags") ?: arrayListOf()
        val rightFlags = intent.getIntegerArrayListExtra("rightFlags") ?: arrayListOf()
        binding.tvEmpty.isVisible = mistakes.isEmpty()
        for (i in mistakes.indices) {
            val item = ItemCountryBinding.inflate(layoutInflater, binding.list, false)
            item.tvInfo.text = mistakes[i]
            val first = wrongFlags.getOrElse(i) { 0 }
            val second = rightFlags.getOrElse(i) { 0 }
            item.ivFirst.setImageResource(first)
            item.ivFirst.isVisible = first != 0
            item.ivSecond.setImageResource(second)
            item.ivSecond.isVisible = second != 0
            binding.list.addView(item.root)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}
