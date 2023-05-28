package com.a_market.a_market.adapter

import android.graphics.drawable.Drawable
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class PageAdapter(fragmentActivity: FragmentActivity) : FragmentStateAdapter(fragmentActivity) {
    private val fragments = mutableListOf<Fragment>()
    private val titles = mutableListOf<String>()
    private val icon = mutableListOf<Drawable>()
    private val statusColor = mutableListOf<Int>()

    override fun getItemCount(): Int = fragments.size

    override fun createFragment(position: Int): Fragment =  fragments[position]

    fun addFragment(fragment: Fragment, title: String? = "", i: Drawable?, color: Int) {
        fragments.add(fragment)
        if (!title.isNullOrEmpty()) titles.add(title)
        icon.add(i!!)
        statusColor.add(color)
    }

    fun getTitle(position: Int): String = titles[position]

    fun getIcon(position: Int): Drawable = icon[position]

    fun getStatusColor(position: Int): Int = statusColor[position]


}