package com.a_market.a_market.view.fragments.seeAll

import android.graphics.PorterDuff
import android.graphics.PorterDuffColorFilter
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModelProvider
import androidx.viewpager2.widget.ViewPager2
import com.a_market.a_market.R
import com.a_market.a_market.adapter.detailImage.DetailsImageSliderAdapter
import com.a_market.a_market.adapter.detailImage.SliderObserve
import com.a_market.a_market.databinding.FragmentDetailsBinding
import com.a_market.a_market.view.fragments.recommend.RecommendFragment
import com.a_market.a_market.viewModel.ShopViedModel
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class DetailsFragment : Fragment(), SliderObserve {
    private var _binding: FragmentDetailsBinding? = null
    private val binding get() = _binding!!
        private lateinit var sliderAdapter: DetailsImageSliderAdapter
    private val images = listOf(
        R.color.green,
        R.color.black,
        R.color.yellow,
        R.color.light_blue,
        R.color.love,
        R.color.light_yellow,
        R.color.light_green
    )
    private lateinit var viewModel : ShopViedModel


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
       _binding = FragmentDetailsBinding.inflate(layoutInflater,container,false)
        viewModel = ViewModelProvider(this)[ShopViedModel::class.java]
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setRecommend()
        sliderAdapter = DetailsImageSliderAdapter(viewModel.listOfAutoImage,requireContext(),this)
        binding.imgOfProduct.adapter = sliderAdapter
        binding.imgOfProduct.isUserInputEnabled = true
        TabLayoutMediator(binding.dot, binding.imgOfProduct) { tab, position ->
            tab.icon = sliderAdapter.getIcon(position)

        }.attach()
        binding.imgOfProduct.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                binding.dot.getTabAt(position)?.icon?.colorFilter = PorterDuffColorFilter(
                    ContextCompat.getColor(requireContext(), R.color.deep_light_blue),
                    PorterDuff.Mode.SRC_IN
                )

            }
        })
        binding.dot.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {}

            override fun onTabUnselected(tab: TabLayout.Tab) {
                tab.icon?.colorFilter = PorterDuffColorFilter(
                    ContextCompat.getColor(requireContext(), R.color.light_blue),
                    PorterDuff.Mode.SRC_IN
                )
            }

            override fun onTabReselected(tab: TabLayout.Tab?) {}

        })


    }

    private fun setRecommend(){
        childFragmentManager.beginTransaction()
            .replace(R.id.RecommendHolderInDetails,RecommendFragment())
            .commit()
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

    override fun showHideSlider(d: Boolean) {

    }
}