package com.example.geoquiz

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import com.example.geoquiz.databinding.ActivityGuideBinding
import com.example.geoquiz.databinding.ItemCountryBinding

class GuideActivity : AppCompatActivity() {
    private var _binding: ActivityGuideBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityGuideBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupStatusBar(binding.root)
        binding.btnBack.setOnClickListener { finish() }
        for (country in QuestionBank.allCountries().sortedBy { getString(it.name) }) {
            val item = ItemCountryBinding.inflate(layoutInflater, binding.list, false)
            item.tvInfo.text = getString(R.string.guide_format, getString(country.name), getString(country.capital))
            val name = resources.getResourceEntryName(country.flagRes)
            val smallFlag = resources.getIdentifier("small_" + name, "drawable", packageName)
            item.ivFirst.setImageResource(smallFlag)
            item.ivFirst.isVisible = true
            binding.list.addView(item.root)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}
