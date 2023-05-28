package com.a_market.a_market.view.activitys

import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.PorterDuff
import android.graphics.PorterDuffColorFilter
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.viewpager2.widget.ViewPager2
import com.a_market.a_market.R
import com.a_market.a_market.adapter.PageAdapter
import com.a_market.a_market.adapter.SlidePageTransformer
import com.a_market.a_market.databinding.ActivityMainBinding
import com.a_market.a_market.view.fragments.main.AccountFragment
import com.a_market.a_market.view.fragments.main.CartFragment
import com.a_market.a_market.view.fragments.main.ExploreFragment
import com.a_market.a_market.view.fragments.main.FavouriteFragment
import com.a_market.a_market.view.fragments.main.ShopFragment
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayout.OnTabSelectedListener
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setPage()
    }

    private fun setPage() {
        val adapter = PageAdapter(this)
        adapter.addFragment(
            ShopFragment(),
            getString(R.string.shop),
            ContextCompat.getDrawable(applicationContext, R.drawable.ic_shop),
            getColor(R.color.green)
        )
        adapter.addFragment(
            ExploreFragment(),
            getString(R.string.explor),
            ContextCompat.getDrawable(applicationContext, R.drawable.ic_explore2),
            getColor(R.color.yellow)
        )
        adapter.addFragment(
            CartFragment(),
            getString(R.string.cart),
            ContextCompat.getDrawable(applicationContext, R.drawable.ic_shop_cart),
            getColor(R.color.green)
        )
        adapter.addFragment(
            FavouriteFragment(),
            getString(R.string.favourite),
            ContextCompat.getDrawable(applicationContext, R.drawable.ic_favourite),
            getColor(R.color.love)
        )
        adapter.addFragment(
            AccountFragment(),
            getString(R.string.account),
            ContextCompat.getDrawable(applicationContext, R.drawable.ic_user),
            getColor(R.color.green)
        )
        binding.pager2.adapter = adapter
        TabLayoutMediator(binding.tabLayout, binding.pager2) { tab, position ->
            tab.text = adapter.getTitle(position)
            tab.icon = adapter.getIcon(position)

        }.attach()

        binding.pager2.isUserInputEnabled = false
//        binding.pager2.setPageTransformer(SlidePageTransformer())


        binding.pager2.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                window.statusBarColor = adapter.getStatusColor(position)
                binding.tabLayout.getTabAt(position)?.icon?.colorFilter =
                    PorterDuffColorFilter(adapter.getStatusColor(position), PorterDuff.Mode.SRC_IN)
                binding.tabLayout.setSelectedTabIndicatorColor(adapter.getStatusColor(position))

                val selectedColor = adapter.getStatusColor(position)
                val defaultColor = getColor(R.color.black)
                binding.tabLayout.setTabTextColors(defaultColor, selectedColor)

            }
        })
        binding.tabLayout.addOnTabSelectedListener(object : OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {}

            override fun onTabUnselected(tab: TabLayout.Tab) {
                tab.icon?.colorFilter = PorterDuffColorFilter(
                    ContextCompat.getColor(this@MainActivity, R.color.black),
                    PorterDuff.Mode.SRC_IN
                )
            }

            override fun onTabReselected(tab: TabLayout.Tab?) {}

        })

    }
}