package com.example.gramasuvidhaportal.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.automirrored.filled.TrendingUp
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
fun AdminDashboardScreen(
    onBack: () -> Unit,
    onNavigateToProjects: (Int) -> Unit
) {
    val strings = Translation.strings
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(strings.adminDashboard, fontSize = 20.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                text = strings.dashboardOverview,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.DarkGray
            )
            
            Spacer(modifier = Modifier.height(16.dp))

            // Statistics Grid (2x2) - Using real data from ProjectRepository
            Column {
                Row(modifier = Modifier.fillMaxWidth()) {
                    AdminStatCard(
                        title = strings.totalProjects,
                        value = ProjectRepository.getTotalProjectsCount().toString(),
                        icon = Icons.AutoMirrored.Filled.Assignment,
                        color = Color(0xFFE3F2FD),
                        iconColor = Color(0xFF1976D2),
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigateToProjects(0) }
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    AdminStatCard(
                        title = strings.completed,
                        value = ProjectRepository.getCompletedProjectsCount().toString(),
                        icon = Icons.Default.CheckCircle,
                        color = Color(0xFFE8F5E9),
                        iconColor = Color(0xFF388E3C),
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigateToProjects(2) }
                    )
                }
                
                Spacer(modifier = Modifier.height(12.dp))
                
                Row(modifier = Modifier.fillMaxWidth()) {
                    AdminStatCard(
                        title = strings.ongoing,
                        value = ProjectRepository.getOngoingProjectsCount().toString(),
                        icon = Icons.Default.Schedule,
                        color = Color(0xFFFFF3E0),
                        iconColor = Color(0xFFF57C00),
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigateToProjects(1) }
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    AdminStatCard(
                        title = strings.pendingIssues,
                        value = ProjectRepository.getPendingProjectsCount().toString(),
                        icon = Icons.Default.Report,
                        color = Color(0xFFFFEBEE),
                        iconColor = Color(0xFFD32F2F),
                        modifier = Modifier.weight(1f),
                        onClick = { onNavigateToProjects(3) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = strings.adminActions,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.DarkGray
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Grid of Admin Actions
            val adminOptions = listOf(
                AdminActionOption(strings.addProject, Icons.Default.AddCircle),
                AdminActionOption(strings.updateProgress, Icons.AutoMirrored.Filled.TrendingUp),
                AdminActionOption(strings.uploadImages, Icons.Default.CloudUpload),
                AdminActionOption(strings.viewComplaints, Icons.Default.Forum),
                AdminActionOption(strings.manageUsers, Icons.Default.People),
                AdminActionOption(strings.reports, Icons.AutoMirrored.Filled.List)
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth().weight(1f)
            ) {
                items(adminOptions) { option ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                        onClick = { /* Implement Navigation */ }
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(8.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Surface(
                                modifier = Modifier.size(48.dp),
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        option.icon,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(28.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = option.title,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminStatCard(
    title: String, 
    value: String, 
    icon: ImageVector, 
    color: Color, 
    iconColor: Color, 
    modifier: Modifier,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = modifier.height(90.dp),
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
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(text = title, fontSize = 11.sp, color = Color.Gray, fontWeight = FontWeight.Medium, maxLines = 1)
                Text(text = value, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = Color.Black)
            }
        }
    }
}

data class AdminActionOption(val title: String, val icon: ImageVector)
