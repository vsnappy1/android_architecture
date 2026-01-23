package com.randos.domain.manager

import com.randos.domain.model.Contact

interface ContactManager {
    /**
     * Fetches all contacts available on the device.
     *
     * - Runs off the main thread
     * - Handles cursor management internally
     */
    suspend fun getContacts(): List<Contact>
}