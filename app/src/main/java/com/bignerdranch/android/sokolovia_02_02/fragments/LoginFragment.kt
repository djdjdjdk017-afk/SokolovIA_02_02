package com.bignerdranch.android.sokolovia_02_02.fragments

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.bignerdranch.android.sokolovia_02_02.MainActivity
import com.bignerdranch.android.sokolovia_02_02.R
import com.bignerdranch.android.sokolovia_02_02.databinding.FragmentLoginBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class LoginFragment : Fragment() {
    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val sharedPref = requireActivity().getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)

        binding.btnStart.setOnClickListener {
            val login = binding.etLogin.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (login.isEmpty() || password.isEmpty()) {
                MaterialAlertDialogBuilder(requireContext())
                    .setMessage("Введите логин и пароль")
                    .setPositiveButton("OK", null)
                    .show()
                return@setOnClickListener
            }

            val savedLogin = sharedPref.getString("login", null)
            val savedPassword = sharedPref.getString("password", null)

            if (savedLogin == null && savedPassword == null) {
                // По заданию логин ects и пароль ects2026 (при первом входе)
                if (login == "ects" && password == "ects2026") {
                    sharedPref.edit().putString("login", login).putString("password", password).apply()
                    goToConverter()
                } else {
                    MaterialAlertDialogBuilder(requireContext()).setMessage("Неверный логин/пароль. Используйте ects/ects2026").setPositiveButton("OK", null).show()
                }
            } else {
                if (login == savedLogin && password == savedPassword) {
                    goToConverter()
                } else {
                    MaterialAlertDialogBuilder(requireContext()).setMessage("Неверный логин/пароль").setPositiveButton("OK", null).show()
                }
            }
        }
    }

    private fun goToConverter() {
        (activity as MainActivity).supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, ConverterFragment())
            .addToBackStack(null)
            .commit()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}