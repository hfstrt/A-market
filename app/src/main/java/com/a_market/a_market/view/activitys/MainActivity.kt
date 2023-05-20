package com.a_market.a_market.view.activitys

import android.graphics.PorterDuff
import android.graphics.PorterDuffColorFilter
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.viewpager2.widget.ViewPager2
import com.a_market.a_market.R
import com.a_market.a_market.adapter.PageAdapter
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
            ContextCompat.getDrawable(applicationContext, R.drawable.ic_shop)
        )
        adapter.addFragment(
            ExploreFragment(),
            getString(R.string.explor),
            ContextCompat.getDrawable(applicationContext, R.drawable.ic_explore2)
        )
        adapter.addFragment(
            CartFragment(),
            getString(R.string.cart),
            ContextCompat.getDrawable(applicationContext, R.drawable.ic_shop_cart)
        )
        adapter.addFragment(
            FavouriteFragment(),
            getString(R.string.favourite),
            ContextCompat.getDrawable(applicationContext, R.drawable.ic_favourite)
        )
        adapter.addFragment(
            AccountFragment(),
            getString(R.string.account),
            ContextCompat.getDrawable(applicationContext, R.drawable.ic_user)
        )
        binding.pager2.adapter = adapter
        TabLayoutMediator(binding.tabLayout, binding.pager2) { tab, position ->
            tab.text = adapter.getTitle(position)
            tab.icon = adapter.getIcon(position)

        }.attach()

        binding.pager2.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                binding.tabLayout.getTabAt(position)?.icon?.colorFilter = PorterDuffColorFilter(
                    ContextCompat.getColor(this@MainActivity, R.color.green),
                    PorterDuff.Mode.SRC_IN
                )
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