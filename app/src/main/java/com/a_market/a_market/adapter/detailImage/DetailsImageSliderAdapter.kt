package com.a_market.a_market.adapter.detailImage

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.core.content.ContextCompat
import androidx.lifecycle.LiveData
import androidx.recyclerview.widget.RecyclerView
import com.a_market.a_market.R


@SuppressLint("NotifyDataSetChanged")
class DetailsImageSliderAdapter(
    private val images: LiveData<List<Int>>,
    private val context: Context,
    private val slider: SliderObserve

) :
    RecyclerView.Adapter<DetailsImageSliderAdapter.DetailsSliderViewHolder>() {

    init {
        images.observeForever { notifyDataSetChanged()
        slider.showHideSlider(images.value?.size != 0)}
    }

    inner class DetailsSliderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DetailsSliderViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.layout_slider, parent, false)
        return DetailsSliderViewHolder(view)
    }

    override fun onBindViewHolder(holder: DetailsSliderViewHolder, position: Int) {
        val imageRes = images.value?.get(position)
        holder.itemView.findViewById<ImageView>(R.id.imgSlider).setImageResource(imageRes!!)
    }


    override fun getItemCount(): Int = images.value?.size ?: 0

    fun getIcon(position: Int): Drawable? {
        return if (position <= images.value!!.size)
            ContextCompat.getDrawable(context, R.drawable.dot_icon)
        else null
    }

}

interface SliderObserve {
    fun showHideSlider(d: Boolean)
}