package com.a_market.a_market.view.commonUse

import android.content.Context
import android.view.KeyEvent
import android.view.View
import android.view.inputmethod.InputMethodManager


class EditextCommonUseClass(private val context: Context) {

    fun okClick(editext: View) {
        editext.setOnKeyListener { _, keyCode, event ->
            if (keyCode == KeyEvent.KEYCODE_ENTER && event.action == KeyEvent.ACTION_UP) {
                editext.clearFocus() // Remove focus from EditText
                hideKeyboard(editext) // Hide the keyboard
                true
            } else {
                false
            }
        }
        editext.onFocusChangeListener = View.OnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) {
                hideKeyboard(editext) // Hide the keyboard when focus is lost
            }
        }


    }
    fun hideKeyboard(view: View) {
        val imm = context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(view.windowToken, 0)
    }


}