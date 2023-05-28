package com.a_market.a_market.view.activitys.pageHolder

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import com.a_market.a_market.R
import com.a_market.a_market.databinding.ActivityPageHolderBinding
import com.a_market.a_market.view.fragments.NotificatationFragment
import com.a_market.a_market.view.fragments.seeAll.SeeAllItemsFragment

class PageHolderActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPageHolderBinding
    private lateinit var backPressCallback: OnBackPressedCallback
    private lateinit var searchView: SearchView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPageHolderBinding.inflate(layoutInflater)
        setContentView(binding.root)
        backPressCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                val fragmentManager = supportFragmentManager
                if (fragmentManager.backStackEntryCount > 0)
                    fragmentManager.popBackStackImmediate() else finish()

            }
        }
        onBackPressedDispatcher.addCallback(this, backPressCallback)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener {
            backPressCallback.handleOnBackPressed()
        }
        when (intent.getStringExtra("pageName")) {
            "seeAll" -> setPage(SeeAllItemsFragment())
            "notification"-> {
                binding.toolbar.visibility = View.GONE
                setPage(NotificatationFragment())
            }
        }


    }

    private fun setPage(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.pageHolder, fragment)
            .commit()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.toolbar_menu, menu)
        val searchItem = menu?.findItem(R.id.action_search)
        searchView = searchItem?.actionView as SearchView
        searchView.queryHint = resources.getString(R.string.hintSearchMess)
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {

            override fun onQueryTextSubmit(query: String?): Boolean {
                Toast.makeText(this@PageHolderActivity, "Query $query", Toast.LENGTH_SHORT).show()

                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                if (newText!!.isEmpty()) {
                    Toast.makeText(this@PageHolderActivity, "new text $newText", Toast.LENGTH_SHORT)
                        .show()
                }
                return false
            }
        })
        return true
    }

    override fun onDestroy() {
        backPressCallback.remove()
        super.onDestroy()
    }

}