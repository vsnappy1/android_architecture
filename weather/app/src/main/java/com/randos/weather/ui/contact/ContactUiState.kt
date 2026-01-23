package com.randos.weather.ui.contact

import com.randos.domain.model.Contact

data class ContactUiState (
    val isContactPermissionGranted: Boolean = false,
    val contacts: List<Contact> = emptyList(),
)