package com.example.kharchapani.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kharchapani.ui.components.BillParticipantChip
import com.example.kharchapani.ui.components.UserListItem
import com.example.kharchapani.ui.viewmodel.BillViewModel
import com.example.kharchapani.ui.viewmodel.UserViewModel

@Composable
fun UserSearchScreen(
    billTitle: String,
    billAmount: String,
    userViewModel: UserViewModel,
    billViewModel: BillViewModel,
    onNavigateToSplitDetail: () -> Unit,
    onBackClick: () -> Unit
) {
    val searchQuery = userViewModel.searchQuery.value
    val filteredUsers = userViewModel.filteredUsers.value
    val selectedParticipants = billViewModel.selectedParticipants.value

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add Participants") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { userViewModel.updateSearchQuery(it) },
                label = { Text("Search Users") },
                placeholder = { Text("Type name...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                shape = RoundedCornerShape(8.dp),
                singleLine = true
            )

            // Selected Participants
            if (selectedParticipants.isNotEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    Text(
                        text = "Selected (${selectedParticipants.size})",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.Start,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        selectedParticipants.forEach { user ->
                            BillParticipantChip(
                                name = user.name,
                                onRemove = {
                                    billViewModel.removeParticipant(user.id)
                                }
                            )
                        }
                    }
                }
            }

            // User List
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(vertical = 8.dp)
            ) {
                items(filteredUsers) { user ->
                    UserListItem(
                        user = user,
                        isSelected = billViewModel.isParticipantSelected(user.id),
                        onUserClick = { u, isSelected ->
                            if (isSelected) {
                                billViewModel.addParticipant(u)
                            } else {
                                billViewModel.removeParticipant(u.id)
                            }
                        }
                    )
                }

                // Next Button
                item {
                    Button(
                        onClick = onNavigateToSplitDetail,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        enabled = selectedParticipants.isNotEmpty()
                    ) {
                        Text("View Split")
                    }
                }
            }
        }
    }
}

