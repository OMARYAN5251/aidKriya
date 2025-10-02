package com.example.aidkriya

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.aidkriya.databinding.ActivityLoginBinding
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()

        // ✨ Animate logo and fields
        startAnimations()

        // 🚀 Login button
        binding.loginButton.setOnClickListener {
            val email = binding.emailEditText.text.toString().trim()
            val password = binding.passwordEditText.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                showToast("Please fill all fields")
                return@setOnClickListener
            }

            binding.progressBar.visibility = View.VISIBLE

            // Firebase email login (replace with your backend if needed)
            auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    binding.progressBar.visibility = View.GONE
                    if (task.isSuccessful) {
                        showToast("Login successful ✅")
                        goToDashboard()
                    } else {
                        showToast("Login failed: ${task.exception?.message}")
                    }
                }
        }

        // Forgot password
        binding.forgotPasswordText.setOnClickListener {
            startActivity(Intent(this, ForgotPasswordActivity::class.java))
        }

        // Signup
        binding.signupText.setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
        }

        // Anonymous login
        binding.anonymousLoginButton.setOnClickListener {
            binding.progressBar.visibility = View.VISIBLE
            auth.signInAnonymously().addOnCompleteListener { task ->
                binding.progressBar.visibility = View.GONE
                if (task.isSuccessful) {
                    showToast("Logged in anonymously 👤")
                    goToDashboard()
                } else {
                    showToast("Anonymous login failed: ${task.exception?.message}")
                }
            }
        }
    }

    private fun startAnimations() {
        val fadeIn = AnimationUtils.loadAnimation(this, android.R.anim.fade_in)
        val slideUp = AnimationUtils.loadAnimation(this, android.R.anim.slide_in_left)

        binding.loginLogo.startAnimation(fadeIn)
        binding.loginTitle.startAnimation(slideUp)
        binding.loginSubtitle.startAnimation(slideUp)
        binding.emailInputLayout.startAnimation(slideUp)
        binding.passwordInputLayout.startAnimation(slideUp)
        binding.loginButton.startAnimation(slideUp)
        binding.signupText.startAnimation(slideUp)
        binding.anonymousLoginButton.startAnimation(slideUp)
    }

    private fun goToDashboard() {
        val intent = Intent(this, DashboardActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out) // smooth transition
    }

    private fun showToast(msg: String) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
    }
}
