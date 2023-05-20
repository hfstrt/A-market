package com.a_market.a_market.adapter

import android.graphics.drawable.Drawable
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class PageAdapter(fragmentActivity: FragmentActivity) : FragmentStateAdapter(fragmentActivity) {
    private val fragments = mutableListOf<Fragment>()
    private val titles = mutableListOf<String>()
    private val icon = mutableListOf<Drawable>()

    override fun getItemCount(): Int {
        return fragments.size
    }

    override fun createFragment(position: Int): Fragment {
        return fragments[position]
    }

    fun addFragment(fragment: Fragment, title: String? = "", i: Drawable?) {
        fragments.add(fragment)
        if (!title.isNullOrEmpty()) titles.add(title)
        icon.add(i!!)
    }

    fun getTitle(position: Int): String {
        return titles[position]
    }

    fun getIcon(position: Int): Drawable {
        return icon[position]
    }


}