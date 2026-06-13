package com.example.expensetrackerwithocr

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.expensetrackerwithocr.theme.ExpenseTrackerWithOCRTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ExpenseTrackerWithOCRTheme {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text("Expense Tracker") },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                titleContentColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )
                    },
                    floatingActionButton = {
                        FloatingActionButton(onClick = { /* TODO: Open Camera for OCR */ }) {
                            Icon(Icons.Filled.AddCircle, contentDescription = "Scan Receipt")
                        }
                    }
                ) { padding ->
                    ExpenseTrackerUI(Modifier.padding(padding))
                }
            }
        }
    }
}

@Composable
fun ExpenseTrackerUI(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
        ) {
            Column(modifier = Modifier.padding(24.dp).fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Total Expenses This Month", fontSize = 16.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Text("$1,245.50", fontSize = 36.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSecondaryContainer)
            }
        }
        
        Text("Recent Transactions", fontWeight = FontWeight.Bold, modifier = Modifier.align(Alignment.Start))
        Spacer(modifier = Modifier.height(8.dp))
        
        TransactionItem("Grocery Store", "$45.20", "Today")
        TransactionItem("Coffee Shop", "$4.50", "Yesterday")
        TransactionItem("Internet Bill", "$60.00", "May 12")
        
        Spacer(modifier = Modifier.weight(1f))
        Text("Tap the + button to scan a receipt using ML Kit OCR.", style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
fun TransactionItem(name: String, amount: String, date: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(name, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
            Text(date, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Text(amount, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.error)
    }
    HorizontalDivider()
}

@Preview(showBackground = true)
@Composable
fun ExpenseTrackerPreview() {
    ExpenseTrackerWithOCRTheme {
        ExpenseTrackerUI()
    }
}
