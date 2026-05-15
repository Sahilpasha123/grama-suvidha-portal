package com.example.gramasuvidhaportal.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Notifications", fontSize = 18.sp, fontWeight = FontWeight.Bold) },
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
            TextButton(
                onClick = { },
                modifier = Modifier.fillMaxWidth().padding(16.dp)
            ) {
                Text("Mark all as read", color = MaterialTheme.colorScheme.primary)
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(notifications) { notification ->
                NotificationItem(notification)
            }
        }
    }
}

@Composable
fun NotificationItem(notification: NotificationData) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .background(notification.color.copy(alpha = 0.2f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(notification.icon, contentDescription = null, tint = notification.color, modifier = Modifier.size(24.dp))
        }
        
        Spacer(modifier = Modifier.width(16.dp))
        
        Column(modifier = Modifier.weight(1f)) {
            Text(text = notification.title, fontWeight = FontWeight.Medium, fontSize = 14.sp)
            Text(text = notification.time, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

data class NotificationData(
    val title: String,
    val time: String,
    val icon: ImageVector,
    val color: Color
)

val notifications = listOf(
    NotificationData("Road repair completed in Village Main Road", "2 hours ago", Icons.Default.CheckCircle, Color(0xFF4CAF50)),
    NotificationData("New project started - Community Hall Construction", "1 day ago", Icons.AutoMirrored.Filled.Assignment, Color(0xFF2196F3)),
    NotificationData("Pond rejuvenation is 90% complete", "2 days ago", Icons.Default.Refresh, Color(0xFFFF9800)),
    NotificationData("Borewell installation delayed due to rainfall", "3 days ago", Icons.Default.Refresh, Color(0xFFF44336))
)
