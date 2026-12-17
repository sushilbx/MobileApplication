package com.mobileapplication.app

import androidx.annotation.IdRes
import androidx.annotation.StringRes

/** One row on the home screen. */
data class Experiment(
    @param:StringRes val title: Int,
    val widget: String,
    @param:IdRes val destination: Int
)

val experiments = listOf(
    Experiment(R.string.title_hello, "TextView", R.id.helloWorldFragment),
    Experiment(R.string.title_button, "Button", R.id.buttonMessageFragment),
    Experiment(R.string.title_add, "EditText", R.id.addNumbersFragment),
    Experiment(R.string.title_login, "TextInputLayout", R.id.loginFragment),
    Experiment(R.string.title_color, "Button, TextView", R.id.textColorFragment),
    Experiment(R.string.title_image, "ImageView", R.id.showImageFragment),
    Experiment(R.string.title_toast, "Toast", R.id.toastFragment),
    Experiment(R.string.title_student, "EditText, Spinner", R.id.studentFormFragment),
    Experiment(R.string.title_calculator, "GridLayout", R.id.calculatorFragment),
    Experiment(R.string.title_list, "RecyclerView", R.id.itemListFragment),
    Experiment(R.string.title_hobbies, "CheckBox", R.id.hobbiesFragment),
    Experiment(R.string.title_gender, "RadioGroup", R.id.genderFragment),
    Experiment(R.string.title_date, "DatePicker", R.id.pickDateFragment),
    Experiment(R.string.title_music, "MediaPlayer", R.id.musicPlayerFragment),
    Experiment(R.string.title_website, "WebView", R.id.openWebsiteFragment)
)
