package com.a_market.a_market.adapter.exploreAdapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.a_market.a_market.Models.ExploreData
import com.a_market.a_market.databinding.LayoutExplorCardBinding

class ExploreAdapter(private val expList: List<ExploreData>) :RecyclerView.Adapter<ExploreAdapter.MyExploreViewHolder>(){
    inner class MyExploreViewHolder(private val binding: LayoutExplorCardBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bindData(expItem: ExploreData) {
            binding.txtExpName.text = expItem.itemName
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyExploreViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = LayoutExplorCardBinding.inflate(inflater, parent, false)
        return MyExploreViewHolder(binding)
    }

    override fun getItemCount(): Int  = expList.size

    override fun onBindViewHolder(holder: MyExploreViewHolder, position: Int) = holder.bindData(expList[position])
}