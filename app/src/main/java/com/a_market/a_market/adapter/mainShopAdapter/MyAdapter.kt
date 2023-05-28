package com.a_market.a_market.adapter.mainShopAdapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.text.HtmlCompat
import androidx.recyclerview.widget.RecyclerView
import com.a_market.a_market.Models.ProductModel
import com.a_market.a_market.R
import com.a_market.a_market.databinding.LayoutItemCardBinding

class MyAdapter(private val list: List<ProductModel>, private val context: Context) :
    RecyclerView.Adapter<MyAdapter.MyAdapterViewHolder>() {
    inner class MyAdapterViewHolder(private val binding: LayoutItemCardBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun dataBinding(pro: ProductModel) {
            binding.txtItemName.text = pro.itemName
            binding.txtItemPrice.text = HtmlCompat.fromHtml(
                context.getString(R.string.price, pro.itemOriginalPrice, pro.itemPrice),
                HtmlCompat.FROM_HTML_MODE_COMPACT
            )
            binding.txtItemQuantity.text = pro.itemQuantity
            binding.txtDiscount.text =
                context.getString(R.string.discount, calculateDiscount(pro.itemOriginalPrice.toInt(), pro.itemPrice.toInt()))

        }

        private fun calculateDiscount(oldValue: Int, newValue: Int): Int =
            (oldValue - newValue) * 100 / oldValue

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyAdapterViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        val binding = LayoutItemCardBinding.inflate(inflater, parent, false)
        return MyAdapterViewHolder(binding)
    }


    override fun getItemCount(): Int {
        return if (list.size >= 6) 6 else list.size
    }

    override fun onBindViewHolder(holder: MyAdapterViewHolder, position: Int) {
        holder.dataBinding(list[position])
    }
}