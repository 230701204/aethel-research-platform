package com.example.ilmi.ui.screens.viewer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ilmi.data.ResearchPaper
import com.example.ilmi.data.ResearchBlock

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResearchViewerScreen(
    paperId: String,
    onBack: () -> Unit,
    onEdit: (String) -> Unit
) {
    // Mock paper fetch
    val paper = remember {
        ResearchPaper(
            id = paperId,
            title = "AlphaQubit Decoder",
            subtitle = "Correcting quantum errors with neural networks",
            author = "Google Quantum AI",
            blocks = listOf(
                ResearchBlock(id = "1", type = "text", content = "## Abstract\n\nQuantum computers are prone to errors...")
            )
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Research Viewer", style = MaterialTheme.typography.labelSmall) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    Button(
                        onClick = { onEdit(paperId) },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                    ) {
                        Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Edit", fontSize = 12.sp)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            item {
                Header(paper)
            }
            items(paper.blocks) { block ->
                BlockRenderer(block)
            }
        }
    }
}

@Composable
fun Header(paper: ResearchPaper) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            paper.title,
            style = MaterialTheme.typography.displayMedium,
            fontFamily = FontFamily.Serif,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            paper.subtitle,
            style = MaterialTheme.typography.bodyLarge,
            color = Color.Gray,
            modifier = Modifier.padding(bottom = 24.dp)
        )
        
        Divider(modifier = Modifier.width(40.dp), thickness = 2.dp, color = MaterialTheme.colorScheme.primary)
    }
}

@Composable
fun BlockRenderer(block: ResearchBlock) {
    Column(modifier = Modifier.padding(24.dp)) {
        when (block.type) {
            "text" -> Text(block.content, style = MaterialTheme.typography.bodyLarge)
            else -> Text("[Block: ${block.type}]", color = Color.Gray)
        }
    }
}
