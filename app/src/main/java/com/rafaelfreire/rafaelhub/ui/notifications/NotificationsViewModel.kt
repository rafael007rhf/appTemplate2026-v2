package com.rafaelfreire.rafaelhub.ui.notifications

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class NotificationsViewModel : ViewModel() {

    private val _text = MutableLiveData<String>().apply {
        value = "Insights do RafaelHub"
    }
    val text: LiveData<String> = _text
}