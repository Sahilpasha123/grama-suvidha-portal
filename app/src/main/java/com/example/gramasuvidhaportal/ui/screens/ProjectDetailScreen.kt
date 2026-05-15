package com.example.gramasuvidhaportal.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gramasuvidhaportal.data.ProjectRepository
import com.example.gramasuvidhaportal.ui.theme.Translation

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProjectDetailScreen(
    projectId: String,
    onBack: () -> Unit,
    onReportIssue: () -> Unit,
    onGiveRating: () -> Unit
) {
    val strings = Translation.strings
    val project = ProjectRepository.projects.find { it.id == projectId } ?: ProjectRepository.projects[0]

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(strings.projectDetails, fontSize = 18.sp, fontWeight = FontWeight.Bold) },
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
        },
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Button(
                    onClick = onReportIssue,
                    modifier = Modifier.weight(1f).height(50.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    Text(strings.reportIssue)
                }
                Button(
                    onClick = onGiveRating,
                    modifier = Modifier.weight(1f).height(50.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                ) {
                    Text(strings.giveRating)
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f))
            )

            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = project.title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "${strings.status}: ", fontSize = 14.sp)
                    val statusLabel = when(project.status) {
                        "Ongoing" -> strings.ongoing
                        "Completed" -> strings.completed
                        "Pending" -> strings.pendingIssues
                        else -> project.status
                    }
                    Text(text = statusLabel, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = strings.progress, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.weight(1f))
                    Text(text = "${project.progress}%", fontWeight = FontWeight.Bold)
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                LinearProgressIndicator(
                    progress = { project.progress / 100f },
                    modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = Color.LightGray
                )

                Spacer(modifier = Modifier.height(24.dp))

                DetailRow(label = strings.budget, value = project.budget)
                DetailRow(label = strings.startDate, value = project.date)
                DetailRow(label = strings.endDate, value = "15 Aug 2024")
                DetailRow(label = strings.contractor, value = "Sri Lakshmi Constructions")

                Spacer(modifier = Modifier.height(24.dp))

                Text(text = strings.beforeAfter, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Surface(
                        modifier = Modifier.weight(1f).height(100.dp).clip(RoundedCornerShape(8.dp)),
                        color = Color.LightGray
                    ) {
                        Box(contentAlignment = Alignment.BottomCenter) {
                            Text("Before", color = Color.White, modifier = Modifier.padding(4.dp))
                        }
                    }
                    Surface(
                        modifier = Modifier.weight(1f).height(100.dp).clip(RoundedCornerShape(8.dp)),
                        color = Color.LightGray
                    ) {
                        Box(contentAlignment = Alignment.BottomCenter) {
                            Text("After", color = Color.White, modifier = Modifier.padding(4.dp))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Text(text = label, color = Color.Gray, modifier = Modifier.weight(1f))
        Text(text = value, fontWeight = FontWeight.Medium)
    }
}
