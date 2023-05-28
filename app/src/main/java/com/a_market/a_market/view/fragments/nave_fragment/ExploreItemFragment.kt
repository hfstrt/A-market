package com.a_market.a_market.view.fragments.nave_fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.a_market.a_market.Models.ExploreData
import com.a_market.a_market.R
import com.a_market.a_market.adapter.exploreAdapter.ExploreAdapter
import com.a_market.a_market.databinding.FragmentExploreItemBinding
import com.google.android.flexbox.FlexDirection
import com.google.android.flexbox.FlexboxLayoutManager
import com.google.android.flexbox.JustifyContent

class ExploreItemFragment : Fragment() {
    private var _binding: FragmentExploreItemBinding? = null
    private val binding get() = _binding!!
    private val expList = listOf(
        ExploreData("","","Carrot"),
        ExploreData("","","Carrot"),
        ExploreData("","","Carrot"),
        ExploreData("","","Carrot"),
        ExploreData("","","Carrot"),
        ExploreData("","","Carrot"),
        ExploreData("","","Carrot"),
        ExploreData("","","Carrot"),
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View{
        _binding = FragmentExploreItemBinding.inflate(layoutInflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val flexboxLayoutManager = FlexboxLayoutManager(context)
        flexboxLayoutManager.flexDirection = FlexDirection.ROW
        flexboxLayoutManager.justifyContent = JustifyContent.SPACE_AROUND
        binding.rcExplore.layoutManager = flexboxLayoutManager
        binding.rcExplore.adapter = ExploreAdapter(expList)
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}