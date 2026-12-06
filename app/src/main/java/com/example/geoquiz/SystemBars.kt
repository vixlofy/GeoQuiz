package com.example.geoquiz

import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat

// Кастомизация системной строки состояния (StatusBar).
// Цвет задаётся в теме (Theme.GeoQuiz -> statusBarColor). На Android 15+ система рисует
// приложение под строкой состояния, поэтому дополнительно отступаем сверху на её высоту:
// за отступом виден фон корневого контейнера (@color/status_bar), и цвет остаётся нашим.
fun AppCompatActivity.setupStatusBar(root: View) {
    WindowCompat.getInsetsController(window, root).isAppearanceLightStatusBars = false  // светлые значки
    ViewCompat.setOnApplyWindowInsetsListener(root) { view, insets ->
        val statusBar = insets.getInsets(WindowInsetsCompat.Type.statusBars())
        val navigationBar = insets.getInsets(WindowInsetsCompat.Type.navigationBars())
        view.setPadding(0, statusBar.top, 0, navigationBar.bottom)
        insets
    }
}
