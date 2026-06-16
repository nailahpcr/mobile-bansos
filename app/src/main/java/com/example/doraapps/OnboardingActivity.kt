package com.example.doraapps

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import com.example.doraapps.Home.pertemuan6.LoginActivity
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class OnboardingActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var btnNext: Button
    private lateinit var btnGetStarted: Button
    private lateinit var tabLayout: TabLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Menggunakan layout activity_onboarding yang berisi ViewPager2 dan tombol navigasi
        setContentView(R.layout.activity_onboarding)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        viewPager = findViewById(R.id.viewPager)
        btnNext = findViewById(R.id.btnNext)
        btnGetStarted = findViewById(R.id.btnGetStarted)
        tabLayout = findViewById(R.id.tabLayout)

        val onboardingItems = listOf(
            OnboardingItem(
                "Selamat Datang",
                "Temukan kemudahan dalam mengelola bantuan sosial dengan Dora Apps.",
                R.drawable.ic_launcher_foreground
            ),
            OnboardingItem(
                "Pantau Status",
                "Cek status pengajuan bantuan Anda secara real-time dan transparan.",
                R.drawable.ic_launcher_foreground
            ),
            OnboardingItem(
                "Bantuan Tepat Sasaran",
                "Memastikan bantuan sampai ke tangan yang benar-benar membutuhkan.",
                R.drawable.ic_launcher_foreground
            )
        )

        val adapter = OnboardingAdapter(onboardingItems)
        viewPager.adapter = adapter

        TabLayoutMediator(tabLayout, viewPager) { _, _ -> }.attach()

        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                // Tombol "Ayo Mulai" hanya muncul di halaman terakhir
                if (position == onboardingItems.size - 1) {
                    btnNext.visibility = View.GONE
                    tabLayout.visibility = View.GONE
                    btnGetStarted.visibility = View.VISIBLE
                } else {
                    btnNext.visibility = View.VISIBLE
                    tabLayout.visibility = View.VISIBLE
                    btnGetStarted.visibility = View.GONE
                }
            }
        })

        btnNext.setOnClickListener {
            viewPager.currentItem++
        }

        btnGetStarted.setOnClickListener {
            // Pindah ke halaman Login
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}