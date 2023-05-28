package com.a_market.a_market.view.fragments.main

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.a_market.a_market.R
import com.a_market.a_market.databinding.FragmentFavoritBinding
import com.a_market.a_market.view.fragments.recommend.RecommendFragment

class FavouriteFragment : Fragment() {
    private var _binding: FragmentFavoritBinding? = null
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoritBinding.inflate(layoutInflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setRecommend()
    }

    private fun setRecommend() {
        childFragmentManager.beginTransaction()
            .replace(R.id.RecommendFrameHolder, RecommendFragment())
            .commit()
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }


}