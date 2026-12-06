package com.example.geoquiz

import android.content.Context
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Country(
    @DrawableRes val flagRes: Int,
    @StringRes val name: Int,
    @StringRes val capital: Int
)

data class Question(
    @DrawableRes val flagRes: Int,
    val options: List<String>,
    val correct: String,
    val prompt: String,
    val optionFlags: List<Int> = emptyList()
)

object QuestionBank {

    const val QUESTIONS_COUNT = 15

    const val LEVEL_EUROPE = 0
    const val LEVEL_ASIA = 1
    const val LEVEL_CAPITALS = 2

    private val europe = listOf(
        Country(R.drawable.flag_fr, R.string.country_fr, R.string.capital_fr),
        Country(R.drawable.flag_de, R.string.country_de, R.string.capital_de),
        Country(R.drawable.flag_it, R.string.country_it, R.string.capital_it),
        Country(R.drawable.flag_es, R.string.country_es, R.string.capital_es),
        Country(R.drawable.flag_pt, R.string.country_pt, R.string.capital_pt),
        Country(R.drawable.flag_pl, R.string.country_pl, R.string.capital_pl),
        Country(R.drawable.flag_se, R.string.country_se, R.string.capital_se),
        Country(R.drawable.flag_no, R.string.country_no, R.string.capital_no),
        Country(R.drawable.flag_gr, R.string.country_gr, R.string.capital_gr),
        Country(R.drawable.flag_at, R.string.country_at, R.string.capital_at),
        Country(R.drawable.flag_cz, R.string.country_cz, R.string.capital_cz),
        Country(R.drawable.flag_hu, R.string.country_hu, R.string.capital_hu),
        Country(R.drawable.flag_nl, R.string.country_nl, R.string.capital_nl),
        Country(R.drawable.flag_be, R.string.country_be, R.string.capital_be),
        Country(R.drawable.flag_ch, R.string.country_ch, R.string.capital_ch),
        Country(R.drawable.flag_dk, R.string.country_dk, R.string.capital_dk),
        Country(R.drawable.flag_fi, R.string.country_fi, R.string.capital_fi),
        Country(R.drawable.flag_ie, R.string.country_ie, R.string.capital_ie)
    )

    private val asia = listOf(
        Country(R.drawable.flag_jp, R.string.country_jp, R.string.capital_jp),
        Country(R.drawable.flag_cn, R.string.country_cn, R.string.capital_cn),
        Country(R.drawable.flag_in, R.string.country_in, R.string.capital_in),
        Country(R.drawable.flag_kr, R.string.country_kr, R.string.capital_kr),
        Country(R.drawable.flag_th, R.string.country_th, R.string.capital_th),
        Country(R.drawable.flag_vn, R.string.country_vn, R.string.capital_vn),
        Country(R.drawable.flag_id, R.string.country_id, R.string.capital_id),
        Country(R.drawable.flag_tr, R.string.country_tr, R.string.capital_tr),
        Country(R.drawable.flag_kz, R.string.country_kz, R.string.capital_kz),
        Country(R.drawable.flag_sa, R.string.country_sa, R.string.capital_sa),
        Country(R.drawable.flag_ir, R.string.country_ir, R.string.capital_ir),
        Country(R.drawable.flag_my, R.string.country_my, R.string.capital_my),
        Country(R.drawable.flag_pk, R.string.country_pk, R.string.capital_pk),
        Country(R.drawable.flag_ph, R.string.country_ph, R.string.capital_ph),
        Country(R.drawable.flag_mn, R.string.country_mn, R.string.capital_mn),
        Country(R.drawable.flag_np, R.string.country_np, R.string.capital_np),
        Country(R.drawable.flag_bd, R.string.country_bd, R.string.capital_bd),
        Country(R.drawable.flag_ae, R.string.country_ae, R.string.capital_ae)
    )

    fun allCountries(): List<Country> = europe + asia

    // Режимы: 0 — страна, 1 — столица, 2 — флаг, 3 — смешанный.
    fun createQuestions(context: Context, level: Int, mode: Int): List<Question> {
        val pool = when (level) {
            LEVEL_EUROPE -> europe
            LEVEL_ASIA -> asia
            else -> allCountries()
        }
        return pool.shuffled().take(QUESTIONS_COUNT).map { country ->
            val type = if (mode == 3) (0..2).random() else mode
            val choices = (pool.filter { it != country }.shuffled().take(3) + country).shuffled()
            val name = context.getString(country.name)
            when (type) {
                1 -> Question(0, choices.map { context.getString(it.capital) },
                    context.getString(country.capital), context.getString(R.string.ask_capital, name))
                2 -> Question(0, choices.map { context.getString(it.name) }, name,
                    context.getString(R.string.ask_flag, name), choices.map { it.flagRes })
                else -> Question(country.flagRes, choices.map { context.getString(it.name) }, name,
                    context.getString(R.string.ask_country))
            }
        }
    }
}
