package com.randos.weather.ui.contact

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

@Composable
fun ContactScreen(
    modifier: Modifier = Modifier,
    viewModel: ContactViewModel = hiltViewModel()
) {
    val state by viewModel.state.observeAsState(ContactUiState())
    ContactScreen(
        modifier = modifier,
        state = state,
        onPermissionChange = viewModel::updatePermissionState
    )
}

@Composable
private fun ContactScreen(
    modifier: Modifier = Modifier,
    state: ContactUiState,
    onPermissionChange: () -> Unit = {}
) {
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) {
        if (it) {
            onPermissionChange()
        }
    }
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        if (!state.isContactPermissionGranted) {
            Button(onClick = {
                launcher.launch(Manifest.permission.READ_CONTACTS)
            }) {
                Text(text = "Grant Read Contacts Permission")
            }
            LaunchedEffect(Unit) {
                launcher.launch(Manifest.permission.READ_CONTACTS)
            }
            return@Box
        }

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(state.contacts) {
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = it.name,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(start = 8.dp, end = 8.dp, top = 4.dp)
                    )
                    Text(
                        text = it.number.joinToString(", "),
                        modifier = Modifier.padding(start = 8.dp, end = 8.dp, bottom = 4.dp)
                    )
                }
            }

            if (state.contacts.isEmpty()) {
                item {
                    Text(text = "No contacts found")
                }
            }
        }
    }
}