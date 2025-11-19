package com.example.primertaplayout

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager.widget.ViewPager
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import kotlin.math.abs

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tabLayout = findViewById<TabLayout>(R.id.tabLayout)
        val viewPager = findViewById<ViewPager2>(R.id.viewPager)
        viewPager.adapter = MiPagerAdapter(this)
        viewPager.setPageTransformer { page, position ->
            page.cameraDistance = 20000f

            when {
                position < -1 -> {
                    page.alpha = 0f
                }

                position <= 0 -> {
                    // Página que sale hacia la izquierda
                    page.alpha = 1f
                    page.pivotX = page.width.toFloat()
                    page.pivotY = (page.height / 2).toFloat()
                    page.rotationY = 90 * position
                }

                position <= 1 -> {
                    // Página que entra desde la derecha
                    page.alpha = 1f
                    page.pivotX = 0f
                    page.pivotY = (page.height / 2).toFloat()
                    page.rotationY = 90 * position
                }

                else -> {
                    page.alpha = 0f
                }
            }
        }







        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Tab1"
                1 -> "Tab2"
                2 -> "Tab3"
                else -> ""
            }
        }.attach()

    }
}