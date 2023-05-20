package com.a_market.a_market.view.activitys

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.fragment.app.Fragment
import com.a_market.a_market.R
import com.a_market.a_market.databinding.ActivityIntroBinding
import com.a_market.a_market.databinding.ActivitySplashBinding
import com.a_market.a_market.view.fragments.intro.StartFragment

class IntroActivity : AppCompatActivity() {
    private lateinit var binding: ActivityIntroBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityIntroBinding.inflate(layoutInflater)
        setContentView(binding.root)


    }

}