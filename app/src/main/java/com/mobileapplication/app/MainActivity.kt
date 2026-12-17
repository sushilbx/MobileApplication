package com.mobileapplication.app

import android.graphics.Color
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.core.view.updatePadding
import androidx.navigation.fragment.NavHostFragment
import com.mobileapplication.app.databinding.ActivityMainBinding

/** Shows the yellow header and hosts the home list and the 15 experiment screens. */
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val lightBars = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        enableEdgeToEdge(lightBars, lightBars)

        val binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Keep content clear of the status bar, navigation bar, camera cutout and keyboard.
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { _, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout()
            )
            val keyboard = insets.getInsets(WindowInsetsCompat.Type.ime())
            binding.header.updatePadding(left = bars.left, top = bars.top, right = bars.right)
            binding.navHost.updatePadding(
                left = bars.left,
                right = bars.right,
                bottom = maxOf(bars.bottom, keyboard.bottom)
            )
            WindowInsetsCompat.CONSUMED
        }

        val navHost = supportFragmentManager.findFragmentById(R.id.nav_host) as NavHostFragment
        val navController = navHost.navController
        binding.back.setOnClickListener { navController.popBackStack() }
        navController.addOnDestinationChangedListener { _, destination, _ ->
            val isHome = destination.id == R.id.homeFragment
            binding.back.isVisible = !isHome
            binding.subtitle.isVisible = isHome
            // Experiment 1 fills the whole screen with its own text.
            binding.title.isVisible = destination.id != R.id.helloWorldFragment
            binding.title.text = destination.label
            binding.title.textSize = if (isHome) 38f else 28f
            val topPadding = if (isHome) (20 * resources.displayMetrics.density).toInt() else 0
            binding.title.updatePadding(top = topPadding)
        }
    }
}
