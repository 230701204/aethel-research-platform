package com.example.ilmi.ui.screens.editor

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ilmi.data.ResearchPaper

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResearchEditorScreen(
    paperId: String,
    onBack: () -> Unit,
    onPreview: (String) -> Unit
) {
    var title by remember { mutableStateOf("AlphaQubit Decoder") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Editor", style = MaterialTheme.typography.labelSmall) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { /* Save */ }) {
                        Icon(Icons.Default.Save, contentDescription = "Save")
                    }
                    TextButton(onClick = { onPreview(paperId) }) {
                        Text("Preview")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background)
                .padding(24.dp)
        ) {
            TextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Title") },
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(Modifier.height(16.dp))
            
            Text("Edit Blocks coming soon...", color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
        }
    }
}
