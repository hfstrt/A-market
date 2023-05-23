package com.a_market.a_market.view.fragments.shop

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.a_market.a_market.Models.ProductModel
import com.a_market.a_market.Models.ShopModel
import com.a_market.a_market.R
import com.a_market.a_market.adapter.AutoSliderAdapter
import com.a_market.a_market.adapter.SlidePageTransformer
import com.a_market.a_market.adapter.mainShopAdapter.ShopAdapter
import com.a_market.a_market.databinding.FragmentShopItemBinding

class ShopItemFragment : Fragment() {
    private var _binding: FragmentShopItemBinding? = null
    private val binding get() = _binding!!
    private lateinit var sliderAdapter: AutoSliderAdapter
    private val shop = listOf(
        ShopModel("a","Best Selling", listOf(
            ProductModel("a","Carrot","100","1 kg, Price","",""),
            ProductModel("a","Carrot","100","1 kg, Price","",""),
            ProductModel("a","Carrot","100","1 kg, Price","",""),
            ProductModel("a","Carrot","100","1 kg, Price","",""),
        )),
        ShopModel("b","Best Offer", listOf(
            ProductModel("a","Carrot","100","1 kg, Price","",""),
            ProductModel("a","Carrot","100","1 kg, Price","",""),
            ProductModel("a","Carrot","100","1 kg, Price","",""),
            ProductModel("a","Carrot","100","1 kg, Price","",""),
        )),
        ShopModel("c","Exclusive Offer", listOf(
            ProductModel("a","Carrot","100","1 kg, Price","",""),
            ProductModel("a","Carrot","100","1 kg, Price","",""),
            ProductModel("a","Carrot","100","1 kg, Price","",""),
            ProductModel("a","Carrot","100","1 kg, Price","",""),
        )),
        ShopModel("d","Today Selling", listOf(
            ProductModel("a","Carrot","100","1 kg, Price","",""),
            ProductModel("a","Carrot","100","1 kg, Price","",""),
            ProductModel("a","Carrot","100","1 kg, Price","",""),
            ProductModel("a","Carrot","100","1 kg, Price","",""),
        )),
        ShopModel("e","Today Best Offer", listOf(
            ProductModel("a","Carrot","100","1 kg, Price","",""),
            ProductModel("a","Carrot","100","1 kg, Price","",""),
            ProductModel("a","Carrot","100","1 kg, Price","",""),
            ProductModel("a","Carrot","100","1 kg, Price","",""),
        )),
        ShopModel("f","Groceries", listOf(
            ProductModel("a","Carrot","100","1 kg, Price","",""),
            ProductModel("a","Carrot","100","1 kg, Price","",""),
            ProductModel("a","Carrot","100","1 kg, Price","",""),
            ProductModel("a","Carrot","100","1 kg, Price","",""),
        )),
    )

    private val images = listOf(
        R.color.green,
        R.color.black,
        R.color.yellow
    )
    private val handler = Handler(Looper.getMainLooper())
    private val runnable = object : Runnable {
        override fun run() {
            val currentItem = binding.autoSlider.currentItem
            binding.autoSlider.setCurrentItem((currentItem + 1) % images.size, true)
            handler.postDelayed(this, 7000)
        }
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentShopItemBinding.inflate(layoutInflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        sliderAdapter = AutoSliderAdapter(images)
        binding.autoSlider.adapter = sliderAdapter
        binding.autoSlider.isUserInputEnabled = true
        binding.autoSlider.setPageTransformer(SlidePageTransformer())
        handler.postDelayed(runnable, 3000)
        binding.shopRcView.layoutManager = LinearLayoutManager(context)
        binding.shopRcView.adapter = ShopAdapter(requireContext(),shop)


    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
        handler.removeCallbacks(runnable)
    }
}