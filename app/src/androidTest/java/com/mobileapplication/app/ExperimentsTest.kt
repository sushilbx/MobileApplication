package com.mobileapplication.app

import androidx.annotation.IdRes
import androidx.navigation.findNavController
import androidx.test.espresso.Espresso.closeSoftKeyboard
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.action.ViewActions.scrollTo
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withContentDescription
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.hamcrest.Matchers.not
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/** Checks what each experiment does on a real device. */
@RunWith(AndroidJUnit4::class)
class ExperimentsTest {

    @get:Rule
    val activity = ActivityScenarioRule(MainActivity::class.java)

    private fun open(@IdRes destination: Int) = activity.scenario.onActivity {
        it.findNavController(R.id.nav_host).navigate(destination)
    }

    private fun tap(@IdRes id: Int) { onView(withId(id)).perform(scrollTo(), click()) }

    private fun type(@IdRes id: Int, text: String) {
        onView(withId(id)).perform(scrollTo(), replaceText(text))
        closeSoftKeyboard()
    }

    private fun shows(@IdRes id: Int, text: String) {
        onView(withId(id)).perform(scrollTo()).check(matches(withText(text)))
    }

    @Test fun homeOpensExperimentAndBackReturns() {
        onView(withText("Add two numbers")).perform(click())
        onView(withId(R.id.first)).check(matches(isDisplayed()))
        onView(withId(R.id.back)).perform(click())
        onView(withId(R.id.experiments)).check(matches(isDisplayed()))
    }

    @Test fun everyScreenOpensAndSurvivesRecreation() {
        experiments.forEach {
            open(it.destination)
            activity.scenario.recreate()
            onView(withId(R.id.back)).perform(click())
        }
    }

    @Test fun e01HelloWorld() {
        open(R.id.helloWorldFragment)
        onView(withText(R.string.hello_world)).check(matches(isDisplayed()))
    }

    @Test fun e02ButtonMessage() {
        open(R.id.buttonMessageFragment)
        tap(R.id.show)
        onView(withId(R.id.message)).check(matches(isDisplayed()))
        activity.scenario.recreate()
        shows(R.id.count, "Clicked 1 time")
    }

    @Test fun e03AddNumbers() {
        open(R.id.addNumbersFragment)
        type(R.id.first, "24.5")
        type(R.id.second, "-4")
        tap(R.id.add)
        shows(R.id.result, "20.5")
        activity.scenario.recreate()
        shows(R.id.result, "20.5")
        type(R.id.first, "")
        tap(R.id.add)
        onView(withText(R.string.error_number)).check(matches(isDisplayed()))
    }

    @Test fun e04Login() {
        open(R.id.loginFragment)
        tap(R.id.log_in)
        onView(withText(R.string.error_username)).check(matches(isDisplayed()))
        type(R.id.username, "student")
        type(R.id.password, "sample")
        tap(R.id.show_password)
        tap(R.id.log_in)
        shows(R.id.message, "Welcome, student.")
    }

    @Test fun e05TextColor() {
        open(R.id.textColorFragment)
        shows(R.id.color_name, "Blue")
        tap(R.id.change)
        shows(R.id.color_name, "Red")
    }

    @Test fun e06Image() {
        open(R.id.showImageFragment)
        onView(withId(R.id.image)).check(matches(isDisplayed()))
    }

    @Test fun e07Toast() {
        open(R.id.toastFragment)
        tap(R.id.show_toast)
    }

    @Test fun e08StudentForm() {
        open(R.id.studentFormFragment)
        type(R.id.name, "Sample Student")
        type(R.id.roll, "101")
        tap(R.id.submit)
        shows(R.id.details, "Sample Student\nRoll number: 101\nCourse: BCA")
    }

    @Test fun e09Calculator() {
        open(R.id.calculatorFragment)
        listOf(R.id.key_one, R.id.key_two, R.id.key_minus, R.id.key_five, R.id.key_equals)
            .forEach(::tap)
        shows(R.id.display, "7")
        activity.scenario.recreate()
        shows(R.id.display, "7")
    }

    @Test fun e10ItemList() {
        open(R.id.itemListFragment)
        onView(withText("Cherry")).perform(click())
        onView(withId(R.id.selected)).check(matches(withText("You selected Cherry")))
    }

    @Test fun e11Hobbies() {
        open(R.id.hobbiesFragment)
        tap(R.id.hobby_reading)
        tap(R.id.hobby_gaming)
        tap(R.id.show)
        shows(R.id.result, "Reading, Gaming")
    }

    @Test fun e12Gender() {
        open(R.id.genderFragment)
        tap(R.id.submit)
        shows(R.id.result, "Nothing selected")
        tap(R.id.gender_female)
        tap(R.id.gender_other)
        tap(R.id.submit)
        shows(R.id.result, "Other")
    }

    @Test fun e13PickDate() {
        open(R.id.pickDateFragment)
        tap(R.id.choose)
        onView(withId(android.R.id.button1)).perform(click())
        onView(withId(R.id.date)).check(matches(not(withText(R.string.no_date))))
    }

    @Test fun e14MusicPlayer() {
        open(R.id.musicPlayerFragment)
        tap(R.id.play_pause)
        Thread.sleep(1500)
        onView(withId(R.id.play_pause)).check(matches(withContentDescription("Pause")))
        onView(withId(R.id.elapsed)).check(matches(not(withText("00:00"))))
        tap(R.id.play_pause)
        onView(withId(R.id.play_pause)).check(matches(withContentDescription("Play")))
    }

    @Test fun e15InvalidWebsiteShowsError() {
        open(R.id.openWebsiteFragment)
        onView(withId(R.id.address)).perform(replaceText("not a website"))
        onView(withId(R.id.open)).perform(click())
        onView(withText(R.string.error_address)).check(matches(isDisplayed()))
    }
}
