package com.textinput

import android.view.View

import com.facebook.react.bridge.ReactApplicationContext
import com.facebook.react.uimanager.SimpleViewManager
import com.facebook.react.uimanager.ViewManagerDelegate
import com.facebook.react.viewmanagers.OneTokenTextInputManagerDelegate
import com.facebook.react.viewmanagers.OneTokenTextInputManagerInterface

abstract class TextInputViewManagerSpec<T : View> : SimpleViewManager<T>(), OneTokenTextInputManagerInterface<T> {
  private val mDelegate: ViewManagerDelegate<T>

  init {
    mDelegate = OneTokenTextInputManagerDelegate(this)
  }

  override fun getDelegate(): ViewManagerDelegate<T>? {
    return mDelegate
  }
}
