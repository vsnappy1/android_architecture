package com.randos.weather.ui.contact

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.randos.domain.manager.ContactManager
import com.randos.domain.manager.PermissionManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ContactViewModel @Inject constructor(
    private val contactManager: ContactManager,
    private val permissionManager: PermissionManager
) : ViewModel() {

    private val _state = MutableLiveData(ContactUiState())
    val state: LiveData<ContactUiState> = _state

    init {
        updatePermissionState()
    }

    fun updatePermissionState() {
        val granted = permissionManager.isContactsPermissionGranted()
        _state.value = _state.value?.copy(isContactPermissionGranted = granted)

        if (granted) {
            loadContacts()
        }
    }

    private fun loadContacts() {
        viewModelScope.launch {
            val contacts = contactManager.getContacts()
            _state.value = _state.value?.copy(contacts = contacts)
        }
    }
}