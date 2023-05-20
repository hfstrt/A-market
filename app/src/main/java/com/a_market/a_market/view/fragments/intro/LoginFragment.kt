package com.a_market.a_market.view.fragments.intro

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.a_market.a_market.R
import com.a_market.a_market.databinding.FragmentLoginBinding
import com.a_market.a_market.view.commonUse.EditextCommonUseClass
import com.google.android.material.internal.ViewUtils.hideKeyboard

class LoginFragment : Fragment() {
    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(layoutInflater, container, false)
        return binding.root
    }

    @SuppressLint("RestrictedApi")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val editextCommonUseClass = EditextCommonUseClass(requireContext())
        binding.btnGetOtp.setOnClickListener {
            hideKeyboard(it)
            binding.eTxtPhoneNo.clearFocus()
            hideFiled(it)
            showFled(binding.otpFiledLayout)
            showFled(binding.txtOtpTimer)
            showFled(binding.btnVOTP)
        }
        binding.btnVOTP.setOnClickListener {
            hideKeyboard(it)
            binding.eTxtOTP.clearFocus()
            findNavController().navigate(R.id.action_loginFragment_to_signupFragment)
        }
        hideFiled(binding.txtOtpTimer)
        hideFiled(binding.otpFiledLayout)
        hideFiled(binding.btnVOTP)
        editextCommonUseClass.okClick(binding.eTxtPhoneNo)
        editextCommonUseClass.okClick(binding.eTxtOTP)
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

    private fun hideFiled(view: View) {
        view.visibility = View.GONE
    }
    private fun showFled(view: View) {
        view.visibility = View.VISIBLE
    }
}