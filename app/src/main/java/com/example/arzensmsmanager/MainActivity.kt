package com.example.arzensmsmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class QaRecord(val reference: String, val maskedNumber: String, val status: String)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { Dashboard() } }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Dashboard() {
    var environment by remember { mutableStateOf("Local demo") }
    var showInfo by remember { mutableStateOf(false) }
    val records = remember {
        listOf(
            QaRecord("QA-001", "+•••••••0142", "Demo: pending"),
            QaRecord("QA-002", "+•••••••7721", "Demo: verified"),
            QaRecord("QA-003", "+•••••••9084", "Demo: expired")
        )
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Arzen SMS Manager") },
                actions = { Text("v0.1.0", modifier = Modifier.padding(end = 16.dp)) }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                ElevatedCard {
                    Column(Modifier.padding(16.dp)) {
                        Text("Authorized QA workspace", style = MaterialTheme.typography.titleLarge)
                        Text("Local demonstration mode. No messages are sent and no external provider is contacted.")
                        Spacer(Modifier.height(8.dp))
                        AssistChip(onClick = { showInfo = true }, label = { Text(environment) })
                    }
                }
            }
            item {
                Text("Overview", style = MaterialTheme.typography.titleMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    MetricCard("Imported", "3", Modifier.weight(1f))
                    MetricCard("Verified", "1", Modifier.weight(1f))
                    MetricCard("Pending", "1", Modifier.weight(1f))
                }
            }
            item { Text("Test records", style = MaterialTheme.typography.titleMedium) }
            items(records) { record ->
                ElevatedCard {
                    Column(Modifier.fillMaxWidth().padding(14.dp)) {
                        Text(record.reference, style = MaterialTheme.typography.titleSmall)
                        Text(record.maskedNumber)
                        Text(record.status, color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
            item {
                OutlinedButton(onClick = { showInfo = true }, modifier = Modifier.fillMaxWidth()) {
                    Text("Integration readiness")
                }
            }
            item {
                Text(
                    "This starter is intentionally limited to local QA/demo records. Connect only systems and test numbers you own or are authorized to verify.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
    if (showInfo) {
        AlertDialog(
            onDismissRequest = { showInfo = false },
            confirmButton = { TextButton(onClick = { showInfo = false }) { Text("Close") } },
            title = { Text("Integration not enabled") },
            text = { Text("Provider credentials, number allocation, OTP retrieval, Facebook automation and proxy-based platform automation are not included in this starter.") }
        )
    }
}

@Composable
private fun MetricCard(label: String, value: String, modifier: Modifier = Modifier) {
    ElevatedCard(modifier) {
        Column(Modifier.padding(12.dp)) {
            Text(value, style = MaterialTheme.typography.headlineSmall)
            Text(label, style = MaterialTheme.typography.labelSmall)
        }
    }
}
