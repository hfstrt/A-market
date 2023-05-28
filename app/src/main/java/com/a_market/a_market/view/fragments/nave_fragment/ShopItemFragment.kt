package com.a_market.a_market.view.fragments.nave_fragment

import android.graphics.PorterDuff
import android.graphics.PorterDuffColorFilter
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.viewpager2.widget.ViewPager2
import com.a_market.a_market.R
import com.a_market.a_market.adapter.SlidePageTransformer
import com.a_market.a_market.adapter.detailImage.DetailsImageSliderAdapter
import com.a_market.a_market.adapter.detailImage.SliderObserve
import com.a_market.a_market.adapter.mainShopAdapter.ShopAdapter
import com.a_market.a_market.databinding.FragmentShopItemBinding
import com.a_market.a_market.viewModel.ShopViedModel
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import kotlin.concurrent.thread

class ShopItemFragment : Fragment(), SliderObserve {
    private var _binding: FragmentShopItemBinding? = null
    private val binding get() = _binding!!
    private lateinit var sliderAdapter: DetailsImageSliderAdapter
    private lateinit var viewModel: ShopViedModel
    private val handler = Handler(Looper.getMainLooper())
    private val runnable = object : Runnable {
        override fun run() {
            val currentItem = binding.autoSlider.currentItem
            binding.autoSlider.setCurrentItem((currentItem + 1) % sliderAdapter.itemCount, true)
            handler.postDelayed(this, 7000)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentShopItemBinding.inflate(layoutInflater, container, false)
        viewModel = ViewModelProvider(requireActivity())[ShopViedModel::class.java]
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        sliderAdapter = DetailsImageSliderAdapter(viewModel.listOfAutoImage,requireContext(),this)
        binding.autoSlider.adapter = sliderAdapter
        binding.autoSlider.isUserInputEnabled = true
        binding.autoSlider.setPageTransformer(SlidePageTransformer())
        TabLayoutMediator(binding.dot, binding.autoSlider) { tab, position ->
            tab.icon = sliderAdapter.getIcon(position)

        }.attach()
        binding.autoSlider.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {

                binding.dot.getTabAt(position)?.icon?.colorFilter = PorterDuffColorFilter(
                    ContextCompat.getColor(requireContext(), R.color.green),
                    PorterDuff.Mode.SRC_IN
                )


            }
        })
        binding.dot.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {}

            override fun onTabUnselected(tab: TabLayout.Tab) {
                tab.icon?.colorFilter = PorterDuffColorFilter(
                    ContextCompat.getColor(requireContext(), R.color.light_blue), PorterDuff.Mode.SRC_IN
                )
                tab.setIcon(R.drawable.dot_icon)
            }

            override fun onTabReselected(tab: TabLayout.Tab?) {}

        })
        binding.shopRcView.layoutManager = LinearLayoutManager(context)
        binding.shopRcView.adapter = ShopAdapter(requireContext(),viewModel.listOfShopOffer)

    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
        handler.removeCallbacks(runnable)
    }

    private fun startSliding(){
        binding.autoSlider.visibility = View.VISIBLE
        binding.dot.visibility = View.VISIBLE
        thread {
            handler.postDelayed(runnable, 3000)
        }
    }

    private fun hideSlider(){
        binding.autoSlider.visibility = View.GONE
        binding.dot.visibility = View.GONE
    }

    override fun showHideSlider(d: Boolean) {
        if(d) startSliding() else hideSlider()
    }


}