package com.example.gramasuvidhaportal.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.gramasuvidhaportal.data.ProjectData
import com.example.gramasuvidhaportal.data.ProjectRepository
import com.example.gramasuvidhaportal.ui.theme.Translation

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProjectListScreen(
    initialTab: Int = 0,
    filterCategory: String? = null,
    onBack: () -> Unit,
    onProjectClick: (String) -> Unit
) {
    val strings = Translation.strings
    var selectedTab by remember { mutableStateOf(initialTab) }
    
    // Dynamic tab labels with counts from the repository
    val tabs = listOf(
        "${strings.all} (${ProjectRepository.getTotalProjectsCount()})",
        "${strings.ongoing} (${ProjectRepository.getOngoingProjectsCount()})",
        "${strings.completed} (${ProjectRepository.getCompletedProjectsCount()})",
        "${strings.pendingIssues} (${ProjectRepository.getPendingProjectsCount()})"
    )

    val filteredProjects = remember(selectedTab, filterCategory) {
        val baseList = if (filterCategory != null) {
            ProjectRepository.projects.filter { it.category == filterCategory }
        } else {
            ProjectRepository.projects
        }
        
        when (selectedTab) {
            1 -> baseList.filter { it.status == "Ongoing" }
            2 -> baseList.filter { it.status == "Completed" }
            3 -> baseList.filter { it.status == "Pending" }
            else -> baseList
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        text = if (filterCategory != null) filterCategory else strings.projects, 
                        fontSize = 18.sp, 
                        fontWeight = FontWeight.Bold
                    ) 
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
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
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            ScrollableTabRow(
                selectedTabIndex = selectedTab,
                containerColor = Color.White,
                contentColor = MaterialTheme.colorScheme.primary,
                edgePadding = 16.dp,
                divider = {}
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title, fontSize = 13.sp) }
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(filteredProjects) { project ->
                    ProjectCard(project = project, onClick = { onProjectClick(project.id) })
                }
            }
        }
    }
}

@Composable
fun ProjectCard(project: ProjectData, onClick: () -> Unit) {
    val strings = Translation.strings
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = project.imageUrl,
                contentDescription = project.title,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.LightGray),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(text = project.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                
                val statusText = when(project.status) {
                    "Ongoing" -> strings.ongoing
                    "Completed" -> strings.completed
                    "Pending" -> strings.pendingIssues
                    else -> project.status
                }
                
                Text(text = "${project.progress}% $statusText", fontSize = 12.sp, color = Color.Gray)
                
                Spacer(modifier = Modifier.height(4.dp))
                
                LinearProgressIndicator(
                    progress = { project.progress / 100f },
                    modifier = Modifier.fillMaxWidth().height(4.dp).clip(RoundedCornerShape(2.dp)),
                    color = if (project.status == "Completed") Color(0xFF4CAF50) else MaterialTheme.colorScheme.primary,
                    trackColor = Color.LightGray
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = project.budget, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                    Spacer(modifier = Modifier.weight(1f))
                    Text(text = project.date, fontSize = 12.sp, color = Color.Gray)
                }
            }
        }
    }
}
