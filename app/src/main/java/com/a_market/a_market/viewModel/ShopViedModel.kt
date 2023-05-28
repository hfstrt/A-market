package com.a_market.a_market.viewModel

import android.graphics.drawable.Drawable
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.a_market.a_market.Models.ProductModel
import com.a_market.a_market.Models.ShopModel
import com.a_market.a_market.R

class ShopViedModel : ViewModel() {
    // shop offer
    private val _listOfShopOffer = MutableLiveData<List<ShopModel>>()
    val listOfShopOffer: LiveData<List<ShopModel>> = _listOfShopOffer
    private fun setShopData() {
        _listOfShopOffer.value = listOf(

            ShopModel(
                "b", "Best Offer", true,"Offer",listOf(
                    ProductModel("a", "Carrot", "120", "100", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "120", "90", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "120", "65", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "120", "70", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "142", "120", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "175", "140", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "205", "190", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "190", "145", "1 kg, Price", "", ""),
                     ProductModel("a", "Carrot", "120", "100", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "120", "90", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "120", "65", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "120", "70", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "142", "120", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "175", "140", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "205", "190", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "190", "145", "1 kg, Price", "", ""),

                )
            ),
            ShopModel(
                "c", "Exclusive Offer",false,"Offer", listOf(
                    ProductModel("a", "Carrot", "100", "50", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "88", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "45", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "75", "1 kg, Price", "", ""),
                     ProductModel("a", "Carrot", "100", "50", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "88", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "45", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "75", "1 kg, Price", "", ""),
                     ProductModel("a", "Carrot", "100", "50", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "88", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "45", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "75", "1 kg, Price", "", ""),

                )
            ),
            ShopModel(
                "d", "Today Selling",true,"Offer", listOf(
                    ProductModel("a", "Carrot", "100", "77", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "88", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "99", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "59", "1 kg, Price", "", ""),
                     ProductModel("a", "Carrot", "100", "77", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "88", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "99", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "59", "1 kg, Price", "", ""),
                     ProductModel("a", "Carrot", "100", "77", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "88", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "99", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "59", "1 kg, Price", "", ""),
                     ProductModel("a", "Carrot", "100", "77", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "88", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "99", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "59", "1 kg, Price", "", ""),
                     ProductModel("a", "Carrot", "100", "77", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "88", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "99", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "100", "59", "1 kg, Price", "", ""),

                )
            ),
            ShopModel(
                "a", "Shop by category", false,"category",listOf(
                    ProductModel("a", "Carrot", "142", "120", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "175", "140", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "205", "190", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "190", "145", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "142", "120", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "175", "140", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "205", "190", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "190", "145", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "142", "120", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "175", "140", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "205", "190", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "190", "145", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "142", "120", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "175", "140", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "205", "190", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "190", "145", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "142", "120", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "175", "140", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "205", "190", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "190", "145", "1 kg, Price", "", ""),


                    )
            ),
            ShopModel(
                "e", "Today Best Offer",true,"Offer", listOf(
                    ProductModel("a", "Carrot", "150", "110", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "129", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "111", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "109", "1 kg, Price", "", ""),
                     ProductModel("a", "Carrot", "150", "110", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "129", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "111", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "109", "1 kg, Price", "", ""),
                     ProductModel("a", "Carrot", "150", "110", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "129", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "111", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "109", "1 kg, Price", "", ""),
                     ProductModel("a", "Carrot", "150", "110", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "129", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "111", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "109", "1 kg, Price", "", ""),
                     ProductModel("a", "Carrot", "150", "110", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "129", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "111", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "109", "1 kg, Price", "", ""),
                     ProductModel("a", "Carrot", "150", "110", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "129", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "111", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "109", "1 kg, Price", "", ""),

                )
            ),
            ShopModel(
                "f", "Groceries",true,"Offer", listOf(
                    ProductModel("a", "Carrot", "150", "101", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "121", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "131", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "141", "1 kg, Price", "", ""),
                     ProductModel("a", "Carrot", "150", "101", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "121", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "131", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "141", "1 kg, Price", "", ""),
                     ProductModel("a", "Carrot", "150", "101", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "121", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "131", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "141", "1 kg, Price", "", ""),
                     ProductModel("a", "Carrot", "150", "101", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "121", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "131", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "141", "1 kg, Price", "", ""),
                     ProductModel("a", "Carrot", "150", "101", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "121", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "131", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "141", "1 kg, Price", "", ""),
                     ProductModel("a", "Carrot", "150", "101", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "121", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "131", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "141", "1 kg, Price", "", ""),
                     ProductModel("a", "Carrot", "150", "101", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "121", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "131", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "141", "1 kg, Price", "", ""),
                     ProductModel("a", "Carrot", "150", "101", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "121", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "131", "1 kg, Price", "", ""),
                    ProductModel("a", "Carrot", "150", "141", "1 kg, Price", "", ""),

                )
            ),
        )
    }

    // Auto image sliding
    private val _listOfAutoImage = MutableLiveData<List<Int>>()
    val listOfAutoImage: LiveData<List<Int>> = _listOfAutoImage
    private fun setAutoSlidImageData() {
        _listOfAutoImage.value = listOf(
            R.color.green,
            R.color.black,
            R.color.yellow,
            R.color.light_blue,
            R.color.love,
            R.color.light_yellow,
            R.color.light_green,
            R.color.green,
            R.color.black,
            R.color.yellow,
            R.color.light_blue,
            R.color.love,
            R.color.light_yellow,
            R.color.light_green
        )
    }

    // search queary
    private val searchQueary = MutableLiveData<String>()
    val searchText: LiveData<String> = searchQueary

    fun setSearchQuearyText(s:String){
        searchQueary.value = s
    }


    init {
        setShopData()
        setAutoSlidImageData()
    }
}