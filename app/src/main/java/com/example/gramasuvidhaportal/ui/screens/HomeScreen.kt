package com.example.gramasuvidhaportal.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gramasuvidhaportal.data.ProjectRepository
import com.example.gramasuvidhaportal.ui.theme.Translation

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToProjects: (Int, String?) -> Unit,
    onNavigateToFeedback: () -> Unit,
    onNavigateToProfile: () -> Unit
) {
    val strings = Translation.strings

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(strings.appTitle, fontSize = 18.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu")
                    }
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Notifications, contentDescription = "Notifications")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        },
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                NavigationBarItem(
                    selected = true,
                    onClick = { },
                    icon = { Icon(Icons.Default.Home, contentDescription = null) },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { onNavigateToProjects(0, null) },
                    icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = null) },
                    label = { Text(strings.projects) }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToFeedback,
                    icon = { Icon(Icons.Default.Feedback, contentDescription = null) },
                    label = { Text(strings.feedback) }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = onNavigateToProfile,
                    icon = { Icon(Icons.Default.Person, contentDescription = null) },
                    label = { Text(strings.profile) }
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                text = strings.dashboard,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(16.dp))

            // Stats Grid - Using Real Data from Repository
            Row(modifier = Modifier.fillMaxWidth()) {
                StatCard(
                    title = strings.totalProjects,
                    value = ProjectRepository.getTotalProjectsCount().toString(),
                    icon = Icons.AutoMirrored.Filled.Assignment,
                    color = Color(0xFFE3F2FD),
                    iconColor = Color(0xFF1976D2),
                    modifier = Modifier.weight(1f),
                    onClick = { onNavigateToProjects(0, null) }
                )
                Spacer(modifier = Modifier.width(16.dp))
                StatCard(
                    title = strings.completed,
                    value = ProjectRepository.getCompletedProjectsCount().toString(),
                    icon = Icons.Default.CheckCircle,
                    color = Color(0xFFE8F5E9),
                    iconColor = Color(0xFF388E3C),
                    modifier = Modifier.weight(1f),
                    onClick = { onNavigateToProjects(2, null) }
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(modifier = Modifier.fillMaxWidth()) {
                StatCard(
                    title = strings.ongoing,
                    value = ProjectRepository.getOngoingProjectsCount().toString(),
                    icon = Icons.Default.Refresh,
                    color = Color(0xFFFFF3E0),
                    iconColor = Color(0xFFF57C00),
                    modifier = Modifier.weight(1f),
                    onClick = { onNavigateToProjects(1, null) }
                )
                StatCard(
                    title = strings.pendingIssues,
                    value = ProjectRepository.getPendingProjectsCount().toString(),
                    icon = Icons.Default.Warning,
                    color = Color(0xFFFFEBEE),
                    iconColor = Color(0xFFD32F2F),
                    modifier = Modifier.weight(1f),
                    onClick = { onNavigateToProjects(3, null) }
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = strings.categories,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            val categories = listOf(
                CategoryItem(strings.roadRepair, Icons.Default.Build, "Road Repair"),
                CategoryItem(strings.borewell, Icons.Default.InvertColors, "Borewell"),
                CategoryItem(strings.communityHall, Icons.Default.Home, "Community Hall"),
                CategoryItem(strings.pondRejuvenation, Icons.Default.Water, "Pond Rejuvenation")
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(categories) { category ->
                    Card(
                        modifier = Modifier.fillMaxWidth().height(100.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
                        onClick = { onNavigateToProjects(0, category.id) }
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Icon(category.icon, contentDescription = null, modifier = Modifier.size(32.dp))
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(category.name, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StatCard(
    title: String, 
    value: String, 
    icon: ImageVector, 
    color: Color, 
    iconColor: Color, 
    modifier: Modifier,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = modifier.height(100.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(40.dp).background(color, RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = iconColor)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(text = title, fontSize = 12.sp, color = Color.Gray)
                Text(text = value, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

data class CategoryItem(val name: String, val icon: ImageVector, val id: String)
