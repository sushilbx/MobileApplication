package com.mobileapplication.app

import android.os.Bundle
import android.text.method.PasswordTransformationMethod
import android.view.View
import androidx.fragment.app.Fragment
import com.mobileapplication.app.databinding.FragmentLoginBinding

/** Experiment 4: a simple login screen. It checks for empty fields only; there is no server. */
class LoginFragment : Fragment(R.layout.fragment_login) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val binding = FragmentLoginBinding.bind(view)

        binding.showPassword.setOnCheckedChangeListener { _, isChecked ->
            binding.password.transformationMethod =
                if (isChecked) null else PasswordTransformationMethod.getInstance()
            binding.password.setSelection(binding.password.length())
        }

        binding.logIn.setOnClickListener {
            val username = binding.username.text.toString().trim()
            val passwordEmpty = binding.password.text.isNullOrEmpty()
            binding.usernameLayout.error =
                if (username.isEmpty()) getString(R.string.error_username) else null
            binding.passwordLayout.error =
                if (passwordEmpty) getString(R.string.error_password) else null

            binding.message.text = if (username.isNotEmpty() && !passwordEmpty) {
                getString(R.string.welcome, username)
            } else {
                ""
            }
        }
    }
}
