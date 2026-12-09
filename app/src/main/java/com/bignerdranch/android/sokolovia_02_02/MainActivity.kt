package com.bignerdranch.android.sokolovia_02_02

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bignerdranch.android.sokolovia_02_02.databinding.ActivityMainBinding
import com.bignerdranch.android.sokolovia_02_02.fragments.LoginFragment

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, LoginFragment())
                .commit()
        }
    }
}