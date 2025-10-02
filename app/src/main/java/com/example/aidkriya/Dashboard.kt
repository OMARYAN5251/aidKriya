package com.example.aidkriya

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.aidkriya.databinding.ActivityDashboardBinding

class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Simulated user data
        binding.tvWelcome.text = "Hello, Aryan!"
        binding.tvSteps.text = "4,128"
        binding.tvDistance.text = "5.2 km"

        setupClickListeners()
        animateDashboardEntry()
    }

    private fun setupClickListeners() = binding.apply {
        btnRequestWalk.setOnClickListener { showToast("Initiating Companion Request...") }
        cardFindWalker.setOnClickListener { showToast("Opening Live Map...") }
        cardCommunity.setOnClickListener { showToast("Opening Community Hub...") }
        cardPayments.setOnClickListener { showToast("Navigating to Payments & Ratings...") }
        cardProfile.setOnClickListener { showToast("Opening User Profile...") }
        fabSafety.setOnClickListener { showEmergencyAlert() }
    }

    private fun animateDashboardEntry() {
        // Start hidden
        listOf(binding.btnRequestWalk, binding.cardStats, binding.gridFeatures, binding.fabSafety)
            .forEach { it.alpha = 0f }

        // 1. Header fade-in
        AnimatorSet().apply {
            playTogether(
                ObjectAnimator.ofFloat(binding.tvWelcome, View.ALPHA, 0f, 1f),
                ObjectAnimator.ofFloat(binding.tvMotto, View.ALPHA, 0f, 1f)
            )
            duration = 600
            start()
        }

        // 2. Staggered animations
        binding.root.postDelayed({ animateView(binding.btnRequestWalk, 80f, 1f, 600) }, 300)
        binding.root.postDelayed({ animateView(binding.cardStats, 80f, 1f, 600) }, 600)
        binding.root.postDelayed({ animateView(binding.gridFeatures, 80f, 1f, 600) }, 900)
        binding.root.postDelayed({ animateView(binding.fabSafety, 40f, 1f, 500) }, 1200)
    }

    private fun animateView(view: View, startOffsetY: Float, endAlpha: Float, duration: Long) {
        view.translationY = startOffsetY
        AnimatorSet().apply {
            playTogether(
                ObjectAnimator.ofFloat(view, View.ALPHA, 0f, endAlpha),
                ObjectAnimator.ofFloat(view, View.TRANSLATION_Y, startOffsetY, 0f)
            )
            this.duration = duration
            start()
        }
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

    private fun showEmergencyAlert() {
        // TODO: Replace with real SOS logic (e.g., call API, send SMS, notify contacts)
        showToast("🚨 Emergency SOS activated!")
    }
}
