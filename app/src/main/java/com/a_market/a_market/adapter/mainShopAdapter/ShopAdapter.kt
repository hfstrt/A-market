package com.a_market.a_market.adapter.mainShopAdapter

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.LiveData
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.LayoutManager
import com.a_market.a_market.Models.ProductModel
import com.a_market.a_market.Models.ShopModel
import com.a_market.a_market.adapter.GenericAdapter
import com.a_market.a_market.databinding.LayoutCategoryCardBinding
import com.a_market.a_market.databinding.LayoutShopMainCardBinding
import com.a_market.a_market.view.activitys.pageHolder.PageHolderActivity
import com.google.android.flexbox.FlexDirection
import com.google.android.flexbox.FlexboxLayoutManager
import com.google.android.flexbox.JustifyContent

@SuppressLint("NotifyDataSetChanged")
class ShopAdapter(private val context: Context, private val shopList: LiveData<List<ShopModel>>) :
    RecyclerView.Adapter<ShopAdapter.ShopViewHolder>() {
    init {
        shopList.observeForever { notifyDataSetChanged() }
    }
    inner class ShopViewHolder(val binding: LayoutShopMainCardBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bindData(shopData: ShopModel) {
            binding.txtTitle.text = shopData.title
            if (shopData.seeAll) {
                binding.txtSeeMore.visibility = View.VISIBLE
                binding.rcItems.layoutManager =  LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
                binding.rcItems.adapter = MyAdapter(shopData.list,context)
            }
            else {
                binding.txtSeeMore.visibility = View.GONE
                setRecyclearview(shopData.list, binding.rcItems)
            }


        }

        init {
            binding.txtSeeMore.setOnClickListener {
                val intent = Intent(context, PageHolderActivity::class.java)
                intent.putExtra("pageName", "seeAll")
                context.startActivity(intent)
            }
        }

        private fun setRecyclearview(itemList: List<ProductModel>, recyclerView: RecyclerView) {
            val adapter = GenericAdapter(itemList,
                { layoutInflater, viewGroup, b ->
                    LayoutCategoryCardBinding.inflate(
                        layoutInflater,
                        viewGroup,
                        b
                    )
                },
                { rcBinding, item ->
                    rcBinding.txtCategoryItemName.text = item.itemName
                },
                { item ->

                })
            val flexboxLayoutManager = FlexboxLayoutManager(context)
            flexboxLayoutManager.flexDirection = FlexDirection.ROW
            flexboxLayoutManager.justifyContent = JustifyContent.SPACE_AROUND
            recyclerView.layoutManager = flexboxLayoutManager
            recyclerView.adapter = adapter
        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ShopViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = LayoutShopMainCardBinding.inflate(inflater, parent, false)
        return ShopViewHolder(binding)
    }

    override fun getItemCount(): Int = shopList.value?.size ?: 0

    override fun onBindViewHolder(holder: ShopViewHolder, position: Int) =
        holder.bindData(shopList.value?.get(position)!!)
}