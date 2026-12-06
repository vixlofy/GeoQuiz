package com.example.geoquiz

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.geoquiz.databinding.ActivityAuthorBinding

//информация об авторе
class AuthorActivity : AppCompatActivity() {

    private var _binding: ActivityAuthorBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityAuthorBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupStatusBar(binding.root)

        binding.tvAbout.text = getString(
            R.string.author_about,
            getString(R.string.author_project_topic),
            getString(R.string.author_student),
            getString(R.string.author_group),
            getString(R.string.author_supervisor)
        )

        binding.btnBack.setOnClickListener { finish() }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}
