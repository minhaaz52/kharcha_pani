package com.example.kharchapani.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import com.example.kharchapani.ui.components.SplitAmountRow
import com.example.kharchapani.ui.viewmodel.BillViewModel

@Composable
fun SplitDetailScreen(
    billTitle: String,
    billAmount: String,
    billViewModel: BillViewModel,
    onBillCreated: () -> Unit,
    onBackClick: () -> Unit
) {
    val selectedParticipants = billViewModel.selectedParticipants.value
    val billSplits = billViewModel.billSplits.value
    val amount = billAmount.toDoubleOrNull() ?: 0.0

    // Calculate splits when screen loads
    androidx.compose.runtime.LaunchedEffect(Unit) {
        if (billSplits.isEmpty()) {
            billViewModel.calculateBillSplits("") // Just calculate based on selected participants
        }
    }

    val splitAmount = if (selectedParticipants.isNotEmpty()) {
        amount / selectedParticipants.size
    } else {
        0.0
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Split Preview") },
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
                .verticalScroll(rememberScrollState())
        ) {
            // Bill Summary
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = billTitle,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Total Amount",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "₹${String.format("%.2f", amount)}",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Text(
                        text = "Participants: ${selectedParticipants.size}",
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                Divider(modifier = Modifier.padding(vertical = 8.dp))

                // Split Breakdown
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Split Breakdown",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    selectedParticipants.forEach { user ->
                        SplitAmountRow(
                            billSplit = com.example.kharchapani.data.models.BillSplit(
                                userId = user.id,
                                userName = user.name,
                                amount = splitAmount
                            )
                        )
                    }
                }

                // Create Bill Button
                Button(
                    onClick = {
                        billViewModel.createBill(
                            title = billTitle,
                            amount = billAmount,
                            participants = selectedParticipants
                        )
                        onBillCreated()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 24.dp)
                ) {
                    Text("Create Bill")
                }
            }
        }
    }
}

