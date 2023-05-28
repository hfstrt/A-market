package com.a_market.a_market.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.a_market.a_market.databinding.LayoutAccountSettingCardBinding
import com.a_market.a_market.databinding.LayoutShopMainCardBinding

class AccountAdapter(private val settingList: List<String>):RecyclerView.Adapter<AccountAdapter.AccountHolderView>() {
    inner class AccountHolderView(private val binding: LayoutAccountSettingCardBinding) :
        RecyclerView.ViewHolder(binding.root){
             fun bindData(settingName:String){
                binding.txtAccountSettingName.text = settingName
            }
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AccountHolderView {
        val layout = LayoutInflater.from(parent.context)
        val binding = LayoutAccountSettingCardBinding.inflate(layout,parent,false)
        return AccountHolderView(binding)
    }

    override fun getItemCount(): Int = settingList.size

    override fun onBindViewHolder(holder: AccountHolderView, position: Int) = holder.bindData(settingList[position])
}