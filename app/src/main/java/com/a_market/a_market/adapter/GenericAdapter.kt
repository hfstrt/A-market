package com.a_market.a_market.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.viewbinding.ViewBinding

class GenericAdapter<T, VB : ViewBinding>(
    private val dataList: List<T>,
    private val itemLayoutResId: (LayoutInflater, ViewGroup, Boolean) -> VB,
    private val bindViewHolder: (VB, T) -> Unit,
    private val itemClickListener: (T) -> Unit
) : RecyclerView.Adapter<GenericAdapter<T, VB>.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = itemLayoutResId(layoutInflater, parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = dataList[position]
        holder.bind(item)
    }

    override fun getItemCount(): Int {
        return dataList.size
    }

    inner class ViewHolder(private val binding: VB) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    val item = dataList[position]
                    itemClickListener.invoke(item)
                }
            }
        }

        fun bind(item: T) {
            bindViewHolder(binding, item)
        }
    }
}
