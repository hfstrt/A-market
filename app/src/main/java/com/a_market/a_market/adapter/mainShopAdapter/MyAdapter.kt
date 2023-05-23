package com.a_market.a_market.adapter.mainShopAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.a_market.a_market.Models.ShopModel
import com.a_market.a_market.databinding.LayoutShopMainCardBinding

class HomeAdapter(private val list: List<ShopModel>) :
    RecyclerView.Adapter<HomeAdapter.HomeAdapterViewHolder>() {
    inner class HomeAdapterViewHolder(private val binding: LayoutShopMainCardBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun dataBinding(shopModel: ShopModel) {
            binding.txtTitle.text = shopModel.title
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HomeAdapterViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = LayoutShopMainCardBinding.inflate(inflater, parent, false)
        return HomeAdapterViewHolder(binding)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: HomeAdapterViewHolder, position: Int) {
        holder.dataBinding(list[position])
    }
}