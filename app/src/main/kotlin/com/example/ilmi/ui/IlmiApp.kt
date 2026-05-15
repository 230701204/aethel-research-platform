package com.example.ilmi.ui

import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ilmi.ui.screens.DashboardScreen
import com.example.ilmi.ui.screens.viewer.ResearchViewerScreen
import com.example.ilmi.ui.screens.editor.ResearchEditorScreen

@Composable
fun IlmiApp() {
    val navController = rememberNavController()
    
    NavHost(navController = navController, startDestination = "dashboard") {
        composable("dashboard") {
            DashboardScreen(
                onNavigateToViewer = { paperId -> 
                    navController.navigate("viewer/$paperId")
                },
                onNavigateToEditor = { paperId -> 
                    navController.navigate("editor/$paperId")
                }
            )
        }
        composable("viewer/{paperId}") { backStackEntry ->
            val paperId = backStackEntry.arguments?.getString("paperId") ?: return@composable
            ResearchViewerScreen(
                paperId = paperId,
                onBack = { navController.popBackStack() },
                onEdit = { id -> navController.navigate("editor/$id") }
            )
        }
        composable("editor/{paperId}") { backStackEntry ->
            val paperId = backStackEntry.arguments?.getString("paperId") ?: return@composable
            ResearchEditorScreen(
                paperId = paperId,
                onBack = { navController.popBackStack() },
                onPreview = { id -> navController.navigate("viewer/$id") }
            )
        }
    }
}
