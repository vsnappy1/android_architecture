package com.randos.data.manager

import android.app.Application
import android.database.Cursor
import android.provider.ContactsContract
import com.randos.domain.manager.ContactManager
import com.randos.domain.model.Contact
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import javax.inject.Inject

internal class ContactManagerImpl @Inject constructor(
    private val application: Application,
    private val dispatcher: CoroutineDispatcher
) : ContactManager {

    override suspend fun getContacts(): List<Contact> =
        withContext(dispatcher) {

            val cursor = getContactCursor() ?: return@withContext emptyList()

            val contactsMap = mutableMapOf<Long, Contact>()

            cursor.use {
                val idIndex = it.getColumnIndex(ContactsContract.CommonDataKinds.Phone.CONTACT_ID)
                val nameIndex = it.getColumnIndex(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME_PRIMARY)
                val numberIndex = it.getColumnIndex(ContactsContract.CommonDataKinds.Phone.NUMBER)

                while (it.moveToNext()) {
                    val id = it.getLong(idIndex)
                    val name = it.getString(nameIndex) ?: continue

                    val contact = contactsMap.getOrPut(id) {
                        Contact(id, name, mutableListOf())
                    }

                    val phoneNumber = it.getString(numberIndex)
                    (contact.number as MutableList).add(phoneNumber)
                }
                it.close()
            }
            contactsMap.values.sortedBy { it.name }
        }

    private fun getContactCursor(): Cursor? {
        val projection = arrayOf(
            ContactsContract.CommonDataKinds.Phone.CONTACT_ID,
            ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME_PRIMARY,
            ContactsContract.CommonDataKinds.Phone.NUMBER
        )

        return application.contentResolver.query(
            ContactsContract.CommonDataKinds.Phone.CONTENT_URI,
            projection,
            null,
            null,
            null
        )
    }
}
