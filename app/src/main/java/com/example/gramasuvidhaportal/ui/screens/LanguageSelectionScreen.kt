package com.example.gramasuvidhaportal.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gramasuvidhaportal.ui.theme.AppLanguage
import com.example.gramasuvidhaportal.ui.theme.Translation

@Composable
fun LanguageSelectionScreen(onLanguageSelected: (AppLanguage) -> Unit) {
    var selectedLanguage by remember { mutableStateOf(AppLanguage.ENGLISH) }
    val strings = Translation.strings

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = strings.chooseLanguage,
            style = MaterialTheme.typography.headlineSmall.copy(
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        )
        Text(
            text = strings.selectLanguagePrompt,
            style = MaterialTheme.typography.bodyMedium.copy(color = Color.Gray)
        )

        Spacer(modifier = Modifier.height(48.dp))

        LanguageButton(
            language = "English",
            isSelected = selectedLanguage == AppLanguage.ENGLISH,
            onClick = { selectedLanguage = AppLanguage.ENGLISH }
        )

        Spacer(modifier = Modifier.height(16.dp))

        LanguageButton(
            language = "ಕನ್ನಡ",
            isSelected = selectedLanguage == AppLanguage.KANNADA,
            onClick = { selectedLanguage = AppLanguage.KANNADA }
        )

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = { onLanguageSelected(selectedLanguage) },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Text(strings.continueBtn, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun LanguageButton(language: String, isSelected: Boolean, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp),
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(
            width = if (isSelected) 2.dp else 1.dp,
            color = if (isSelected) MaterialTheme.colorScheme.primary else Color.LightGray
        ),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent,
            contentColor = if (isSelected) Color.White else Color.Black
        )
    ) {
        Text(text = language, fontSize = 20.sp, fontWeight = FontWeight.Medium)
    }
}
