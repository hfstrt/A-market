package com.a_market.a_market.view.fragments.main

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.Toast
import androidx.core.content.ContextCompat.getSystemService
import androidx.lifecycle.ViewModelProvider
import com.a_market.a_market.R
import com.a_market.a_market.databinding.FragmentShopBinding
import com.a_market.a_market.view.activitys.pageHolder.PageHolderActivity
import com.a_market.a_market.viewModel.ShopViedModel
import com.google.android.material.internal.ViewUtils.hideKeyboard

class ShopFragment : Fragment() {
    private var _binding: FragmentShopBinding? = null
    private val binding get() = _binding!!
    private lateinit var viewModel: ShopViedModel
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentShopBinding.inflate(layoutInflater,container,false)
        viewModel = ViewModelProvider(requireActivity())[ShopViedModel::class.java]
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btnNotification.setOnClickListener {
            val intent = Intent(requireContext(),PageHolderActivity::class.java)
            intent.putExtra("pageName","notification")
            startActivity(intent)

        }
        search()
        viewModel.searchText.observe(viewLifecycleOwner){
            Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
        }
    }

    private fun search() {
        binding.btnClearSearch.setOnClickListener {
            binding.eTxtSearch.setText("")
        }
        binding.btnSearch.setOnClickListener {
            hideKeyboard()
            binding.eTxtSearch.clearFocus()
            val searchText = binding.eTxtSearch.text
            viewModel.setSearchQuearyText(searchText.toString())
        }
        binding.eTxtSearch.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                val query = binding.eTxtSearch.text.toString()
                viewModel.setSearchQuearyText(query)
                hideKeyboard()
                binding.eTxtSearch.clearFocus()
                true
            } else {
                false
            }

        }
        binding.eTxtSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                viewModel.setSearchQuearyText(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {}

        })
    }

    private fun hideKeyboard() {
        val imm = requireActivity().getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(requireActivity().currentFocus?.windowToken, 0)
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

}