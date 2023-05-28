package com.a_market.a_market.view.fragments.seeAll

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.LayoutManager
import com.a_market.a_market.Models.ProductModel
import com.a_market.a_market.R
import com.a_market.a_market.adapter.GenericAdapter
import com.a_market.a_market.databinding.FragmentSeeAllItemsBinding
import com.a_market.a_market.databinding.LayoutCategoryCardBinding
import com.a_market.a_market.databinding.LayoutItemCardBinding
import com.google.android.flexbox.FlexDirection
import com.google.android.flexbox.FlexboxLayoutManager
import com.google.android.flexbox.JustifyContent

class SeeAllItemsFragment : Fragment() {
    private var _binding: FragmentSeeAllItemsBinding? = null
    private val binding get() = _binding!!
    private val productModel = listOf(
        ProductModel("a", "Carrot", "150","100", "1 kg, Price", "", ""),
        ProductModel("a", "Carrot", "150","100", "1 kg, Price", "", ""),
        ProductModel("a", "Carrot", "150","100", "1 kg, Price", "", ""),
        ProductModel("a", "Carrot", "150","100", "1 kg, Price", "", ""),
    )
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSeeAllItemsBinding.inflate(layoutInflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val flexboxLayoutManager = FlexboxLayoutManager(context)
        flexboxLayoutManager.flexDirection = FlexDirection.ROW
        flexboxLayoutManager.justifyContent = JustifyContent.SPACE_AROUND
        binding.rcSeeAll.layoutManager = flexboxLayoutManager
        setRecyclearview(productModel,binding.rcSeeAll)

    }
    private fun setRecyclearview(itemList: List<ProductModel>, recyclerView: RecyclerView) {
        val adapter = GenericAdapter(itemList,
            { layoutInflater, viewGroup, b ->
                LayoutItemCardBinding.inflate(
                    layoutInflater,
                    viewGroup,
                    b
                )
            },
            { rcBinding, item ->
                rcBinding.txtItemName.text = item.itemName
                rcBinding.txtItemPrice.text = item.itemPrice
                rcBinding.txtItemQuantity.text = item.itemQuantity
                rcBinding.root.setOnClickListener {
                    goToDetailsPage()
                }

            },
            { item ->


            })
        recyclerView.adapter = adapter
    }

    private fun goToDetailsPage() {
        val fragmentManager = requireActivity().supportFragmentManager
        val fragmentTransaction = fragmentManager.beginTransaction()
        fragmentTransaction.replace(R.id.pageHolder,  DetailsFragment())
        fragmentTransaction.addToBackStack("DetailsPage")
        fragmentTransaction.commit()
    }



    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

}